package com.example.historiq.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.historiq.model.HistoriqUiState
import com.example.historiq.ui.components.ConfidenceBar
import com.example.historiq.ui.components.GoldOutlinedButton
import com.example.historiq.ui.components.GoldPrimaryButton
import com.example.historiq.ui.components.HistoriqCard
import com.example.historiq.ui.components.HistoriqTopBar
import com.example.historiq.ui.components.SectionHeader
import com.example.historiq.ui.components.StatusPill
import com.example.historiq.ui.components.UncertaintyNoticeBanner
import com.example.historiq.ui.theme.AlertAmber
import com.example.historiq.ui.theme.AntiqueGold
import com.example.historiq.ui.theme.ObsidianBlack
import com.example.historiq.ui.theme.VerifiedJade
import java.util.Locale

// ─── Screen 9: AI Text Restoration ───────────────────────────────────────────

@Composable
fun TextRestorationScreen(
    uiState: HistoriqUiState,
    onContinueToTranslation: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport
    val reconstructedAnnotated = remember(report) {
        buildAnnotatedString {
            report.restoredSegments.forEach { seg ->
                if (seg.isAiSuggested) {
                    withStyle(
                        SpanStyle(
                            color = AlertAmber,
                            background = AlertAmber.copy(alpha = 0.16f),
                            fontWeight = FontWeight.Bold,
                            textDecoration = TextDecoration.Underline,
                        ),
                    ) {
                        append("[${seg.text.trim()}?] ")
                    }
                } else {
                    append(seg.text)
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        HistoriqTopBar(
            title = "AI Text Restoration",
            subtitle = "Step 4 of 6 • Reconstruction Preview",
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                UncertaintyNoticeBanner(
                    text = "IMPORTANT: Bracketed highlighted characters are probabilistic AI suggestions ONLY — they are NOT confirmed original text.",
                )
            }
            item {
                HistoriqCard {
                    SectionHeader(title = "Original Extracted Text")
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = report.originalText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            item {
                HistoriqCard(borderColor = AlertAmber.copy(alpha = 0.6f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        SectionHeader(title = "AI-Reconstructed Comparison", icon = Icons.Filled.AutoAwesome)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = reconstructedAnnotated,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    ConfidenceBar(
                        label = "Overall Reconstruction Confidence",
                        confidence = report.restorationConfidence,
                        barColor = AlertAmber,
                    )
                }
            }
            item {
                HistoriqCard {
                    SectionHeader(title = "Uncertain Suggested Characters")
                    Spacer(modifier = Modifier.height(8.dp))
                    report.restoredSegments.filter { it.isAiSuggested }.forEach { seg ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Suggested: \"${seg.text.trim()}\"",
                                style = MaterialTheme.typography.bodyLarge,
                                color = AlertAmber,
                            )
                            StatusPill(
                                text = "${(seg.confidence * 100).toInt()}% tentative",
                                color = AlertAmber,
                            )
                        }
                    }
                }
            }
            item {
                GoldPrimaryButton(
                    text = "Proceed to Translation",
                    onClick = onContinueToTranslation,
                    icon = Icons.Filled.Translate,
                )
            }
        }
    }
}

// ─── Screen 10: Translation ──────────────────────────────────────────────────

@Composable
fun TranslationScreen(
    uiState: HistoriqUiState,
    onContinueToHistoryInfo: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    var copiedNotice by remember { mutableStateOf<String?>(null) }

    val tts = remember {
        var instance: TextToSpeech? = null
        instance = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                instance?.language = Locale.US
            }
        }
        instance
    }
    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        HistoriqTopBar(
            title = "Translation",
            subtitle = "Step 5 of 6 • Tamil & English",
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                HistoriqCard {
                    StatusPill(text = report.possibleLanguage, icon = Icons.Filled.Translate)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Original Ancient Text",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = report.originalText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
            item {
                HistoriqCard {
                    SectionHeader(title = "Tamil Translation", icon = Icons.Filled.Translate)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = report.tamilTranslation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
            item {
                HistoriqCard {
                    SectionHeader(title = "English Translation", icon = Icons.Filled.Translate)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = report.englishTranslation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
            if (copiedNotice != null) {
                item {
                    StatusPill(text = copiedNotice!!, color = VerifiedJade)
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    GoldOutlinedButton(
                        text = "Copy Text",
                        onClick = {
                            val combined = "${report.originalText}\n\nTamil:\n${report.tamilTranslation}\n\nEnglish:\n${report.englishTranslation}"
                            clipboard.setText(AnnotatedString(combined))
                            copiedNotice = "Copied translations to clipboard."
                        },
                        icon = Icons.Filled.ContentCopy,
                        modifier = Modifier.weight(1f),
                    )
                    GoldOutlinedButton(
                        text = "Listen",
                        onClick = {
                            if (uiState.settings.voiceResponsesEnabled) {
                                tts.speak(
                                    report.englishTranslation,
                                    TextToSpeech.QUEUE_FLUSH,
                                    null,
                                    "historiq_translation",
                                )
                                copiedNotice = "Reading English translation aloud."
                            } else {
                                copiedNotice = "Voice responses are disabled in Settings."
                            }
                        },
                        icon = Icons.Filled.VolumeUp,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
            item {
                GoldPrimaryButton(
                    text = "View Historical Report",
                    onClick = onContinueToHistoryInfo,
                    icon = Icons.Filled.HistoryEdu,
                )
            }
        }
    }
}

// ─── Screen 11: Historical Information ───────────────────────────────────────

@Composable
fun HistoricalInformationScreen(
    uiState: HistoriqUiState,
    onSaveReport: () -> Unit,
    onOpenSavedLibrary: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport
    val details = listOf(
        "Object Category" to report.category,
        "Estimated Period" to report.estimatedPeriod,
        "Possible Origin" to report.possibleOrigin,
        "Dynasty / Ruler" to report.dynastyOrRuler,
        "Historical Purpose" to report.historicalPurpose,
        "Cultural Importance" to report.culturalImportance,
        "Historical Background" to report.historicalBackground,
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        HistoriqTopBar(
            title = "Historical Information",
            subtitle = "Step 6 of 6 • Full Report",
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                HistoriqCard {
                    Text(
                        text = report.objectName,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    StatusPill(text = report.sourceVerificationStatus, color = AlertAmber)
                }
            }
            items(details.size) { index ->
                val (label, value) = details[index]
                HistoriqCard(contentPadding = 14.dp) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = value,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
            item {
                HistoriqCard {
                    SectionHeader(title = "Archaeological References", icon = Icons.Filled.HistoryEdu)
                    Spacer(modifier = Modifier.height(8.dp))
                    report.references.forEach { ref ->
                        Text(
                            text = "• $ref",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 3.dp),
                        )
                    }
                }
            }
            item {
                GoldPrimaryButton(
                    text = "Save Report to Library",
                    onClick = onSaveReport,
                    icon = Icons.Filled.BookmarkAdd,
                )
            }
            item {
                GoldOutlinedButton(
                    text = "Open Saved Objects",
                    onClick = onOpenSavedLibrary,
                )
            }
        }
    }
}

// ─── Screen 12: Image Enhancement ────────────────────────────────────────────

@Composable
fun ImageEnhancementScreen(
    uiState: HistoriqUiState,
    onUpdateEnhancement: (split: Float?, brightness: Float?, contrast: Float?, sharpness: Float?) -> Unit,
    onReset: () -> Unit,
    onDownload: () -> Unit,
    onBack: () -> Unit,
) {
    val c = uiState.contrast + uiState.sharpness * 0.4f
    val b = uiState.brightness * 120f + (1f - c) * 128f
    val enhanceMatrix = remember(uiState.brightness, uiState.contrast, uiState.sharpness) {
        ColorFilter.colorMatrix(
            ColorMatrix(
                floatArrayOf(
                    c, 0f, 0f, 0f, b,
                    0f, c, 0f, 0f, b,
                    0f, 0f, c, 0f, b,
                    0f, 0f, 0f, 1f, 0f,
                ),
            ),
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        HistoriqTopBar(
            title = "Image Enhancement",
            subtitle = "Before & After Comparison",
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(270.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .border(1.5.dp, AntiqueGold, RoundedCornerShape(18.dp)),
                ) {
                    // Base: Enhanced image
                    ArtifactImagePreview(
                        report = uiState.activeReport,
                        selectedImageUri = uiState.selectedImageUri,
                        colorFilter = enhanceMatrix,
                        modifier = Modifier.fillMaxSize(),
                    )
                    // Left clipped: Original image
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .drawWithContent {
                                clipRect(right = size.width * uiState.enhanceSplit) {
                                    this@drawWithContent.drawContent()
                                }
                            },
                    ) {
                        ArtifactImagePreview(
                            report = uiState.activeReport,
                            selectedImageUri = uiState.selectedImageUri,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    // Vertical gold divider indicator
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .padding(start = (320 * uiState.enhanceSplit).dp.coerceAtLeast(0.dp))
                            .width(2.dp)
                            .background(AntiqueGold),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.BottomCenter)
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Surface(
                            color = ObsidianBlack.copy(alpha = 0.78f),
                            shape = RoundedCornerShape(50),
                        ) {
                            Text(
                                "Original",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                        Surface(
                            color = ObsidianBlack.copy(alpha = 0.78f),
                            shape = RoundedCornerShape(50),
                        ) {
                            Text(
                                "Enhanced",
                                style = MaterialTheme.typography.labelSmall,
                                color = AntiqueGold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                    }
                }
            }

            item {
                HistoriqCard {
                    SectionHeader(title = "Adjustment Controls", icon = Icons.Filled.Tune)
                    Spacer(modifier = Modifier.height(10.dp))
                    LabeledSlider(
                        label = "Before / After Split",
                        value = uiState.enhanceSplit,
                        valueRange = 0.05f..0.95f,
                        onValueChange = { onUpdateEnhancement(it, null, null, null) },
                    )
                    LabeledSlider(
                        label = "Brightness",
                        value = uiState.brightness,
                        valueRange = -0.5f..0.5f,
                        onValueChange = { onUpdateEnhancement(null, it, null, null) },
                    )
                    LabeledSlider(
                        label = "Contrast",
                        value = uiState.contrast,
                        valueRange = 0.6f..2.0f,
                        onValueChange = { onUpdateEnhancement(null, null, it, null) },
                    )
                    LabeledSlider(
                        label = "Image Sharpening",
                        value = uiState.sharpness,
                        valueRange = 0f..1f,
                        onValueChange = { onUpdateEnhancement(null, null, null, it) },
                    )
                }
            }

            if (uiState.enhancementSavedBanner) {
                item {
                    StatusPill(
                        text = "Enhanced preview saved in active session",
                        color = VerifiedJade,
                    )
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    GoldOutlinedButton(
                        text = "Reset",
                        onClick = onReset,
                        icon = Icons.Filled.Refresh,
                        modifier = Modifier.weight(1f),
                    )
                    GoldPrimaryButton(
                        text = "Download Enhanced",
                        onClick = onDownload,
                        icon = Icons.Filled.Download,
                        modifier = Modifier.weight(1.4f),
                    )
                }
            }
        }
    }
}

@Composable
private fun LabeledSlider(
    label: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(
                String.format(Locale.US, "%.2f", value),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.primary,
                activeTrackColor = MaterialTheme.colorScheme.primary,
            ),
        )
    }
}
