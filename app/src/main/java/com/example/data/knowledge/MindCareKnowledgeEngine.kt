package com.example.data.knowledge

import java.util.Locale

data class KnowledgeArticle(
    val id: String,
    val title: String,
    val category: String,
    val summary: String,
    val keyInsight: String,
    val techniqueName: String,
    val steps: List<String>,
    val reflectionPrompt: String,
    val tags: List<String>
)

object MindCareKnowledgeEngine {

    val KNOWLEDGE_BASE = listOf(
        KnowledgeArticle(
            id = "cbt_cognitive_reframing",
            title = "CBT Thought Reframing & Cognitive Distortions",
            category = "Cognitive Behavioral Therapy",
            summary = "Identify automatic negative thoughts and challenge harmful cognitive distortions systematically.",
            keyInsight = "Thoughts are mental hypotheses, not unalterable facts. By examining evidence, you decouple emotions from destructive automatic thoughts.",
            techniqueName = "The 3 C's (Catch, Check, Change)",
            steps = listOf(
                "Catch: Identify the exact automatic thought (e.g., 'I'm going to fail at this task').",
                "Check: Examine the concrete evidence. What facts support this? What facts contradict it?",
                "Change: Formulate a balanced, objective replacement thought ('This is challenging, but I have prepared well and solved similar problems before')."
            ),
            reflectionPrompt = "If a close friend expressed this exact fear, what compassionate and factual advice would you offer them?",
            tags = listOf("cbt", "thoughts", "anxiety", "negative thinking", "overthinking", "mindset")
        ),
        KnowledgeArticle(
            id = "54321_grounding",
            title = "5-4-3-2-1 Sensory Grounding Technique",
            category = "Grounding & Somatics",
            summary = "A quick somatic exercise to anchor your nervous system when experiencing acute stress or panic.",
            keyInsight = "Activating your 5 senses pulls electrical activity away from the overactive amygdala and back to the prefrontal cortex.",
            techniqueName = "5-4-3-2-1 Sensory Reset",
            steps = listOf(
                "👁️ 5 Things You Can See: Look around and name 5 distinct physical objects in your immediate room.",
                "✋ 4 Things You Can Touch: Feel the surface of your desk, your shirt fabric, the floor beneath your feet.",
                "👂 3 Things You Can Hear: Listen closely for ambient hums, distant traffic, or wind outside.",
                "👃 2 Things You Can Smell: Notice fresh air, coffee aromas, or room scents.",
                "👅 1 Thing You Can Taste: Take a sip of water, chew mint, or notice current taste."
            ),
            reflectionPrompt = "How does your body feel now compared to before beginning the sensory sweep?",
            tags = listOf("panic", "anxiety", "grounding", "somatic", "stress", "calm")
        ),
        KnowledgeArticle(
            id = "box_breathing",
            title = "Box Breathing & Tactical Nervous System Regulation",
            category = "Breathwork",
            summary = "Used by high-performance teams and clinicians to lower heart rate and reduce cortisol spike within 2 minutes.",
            keyInsight = "Extending exhales and holding air stimulates the vagus nerve, initiating parasympathetic rest-and-digest response.",
            techniqueName = "4-4-4-4 Box Breathing Cycle",
            steps = listOf(
                "Inhale through nose softly for 4 seconds.",
                "Hold breath quietly for 4 seconds.",
                "Exhale through mouth gently for 4 seconds.",
                "Hold empty lungs for 4 seconds.",
                "Repeat for 4 to 6 full cycles."
            ),
            reflectionPrompt = "Notice the relaxation in your jaw, forehead, and shoulders as your breathing slows.",
            tags = listOf("breathing", "box breathing", "stress", "vagus nerve", "calm", "panic")
        ),
        KnowledgeArticle(
            id = "behavioral_activation",
            title = "Behavioral Activation & Micro-Habits for Low Energy",
            category = "Mood Elevation",
            summary = "Overcome depressive inertia by taking small actions prior to waiting for motivation.",
            keyInsight = "Action precedes motivation, not the other way around. Tiny movements generate neurochemical momentum.",
            techniqueName = "The 5-Minute Micro-Action Rule",
            steps = listOf(
                "Pick an extremely small task (e.g., drink 1 glass of water, open a window, stretch arms).",
                "Commit to engaging for just 5 minutes without pressure to finish.",
                "Acknowledge the effort regardless of outcome—celebrate micro-momentum."
            ),
            reflectionPrompt = "What is one effortless 2-minute action you can take right now to show kindness to yourself?",
            tags = listOf("depression", "sadness", "low energy", "motivation", "burnout", "habits")
        ),
        KnowledgeArticle(
            id = "sleep_hygiene_nsdr",
            title = "Sleep Architecture & Non-Sleep Deep Rest (NSDR)",
            category = "Sleep & Recovery",
            summary = "Optimize sleep quality and reduce nighttime racing thoughts using circadian principles and somatic relaxation.",
            keyInsight = "The brain requires a structured wind-down buffer to transition from beta brainwaves (active thought) to alpha and theta waves (deep rest).",
            techniqueName = "The Nighttime Brain Dump & Wind-down Routine",
            steps = listOf(
                "Write down every unresolved task or worry on paper 1 hour before bed ('Brain Dump').",
                "Dim room lighting and turn off high-frequency blue screens 45 minutes before sleep.",
                "Practice a 5-minute somatic body scan: consciously relax feet, legs, belly, chest, jaw, and eyes."
            ),
            reflectionPrompt = "Is there anything you are holding onto tonight that can safely wait until tomorrow morning?",
            tags = listOf("sleep", "insomnia", "tired", "rest", "night", "racing thoughts")
        ),
        KnowledgeArticle(
            id = "self_compassion_framework",
            title = "Kristin Neff's 3 Pillars of Self-Compassion",
            category = "Mindfulness & Self-Worth",
            summary = "Replace self-criticism with resilient self-compassion when facing setbacks, mistakes, or emotional pain.",
            keyInsight = "Self-compassion triggers oxytocin and reduces self-critical shame, enabling faster resilience and recovery.",
            techniqueName = "Self-Compassion Pause",
            steps = listOf(
                "Acknowledge pain: 'This is a moment of difficulty or suffering.'",
                "Common Humanity: 'Struggle is a normal part of being human. I am not alone in feeling this.'",
                "Self-Kindness: Place hand over heart and say, 'May I be kind to myself in this moment.'"
            ),
            reflectionPrompt = "What tone of voice are you using in your inner dialogue right now?",
            tags = listOf("self-compassion", "shame", "failure", "imposter syndrome", "self-worth", "kindness")
        )
    )

