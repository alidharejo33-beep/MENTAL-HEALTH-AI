package com.example.data.repository

import com.example.BuildConfig
import com.example.data.local.ChatMessageEntity
import com.example.data.local.JournalEntryEntity
import com.example.data.local.MindCareDao
import com.example.data.local.MoodLogEntity
import com.example.data.local.SavedAffirmationEntity
import com.example.data.model.CuratedMentalHealthContent
import com.example.data.model.VideoResource
import com.example.data.remote.GeminiApiService
import com.example.data.remote.GeminiContent
import com.example.data.remote.GeminiPart
import com.example.data.remote.GeminiRequest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.util.Locale

import com.example.data.knowledge.MindCareKnowledgeEngine

class MindCareRepository(
    private val dao: MindCareDao,
    private val geminiApiService: GeminiApiService = GeminiApiService.create()
) {
    // Chat History
    val chatMessages: Flow<List<ChatMessageEntity>> = dao.getAllChatMessages()

    suspend fun sendChatMessage(userText: String, detectedMood: String? = null): String {
        // 1. Save user message to database
        val userEntity = ChatMessageEntity(
            sender = "user",
            text = userText,
            timestamp = System.currentTimeMillis(),
            detectedMood = detectedMood
        )
        dao.insertChatMessage(userEntity)

        // 2. Strict Topic Restriction Check (Arhaam Founder Guardrail)
        if (!MindCareKnowledgeEngine.isHealthRelatedQuery(userText)) {
            val offTopicResponse = "I was founded by Arhaam for health based topics."
            dao.insertChatMessage(ChatMessageEntity(sender = "ai", text = offTopicResponse, detectedMood = detectedMood))
            return offTopicResponse
        }

        // 3. Local Safety & Anti-Suicide Check
        val lowerText = userText.lowercase(Locale.ROOT)
        if (lowerText.contains("suicide") || lowerText.contains("kill myself") || lowerText.contains("end my life") || lowerText.contains("want to die")) {
            val crisisResponse = """
                I hear how much pain you are in right now, and I want you to know that you are not alone. Please know that your life has value and there is support available right now.
                
                Please reach out immediately to compassionate crisis counselors who can support you:
                • 988 Suicide & Crisis Lifeline: Call or Text 988 (Free, confidential, 24/7 in US & Canada)
                • Crisis Text Line: Text HOME to 741741
                • Emergency Services: Call 911 (US) or 112 (International)
                
                I encourage you to reach out to a family member, trusted friend, or medical professional immediately. Please let someone support you today.
            """.trimIndent()

            dao.insertChatMessage(ChatMessageEntity(sender = "ai", text = crisisResponse, detectedMood = detectedMood))
            return crisisResponse
        }

        // 3. Query Gemini API
        return try {
            val history = chatMessages.first().takeLast(10)
            val geminiContents = mutableListOf<GeminiContent>()

            // Add history context
            for (msg in history) {
                val role = if (msg.sender == "user") "user" else "model"
                geminiContents.add(
                    GeminiContent(
                        role = role,
                        parts = listOf(GeminiPart(text = msg.text))
                    )
                )
            }

            // Current prompt with facial mood context
            val promptWithContext = if (!detectedMood.isNullOrEmpty()) {
                "[Current Detected Facial Expression: $detectedMood]\nUser message: $userText"
            } else {
                userText
            }

            geminiContents.add(
                GeminiContent(
                    role = "user",
                    parts = listOf(GeminiPart(text = promptWithContext))
                )
            )

            val systemContent = GeminiContent(
                parts = listOf(GeminiPart(text = GeminiApiService.SYSTEM_INSTRUCTION))
            )

            val request = GeminiRequest(
                contents = geminiContents,
                systemInstruction = systemContent
            )

            val apiKey = BuildConfig.GEMINI_API_KEY
            if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
                // Fallback smart response if API key isn't populated in UI secrets yet
                val fallbackResponse = getEvidenceBasedLocalResponse(userText, detectedMood)
                dao.insertChatMessage(ChatMessageEntity(sender = "ai", text = fallbackResponse, detectedMood = detectedMood))
                return fallbackResponse
            }

            val response = geminiApiService.generateContent(apiKey, request)
            val responseText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: getEvidenceBasedLocalResponse(userText, detectedMood)

            val aiMessage = if (!responseText.contains("licensed mental health professional")) {
                "$responseText\n\n*Disclaimer: I am an AI assistant and not a replacement for a licensed mental health professional.*"
            } else {
                responseText
            }

            dao.insertChatMessage(ChatMessageEntity(sender = "ai", text = aiMessage, detectedMood = detectedMood))
            aiMessage
        } catch (e: Exception) {
            val fallbackResponse = getEvidenceBasedLocalResponse(userText, detectedMood)
            dao.insertChatMessage(ChatMessageEntity(sender = "ai", text = fallbackResponse, detectedMood = detectedMood))
            fallbackResponse
        }
    }

    suspend fun clearChat() {
        dao.clearChatHistory()
    }

    // Mood Logs
    val moodLogs: Flow<List<MoodLogEntity>> = dao.getAllMoodLogs()

    suspend fun addMoodLog(moodName: String, intensity: Int, trigger: String, note: String) {
        dao.insertMoodLog(
            MoodLogEntity(
                moodName = moodName,
                intensity = intensity,
                trigger = trigger,
                note = note
            )
        )
    }

    suspend fun deleteMoodLog(id: Long) {
        dao.deleteMoodLog(id)
    }

    // Journaling
    val journalEntries: Flow<List<JournalEntryEntity>> = dao.getAllJournalEntries()

    suspend fun addJournalEntry(prompt: String, text: String) {
        dao.insertJournalEntry(JournalEntryEntity(prompt = prompt, text = text))
    }

    // Saved Affirmations
    val savedAffirmations: Flow<List<SavedAffirmationEntity>> = dao.getAllSavedAffirmations()

    suspend fun saveAffirmation(text: String) {
        dao.insertSavedAffirmation(SavedAffirmationEntity(text = text))
    }

    suspend fun deleteSavedAffirmation(id: Long) {
        dao.deleteSavedAffirmation(id)
    }

    // Video Search Engine
    fun searchVideos(query: String, selectedCategory: String?): List<VideoResource> {
        var list = CuratedMentalHealthContent.FEATURED_VIDEOS
        if (!selectedCategory.isNullOrEmpty() && selectedCategory != "All") {
            list = list.filter { it.category.equals(selectedCategory, ignoreCase = true) }
        }
        if (query.isNotBlank()) {
            val q = query.lowercase()
            list = list.filter {
                it.title.lowercase().contains(q) ||
                        it.channel.lowercase().contains(q) ||
                        it.description.lowercase().contains(q) ||
                        it.category.lowercase().contains(q)
            }
        }
        return list
    }

    private fun getEvidenceBasedLocalResponse(text: String, mood: String?): String {
        return MindCareKnowledgeEngine.generateKnowledgeGroundedResponse(text, mood)
    }
}
