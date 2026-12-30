package com.example.historiq.model

enum class DamageType(val label: String) {
    FADED("Faded Letters"),
    BROKEN("Broken Characters"),
    MISSING("Missing Portions"),
    EROSION("Surface Erosion"),
}

data class DamageRegion(
    val id: String,
    val type: DamageType,
    val label: String,
    val description: String,
    val leftFraction: Float,
    val topFraction: Float,
    val widthFraction: Float,
    val heightFraction: Float,
    val severity: Float,
)

data class CharacterSegment(
    val text: String,
    val isAiSuggested: Boolean = false,
    val isUncertain: Boolean = false,
    val confidence: Float = 0.94f,
)

data class HistoricalObjectReport(
    val id: String,
    val objectName: String,
    val category: String,
    val objectConfidence: Float,
    val detectedScript: String,
    val possibleLanguage: String,
    val scriptConfidence: Float,
    val languageNote: String,
    val recognizedCharacters: List<String>,
    val originalText: String,
    val enhancedText: String,
    val restoredSegments: List<CharacterSegment>,
    val restorationConfidence: Float,
    val tamilTranslation: String,
    val englishTranslation: String,
    val estimatedPeriod: String,
    val possibleOrigin: String,
    val dynastyOrRuler: String,
    val historicalPurpose: String,
    val culturalImportance: String,
    val historicalBackground: String,
    val references: List<String>,
    val sourceVerificationStatus: String,
    val damageRegions: List<DamageRegion>,
    val scanDate: String,
    val usesSculptureImage: Boolean = false,
)

data class TimelineEvent(
    val id: String,
    val era: String,
    val yearRange: String,
    val title: String,
    val dynasty: String,
    val scriptEvolution: String,
    val description: String,
    val isCurrentObjectEra: Boolean = false,
)

data class ChatMessage(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val timestamp: String,
)

data class UserSettings(
    val userName: String = "Dr. Ananya Rao",
    val userEmail: String = "ananya.rao@historiq.org",
    val role: String = "Field Epigraphist",
    val appLanguage: String = "English",
    val voiceResponsesEnabled: Boolean = true,
    val notificationsEnabled: Boolean = true,
    val darkModeEnabled: Boolean = true,
)

data class HistoriqUiState(
    val isAuthenticated: Boolean = false,
    val selectedImageUri: String? = null,
    val isAnalyzing: Boolean = false,
    val analysisMessage: String = "",
    val activeReport: HistoricalObjectReport = SampleArchaeologyData.templeInscriptionReport,
    val savedReports: List<HistoricalObjectReport> = SampleArchaeologyData.initialSavedReports,
    val timelineEvents: List<TimelineEvent> = SampleArchaeologyData.timelineEvents,
    val chatMessages: List<ChatMessage> = SampleArchaeologyData.initialChatMessages,
    val settings: UserSettings = UserSettings(),
    // Damaged Letter Detection flags
    val showDamageOverlay: Boolean = true,
    val highlightedDamageFilter: DamageType? = null,
    val enhancedTextMode: Boolean = false,
    val showMissingSuggestions: Boolean = true,
    val compareOriginalVsEnhanced: Boolean = false,
    // Image enhancement sliders
    val enhanceSplit: Float = 0.5f,
    val brightness: Float = 0f,
    val contrast: Float = 1.15f,
    val sharpness: Float = 0.35f,
    val enhancementSavedBanner: Boolean = false,
    // Feedback snackbar/status
    val statusMessage: String? = null,
)