    fun searchKnowledge(query: String): List<KnowledgeArticle> {
        val q = query.lowercase(Locale.ROOT)
        if (q.isBlank()) return KNOWLEDGE_BASE

        return KNOWLEDGE_BASE.filter { article ->
            article.title.lowercase(Locale.ROOT).contains(q) ||
                    article.summary.lowercase(Locale.ROOT).contains(q) ||
                    article.category.lowercase(Locale.ROOT).contains(q) ||
                    article.tags.any { tag -> tag.contains(q) || q.contains(tag) }
        }
    }

    fun isHealthRelatedQuery(query: String): Boolean {
        val q = query.lowercase(Locale.ROOT).trim()

        // Explicit non-health triggers
        val offTopicKeywords = listOf(
            "army", "military", "soldier", "navy", "weapon", "warfare", "war",
            "python", "java", "coding", "programming", "javascript", "html", "css", "code",
            "president", "election", "politics", "government", "parliament",
            "quantum", "physics", "calculus", "algebra", "geometry", "math",
            "movie", "football", "cricket", "basketball", "sports", "score",
            "stock market", "crypto", "bitcoin", "finance", "car", "vehicle"
        )
        if (offTopicKeywords.any { q.contains(it) }) {
            return false
        }

        // Direct Creator / Identity questions
        if (q.contains("who made") || q.contains("who created") || q.contains("who founded") || q.contains("who built") || q.contains("who owner")) {
            return false
        }

        // General friendly greetings
        if (q == "hi" || q == "hello" || q == "hey" || q.startsWith("hello") || q.startsWith("hi ") || q.contains("who are you") || q.contains("what can you do")) {
            return true
        }

        // Health / Mental / Body / Wellness Keywords
        val healthKeywords = listOf(
            "health", "mental", "mind", "anxious", "anxiety", "panic", "fear", "scared", "worry",
            "depress", "sad", "lonely", "hopeless", "cry", "grief", "emotion", "feeling", "feel",
            "sleep", "insomnia", "tired", "rest", "awake", "bed", "nightmare",
            "breath", "breathing", "meditat", "grounding", "cbt", "somatic", "stress", "calm", "relax",
            "body", "pain", "headache", "stomach", "heart", "blood", "exercise", "workout", "fitness",
            "diet", "nutrition", "food", "weight", "eating", "water", "doctor", "therapy", "therapist",
            "medicine", "medication", "pill", "symptom", "illness", "disease", "cure", "healing",
            "habit", "burnout", "self-care", "wellness", "psychology", "brain", "focus", "overthinking",
            "mood", "journal", "affirmation", "help", "support", "comfort", "crisis", "suicide"
        )

        return healthKeywords.any { q.contains(it) }
    }

