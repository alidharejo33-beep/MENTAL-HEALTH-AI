package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.camera.CameraMoodAnalyzer
import com.example.data.camera.FacialMoodState
import com.example.data.local.AppDatabase
import com.example.data.local.ChatMessageEntity
import com.example.data.local.JournalEntryEntity
import com.example.data.local.MoodLogEntity
import com.example.data.local.SavedAffirmationEntity
import com.example.data.model.Affirmation
import com.example.data.model.CuratedMentalHealthContent
import com.example.data.model.LibraryArticle
import com.example.data.model.VideoResource
import com.example.data.repository.MindCareRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MindCareViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: MindCareRepository
    val cameraMoodAnalyzer = CameraMoodAnalyzer()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = MindCareRepository(database.mindCareDao())
    }

    // Camera Mood State
    val facialMoodState: StateFlow<FacialMoodState> = cameraMoodAnalyzer.moodState

    // Chat State
    val chatMessages: StateFlow<List<ChatMessageEntity>> = repository.chatMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isAiThinking = MutableStateFlow(false)
    val isAiThinking: StateFlow<Boolean> = _isAiThinking.asStateFlow()

    private val _useCameraMoodContext = MutableStateFlow(true)
    val useCameraMoodContext: StateFlow<Boolean> = _useCameraMoodContext.asStateFlow()

    fun toggleCameraMoodContext() {
        _useCameraMoodContext.value = !_useCameraMoodContext.value
    }

    fun sendChatMessage(userText: String) {
        if (userText.isBlank()) return
        viewModelScope.launch {
            _isAiThinking.value = true
            val moodContext = if (_useCameraMoodContext.value) facialMoodState.value.moodName else null
            repository.sendChatMessage(userText, moodContext)
            _isAiThinking.value = false
        }
    }

    fun clearChatHistory() {
        viewModelScope.launch {
            repository.clearChat()
        }
    }

    // Mood Tracking State
    val moodLogs: StateFlow<List<MoodLogEntity>> = repository.moodLogs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun logMood(moodName: String, intensity: Int, trigger: String, note: String) {
        viewModelScope.launch {
            repository.addMoodLog(moodName, intensity, trigger, note)
        }
    }

    fun deleteMoodLog(id: Long) {
        viewModelScope.launch {
            repository.deleteMoodLog(id)
        }
    }

    // Daily Affirmations State
    private val _currentAffirmation = MutableStateFlow(CuratedMentalHealthContent.AFFIRMATIONS.random())
    val currentAffirmation: StateFlow<Affirmation> = _currentAffirmation.asStateFlow()

    val savedAffirmations: StateFlow<List<SavedAffirmationEntity>> = repository.savedAffirmations
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun refreshAffirmation() {
        var next = CuratedMentalHealthContent.AFFIRMATIONS.random()
        while (next.id == _currentAffirmation.value.id && CuratedMentalHealthContent.AFFIRMATIONS.size > 1) {
            next = CuratedMentalHealthContent.AFFIRMATIONS.random()
        }
        _currentAffirmation.value = next
    }

    fun saveCurrentAffirmation() {
        viewModelScope.launch {
            repository.saveAffirmation(_currentAffirmation.value.text)
        }
    }

    // Video Search & Filter State
    private val _videoQuery = MutableStateFlow("")
    val videoQuery: StateFlow<String> = _videoQuery.asStateFlow()

    private val _selectedVideoCategory = MutableStateFlow("All")
    val selectedVideoCategory: StateFlow<String> = _selectedVideoCategory.asStateFlow()

    private val _searchResults = MutableStateFlow(CuratedMentalHealthContent.FEATURED_VIDEOS)
    val searchResults: StateFlow<List<VideoResource>> = _searchResults.asStateFlow()

    fun updateVideoQuery(query: String) {
        _videoQuery.value = query
        filterVideos()
    }

    fun selectVideoCategory(category: String) {
        _selectedVideoCategory.value = category
        filterVideos()
    }

    private fun filterVideos() {
        _searchResults.value = repository.searchVideos(_videoQuery.value, _selectedVideoCategory.value)
    }

    // Library State
    private val _selectedLibraryCategory = MutableStateFlow("All")
    val selectedLibraryCategory: StateFlow<String> = _selectedLibraryCategory.asStateFlow()

    val libraryArticles: List<LibraryArticle> = CuratedMentalHealthContent.LIBRARY_ARTICLES

    fun selectLibraryCategory(category: String) {
        _selectedLibraryCategory.value = category
    }

    // Journaling State
    val journalEntries: StateFlow<List<JournalEntryEntity>> = repository.journalEntries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun saveJournalEntry(prompt: String, text: String) {
        viewModelScope.launch {
            repository.addJournalEntry(prompt, text)
        }
    }
}
