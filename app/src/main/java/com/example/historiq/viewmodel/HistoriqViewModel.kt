package com.example.historiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.historiq.model.ChatMessage
import com.example.historiq.model.DamageType
import com.example.historiq.model.HistoricalObjectReport
import com.example.historiq.model.HistoriqUiState
import com.example.historiq.model.SampleArchaeologyData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class HistoriqViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HistoriqUiState())
    val uiState: StateFlow<HistoriqUiState> = _uiState.asStateFlow()

    fun signIn(email: String, name: String? = null) {
        _uiState.update { state ->
            state.copy(
                isAuthenticated = true,
                settings = state.settings.copy(
                    userEmail = email.ifBlank { state.settings.userEmail },
                    userName = name?.takeIf { it.isNotBlank() } ?: state.settings.userName,
                ),
                statusMessage = "Signed in (local demo session).",
            )
        }
    }

    fun logout() {
        _uiState.update { it.copy(isAuthenticated = false, statusMessage = "Signed out.") }
    }

    fun selectGalleryImage(uriString: String?) {
        _uiState.update { it.copy(selectedImageUri = uriString) }
    }

    fun runScanAnalysis(onComplete: () -> Unit) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isAnalyzing = true,
                    analysisMessage = "Scanning surface texture & detecting ancient script...",
                )
            }
            delay(750L)
            _uiState.update {
                it.copy(
                    isAnalyzing = false,
                    analysisMessage = "",
                    activeReport = SampleArchaeologyData.templeInscriptionReport.copy(
                        scanDate = currentDateString(),
                    ),
                )
            }
            onComplete()
        }
    }

    fun openSavedReport(report: HistoricalObjectReport) {
        _uiState.update {
            it.copy(
                activeReport = report,
                selectedImageUri = null,
            )
        }
    }

    fun saveActiveReport() {
        _uiState.update { state ->
            val current = state.activeReport
            val exists = state.savedReports.any { it.id == current.id }
            val updated = if (exists) state.savedReports else listOf(current) + state.savedReports
            state.copy(
                savedReports = updated,
                statusMessage = if (exists) "Report already saved in Library." else "Report saved to Library.",
            )
        }
    }

    fun deleteSavedReport(reportId: String) {
        _uiState.update { state ->
            state.copy(
                savedReports = state.savedReports.filterNot { it.id == reportId },
                statusMessage = "Report removed from Library.",
            )
        }
    }

    fun toggleDamageOverlay() {
        _uiState.update { it.copy(showDamageOverlay = !it.showDamageOverlay) }
    }

    fun setDamageFilter(type: DamageType?) {
        _uiState.update { it.copy(highlightedDamageFilter = type, showDamageOverlay = true) }
    }

    fun toggleEnhancedTextMode() {
        _uiState.update { it.copy(enhancedTextMode = !it.enhancedTextMode) }
    }

    fun toggleMissingSuggestions() {
        _uiState.update { it.copy(showMissingSuggestions = !it.showMissingSuggestions) }
    }

    fun toggleCompareOriginalVsEnhanced() {
        _uiState.update { it.copy(compareOriginalVsEnhanced = !it.compareOriginalVsEnhanced) }
    }

    fun updateEnhancement(
        split: Float? = null,
        brightness: Float? = null,
        contrast: Float? = null,
        sharpness: Float? = null,
    ) {
        _uiState.update { state ->
            state.copy(
                enhanceSplit = split ?: state.enhanceSplit,
                brightness = brightness ?: state.brightness,
                contrast = contrast ?: state.contrast,
                sharpness = sharpness ?: state.sharpness,
                enhancementSavedBanner = false,
            )
        }
    }

    fun resetEnhancement() {
        _uiState.update {
            it.copy(
                enhanceSplit = 0.5f,
                brightness = 0f,
                contrast = 1.15f,
                sharpness = 0.35f,
                enhancementSavedBanner = false,
            )
        }
    }

    fun markEnhancementSaved() {
        _uiState.update {
            it.copy(
                enhancementSavedBanner = true,
                statusMessage = "Enhanced preview saved to session (gallery export requires device storage pipeline).",
            )
        }
    }

    fun sendChatMessage(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return
        val timestamp = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val userMsg = ChatMessage(
            id = "u-${UUID.randomUUID()}",
            text = trimmed,
            isUser = true,
            timestamp = timestamp,
        )
        val replyText = SampleArchaeologyData.generateAssistantReply(
            trimmed,
            _uiState.value.activeReport,
        )
        val aiMsg = ChatMessage(
            id = "a-${UUID.randomUUID()}",
            text = replyText,
            isUser = false,
            timestamp = timestamp,
        )
        _uiState.update { state ->
            state.copy(chatMessages = state.chatMessages + userMsg + aiMsg)
        }
    }

    fun clearChatHistory() {
        _uiState.update { it.copy(chatMessages = SampleArchaeologyData.initialChatMessages) }
    }

    fun updateProfile(name: String, role: String) {
        _uiState.update { state ->
            state.copy(
                settings = state.settings.copy(
                    userName = name.ifBlank { state.settings.userName },
                    role = role.ifBlank { state.settings.role },
                ),
                statusMessage = "Profile updated.",
            )
        }
    }

    fun setAppLanguage(language: String) {
        _uiState.update { it.copy(settings = it.settings.copy(appLanguage = language)) }
    }

    fun toggleVoiceResponses() {
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    voiceResponsesEnabled = !it.settings.voiceResponsesEnabled,
                ),
            )
        }
    }

    fun toggleNotifications() {
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    notificationsEnabled = !it.settings.notificationsEnabled,
                ),
            )
        }
    }

    fun toggleDarkMode() {
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    darkModeEnabled = !it.settings.darkModeEnabled,
                ),
            )
        }
    }

    fun consumeStatusMessage() {
        _uiState.update { it.copy(statusMessage = null) }
    }

    private fun currentDateString(): String =
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
}