    fun generateKnowledgeGroundedResponse(userQuery: String, facialMood: String? = null): String {
        // Enforce strict health topic boundary
        if (!isHealthRelatedQuery(userQuery)) {
            return "I was founded by Arhaam for health based topics."
        }

        val q = userQuery.lowercase(Locale.ROOT)
        val matchedArticles = searchKnowledge(userQuery)
        val primaryArticle = matchedArticles.firstOrNull() ?: KNOWLEDGE_BASE[0]

        val moodPrefix = if (!facialMood.isNullOrEmpty()) {
            "📷 *Facial Expression Analysis Detected: $facialMood*\n\n"
        } else ""

        val customAdvice = when {
            q.contains("anxious") || q.contains("anxiety") || q.contains("panic") || q.contains("fear") || q.contains("scared") -> {
                """
                |${moodPrefix}I understand you are experiencing heightened anxiety or tension. Anxiety is a natural body response, but you can safely guide your nervous system back to equilibrium.
                |
                |### 🧠 MindCare Knowledge Base Insight:
                |**Topic**: ${primaryArticle.title}
                |${primaryArticle.keyInsight}
                |
                |### 💡 Recommended Evidence-Based Technique: ${primaryArticle.techniqueName}
                |${primaryArticle.steps.joinToString("\n") { "• $it" }}
                |
                |### 🎯 Guided Reflection:
                |${primaryArticle.reflectionPrompt}
                |
                |Would you like to start a guided 1-minute breathing exercise or try a somatic grounding exercise together?
                """.trimMargin()
            }

            q.contains("depress") || q.contains("sad") || q.contains("lonely") || q.contains("hopeless") || q.contains("cry") -> {
                val article = KNOWLEDGE_BASE.find { it.id == "behavioral_activation" } ?: primaryArticle
                """
                |${moodPrefix}Thank you for placing your trust in me during a low or heavy moment. Your feelings are valid, and you don't have to carry everything by yourself.
                |
                |### 🧠 MindCare Knowledge Base Insight:
                |**Topic**: ${article.title}
                |${article.keyInsight}
                |
                |### 💡 Actionable Micro-Step: ${article.techniqueName}
                |${article.steps.joinToString("\n") { "• $it" }}
                |
                |### 🌿 Self-Compassion Reflection:
                |${article.reflectionPrompt}
                |
                |Remember: Rest and gentle steps are deeply productive. What is one small comfort you can give yourself right now?
                """.trimMargin()
            }

            q.contains("sleep") || q.contains("insomnia") || q.contains("tired") || q.contains("awake") || q.contains("bed") -> {
                val article = KNOWLEDGE_BASE.find { it.id == "sleep_hygiene_nsdr" } ?: primaryArticle
                """
                |${moodPrefix}Sleep issues and nighttime overthinking can be tough. Restoring your circadian rhythm starts with simple wind-down protocols.
                |
                |### 🧠 MindCare Knowledge Base Insight:
                |**Topic**: ${article.title}
                |${article.keyInsight}
                |
                |### 💡 Bedtime Protocol: ${article.techniqueName}
                |${article.steps.joinToString("\n") { "• $it" }}
                |
                |### 🌙 Nighttime Reflection:
                |${article.reflectionPrompt}
                """.trimMargin()
            }

            else -> {
                """
                |${moodPrefix}Thank you for sharing your thoughts with me. Taking time for mental reflection is a cornerstone of emotional health.
                |
                |### 🧠 MindCare Knowledge Base Topic: ${primaryArticle.title}
                |**Core Principle**: ${primaryArticle.keyInsight}
                |
                |### 💡 Evidence-Based Step: ${primaryArticle.techniqueName}
                |${primaryArticle.steps.joinToString("\n") { "• $it" }}
                |
                |### 🎯 Reflection Question:
                |${primaryArticle.reflectionPrompt}
                |
                |How are you feeling right now after reading this insight? Let me know how I can best support you!
                """.trimMargin()
            }
        }

        return "$customAdvice\n\n*Disclaimer: MindCare AI is an educational wellness platform and not a replacement for professional clinical advice.*"
    }
}
