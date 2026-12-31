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
                isGuestMode = false,
                settings = state.settings.copy(
                    userEmail = email.ifBlank { state.settings.userEmail },
                    userName = name?.takeIf { it.isNotBlank() } ?: state.settings.userName,
                    hasSignedInBefore = true,
                ),
                statusMessage = "Signed in successfully as ${name ?: email}.",
            )
        }
    }

    fun signInAsGuest() {
        _uiState.update { state ->
            state.copy(
                isAuthenticated = true,
                isGuestMode = true,
                settings = state.settings.copy(
                    userName = "Guest Explorer",
                    userEmail = "guest@historiq.app",
                ),
                statusMessage = "Welcome, Guest Explorer!",
            )
        }
    }

    fun signInWithPasskey() {
        _uiState.update { state ->
            state.copy(
                isAuthenticated = true,
                isGuestMode = false,
                settings = state.settings.copy(
                    userName = "Dr. Ananya Rao",
                    hasSignedInBefore = true,
                ),
                statusMessage = "Passkey / Biometric authentication verified.",
            )
        }
    }

    fun signInWithOtp(phone: String, otp: String) {
        _uiState.update { state ->
            state.copy(
                isAuthenticated = true,
                isGuestMode = false,
                settings = state.settings.copy(
                    userEmail = "phone:$phone",
                    userName = "Explorer ($phone)",
                    hasSignedInBefore = true,
                ),
                statusMessage = "Phone OTP verified successfully.",
            )
        }
    }

    fun signInWithMagicLink(email: String) {
        _uiState.update { state ->
            state.copy(
                isAuthenticated = true,
                isGuestMode = false,
                settings = state.settings.copy(
                    userEmail = email,
                    hasSignedInBefore = true,
                ),
                statusMessage = "Magic link authenticated.",
            )
        }
    }

    fun logout() {
        _uiState.update { it.copy(isAuthenticated = false, isGuestMode = false, statusMessage = "Signed out.") }
    }

    fun selectGalleryImage(uriString: String?) {
        _uiState.update { it.copy(selectedImageUri = uriString) }
    }

    fun runScanAnalysis(onComplete: () -> Unit) {
        viewModelScope.launch {
            // Stage 0: Enhancing
            _uiState.update {
                it.copy(
                    isAnalyzing = true,
                    analysisStage = 0,
                    analysisMessage = "Enhancing surface contrast & stroke resolution...",
                )
            }
            delay(500L)
            // Stage 1: Detecting characters
            _uiState.update {
                it.copy(
                    analysisStage = 1,
                    analysisMessage = "Detecting character bounding boxes & glyph geometry...",
                )
            }
            delay(500L)
            // Stage 2: Identifying script
            _uiState.update {
                it.copy(
                    analysisStage = 2,
                    analysisMessage = "Identifying script family & paleographic era...",
                )
            }
            delay(500L)
            // Stage 3: Fetching history
            _uiState.update {
                it.copy(
                    analysisStage = 3,
                    analysisMessage = "Cross-referencing epigraphic databases & translation records...",
                )
            }
            delay(500L)
            _uiState.update {
                it.copy(
                    isAnalyzing = false,
                    analysisStage = 0,
                    analysisMessage = "",
                    activeReport = SampleArchaeologyData.templeInscriptionReport.copy(
                        scanDate = currentDateString(),
                    ),
                    settings = it.settings.copy(
                        totalScans = it.settings.totalScans + 1,
                        xpPoints = it.settings.xpPoints + 50,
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

    fun toggleFavourite(reportId: String) {
        _uiState.update { state ->
            val updated = state.savedReports.map { r ->
                if (r.id == reportId) r.copy(isFavourite = !r.isFavourite) else r
            }
            state.copy(savedReports = updated)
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
                statusMessage = "Enhanced image saved to session.",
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
            sourceReferences = listOf("South Indian Inscriptions (SII) Vol. II", "ASI Paleography Guide"),
            isUncertain = "uncertain" in trimmed.lowercase() || "guess" in trimmed.lowercase(),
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

    fun toggleReduceMotion() {
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    reduceMotionEnabled = !it.settings.reduceMotionEnabled,
                ),
                statusMessage = if (!it.settings.reduceMotionEnabled) "Reduce Motion enabled." else "Smooth animations enabled.",
            )
        }
    }

    fun toggleBiometrics() {
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    biometricsEnabled = !it.settings.biometricsEnabled,
                ),
                statusMessage = if (!it.settings.biometricsEnabled) "Biometric unlock enabled." else "Biometric unlock disabled.",
            )
        }
    }

    fun consumeStatusMessage() {
        _uiState.update { it.copy(statusMessage = null) }
    }

    private fun currentDateString(): String =
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
}
