package com.example.historiq.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import com.example.historiq.ui.components.AncientGlassBackground
import com.example.historiq.ui.components.AnimatedConfidenceGauge
import com.example.historiq.ui.components.CyanPill
import com.example.historiq.ui.components.GoldOutlinedButton
import com.example.historiq.ui.components.GoldPrimaryButton
import com.example.historiq.ui.components.HistoriqCard
import com.example.historiq.ui.components.HistoriqTopBar
import com.example.historiq.ui.components.SectionHeader
import com.example.historiq.ui.components.StatusPill
import com.example.historiq.ui.components.UncertaintyNoticeBanner
import com.example.historiq.ui.theme.AlertAmber
import com.example.historiq.ui.theme.CreamWhite
import com.example.historiq.ui.theme.CyanAccent
import com.example.historiq.ui.theme.GlassBorderCyan
import com.example.historiq.ui.theme.GlassBorderGold
import com.example.historiq.ui.theme.GlassSurfaceDark
import com.example.historiq.ui.theme.GlassSurfaceElevated
import com.example.historiq.ui.theme.GoldAccent
import com.example.historiq.ui.theme.ObsidianBlack
import com.example.historiq.ui.theme.VerifiedJade
import com.example.historiq.ui.theme.WarmMuted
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

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "AI Text Restoration",
                subtitle = "Reconstruction Preview",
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
                            color = WarmMuted,
                        )
                    }
                }
                item {
                    HistoriqCard(borderColor = AlertAmber.copy(alpha = 0.6f)) {
                        SectionHeader(title = "AI-Reconstructed Text", icon = Icons.Filled.AutoAwesome)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = reconstructedAnnotated,
                            style = MaterialTheme.typography.titleMedium,
                            color = CreamWhite,
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        AnimatedConfidenceGauge(
                            label = "Overall Reconstruction Confidence",
                            confidence = report.restorationConfidence,
                            barColor = AlertAmber,
                        )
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

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "Translation",
                subtitle = "Tamil & English Renderings",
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
                        Text("Original Ancient Text", style = MaterialTheme.typography.labelMedium, color = GoldAccent)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(report.originalText, style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                    }
                }
                item {
                    HistoriqCard {
                        SectionHeader(title = "Tamil Translation (தமிழ்)", icon = Icons.Filled.Translate)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(report.tamilTranslation, style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                    }
                }
                item {
                    HistoriqCard {
                        SectionHeader(title = "English Translation", icon = Icons.Filled.Translate)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(report.englishTranslation, style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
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
                            text = "Listen TTS",
                            onClick = {
                                tts.speak(report.englishTranslation, TextToSpeech.QUEUE_FLUSH, null, "historiq_translation")
                                copiedNotice = "Reading English translation aloud."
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
}

// ─── Screen 11: Historical Information & Script Details (Glass Tabs) ─────────

@Composable
fun HistoricalInformationScreen(
    uiState: HistoriqUiState,
    onSaveReport: () -> Unit,
    onOpenSavedLibrary: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport
    var selectedTab by remember { mutableStateOf(0) } // 0=Overview, 1=Characters, 2=Timeline, 3=Map, 4=Sources

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "Script Details & History",
                subtitle = report.objectName,
                onBack = onBack,
            )

            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = GlassSurfaceDark,
                contentColor = GoldAccent,
            ) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Overview", color = CreamWhite) })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Characters", color = CreamWhite) })
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Timeline", color = CreamWhite) })
                Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text("Map", color = CreamWhite) })
                Tab(selected = selectedTab == 4, onClick = { selectedTab = 4 }, text = { Text("Sources", color = CreamWhite) })
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                when (selectedTab) {
                    0 -> {
                        // Overview Tab
                        item {
                            HistoriqCard {
                                Text(report.objectName, style = MaterialTheme.typography.headlineMedium, color = GoldAccent)
                                Spacer(modifier = Modifier.height(4.dp))
                                StatusPill(text = report.sourceVerificationStatus, color = AlertAmber)
                                Spacer(modifier = Modifier.height(10.dp))
                                Text("Period: ${report.estimatedPeriod}", style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                                Text("Dynasty: ${report.dynastyOrRuler}", style = MaterialTheme.typography.bodyLarge, color = CyanAccent)
                                Text("Origin: ${report.possibleOrigin}", style = MaterialTheme.typography.bodyLarge, color = WarmMuted)
                            }
                        }
                        item {
                            HistoriqCard {
                                SectionHeader(title = "Historical Purpose & Background", icon = Icons.Filled.HistoryEdu)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(report.historicalPurpose, style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(report.historicalBackground, style = MaterialTheme.typography.bodyMedium, color = WarmMuted)
                            }
                        }
                    }
                    1 -> {
                        // Characters Tab
                        item {
                            HistoriqCard {
                                SectionHeader(title = "Recognized Epigraphic Glyphs")
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(report.recognizedCharacters.joinToString("   "), style = MaterialTheme.typography.displaySmall, color = GoldAccent)
                            }
                        }
                    }
                    2 -> {
                        // Interactive Timeline Tab
                        items(uiState.timelineEvents) { event ->
                            HistoriqCard(borderColor = if (event.isCurrentObjectEra) GoldAccent else GlassBorderGold) {
                                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    CyanPill(text = event.yearRange)
                                    if (event.isCurrentObjectEra) StatusPill(text = "Active Era", color = GoldAccent)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(event.title, style = MaterialTheme.typography.titleLarge, color = CreamWhite)
                                Text(event.dynasty, style = MaterialTheme.typography.labelSmall, color = GoldAccent)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(event.description, style = MaterialTheme.typography.bodyMedium, color = WarmMuted)
                            }
                        }
                    }
                    3 -> {
                        // Glowing Region Map Tab
                        item {
                            HistoriqCard(borderColor = GlassBorderCyan) {
                                SectionHeader(title = "Glowing Geographic Origin Map", icon = Icons.Filled.Map)
                                Spacer(modifier = Modifier.height(10.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(GlassSurfaceElevated)
                                        .border(1.dp, CyanAccent, RoundedCornerShape(16.dp)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("🗺️ Map Marker: Cauvery Delta Complex", style = MaterialTheme.typography.titleMedium, color = CyanAccent)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text("Lat: 10.7860° N, Lon: 79.1378° E (Tamil Nadu)", style = MaterialTheme.typography.labelSmall, color = WarmMuted)
                                    }
                                }
                            }
                        }
                    }
                    4 -> {
                        // Academic Sources Tab
                        item {
                            HistoriqCard {
                                SectionHeader(title = "Epigraphic Citations & References", icon = Icons.Filled.HistoryEdu)
                                Spacer(modifier = Modifier.height(8.dp))
                                report.references.forEach { ref ->
                                    Text("• $ref", style = MaterialTheme.typography.bodyMedium, color = CreamWhite, modifier = Modifier.padding(vertical = 3.dp))
                                }
                            }
                        }
                    }
                }

                item {
                    GoldPrimaryButton(
                        text = "Save Report to Private Library",
                        onClick = onSaveReport,
                        icon = Icons.Filled.BookmarkAdd,
                    )
                }
                item {
                    GoldOutlinedButton(
                        text = "Open Saved Library",
                        onClick = onOpenSavedLibrary,
                    )
                }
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

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "Image Enhancement",
                subtitle = "Before & After Split Comparison",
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
                            .border(1.5.dp, GoldAccent, RoundedCornerShape(18.dp)),
                    ) {
                        ArtifactImagePreview(
                            report = uiState.activeReport,
                            selectedImageUri = uiState.selectedImageUri,
                            colorFilter = enhanceMatrix,
                            modifier = Modifier.fillMaxSize(),
                        )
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
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(start = (320 * uiState.enhanceSplit).dp.coerceAtLeast(0.dp))
                                .width(2.dp)
                                .background(GoldAccent),
                        )
                    }
                }

                item {
                    HistoriqCard {
                        SectionHeader(title = "Adjustment Sliders", icon = Icons.Filled.Tune)
                        Spacer(modifier = Modifier.height(8.dp))
                        LabeledSlider("Before/After Split", uiState.enhanceSplit, 0.05f..0.95f) { onUpdateEnhancement(it, null, null, null) }
                        LabeledSlider("Brightness", uiState.brightness, -0.5f..0.5f) { onUpdateEnhancement(null, it, null, null) }
                        LabeledSlider("Contrast", uiState.contrast, 0.6f..2.0f) { onUpdateEnhancement(null, null, it, null) }
                        LabeledSlider("Sharpening", uiState.sharpness, 0f..1f) { onUpdateEnhancement(null, null, null, it) }
                    }
                }

                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        GoldOutlinedButton("Reset", onClick = onReset, icon = Icons.Filled.Refresh, modifier = Modifier.weight(1f))
                        GoldPrimaryButton("Save Enhanced", onClick = onDownload, icon = Icons.Filled.Download, modifier = Modifier.weight(1.4f))
                    }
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
            Text(label, style = MaterialTheme.typography.labelMedium, color = CreamWhite)
            Text(String.format(Locale.US, "%.2f", value), style = MaterialTheme.typography.labelMedium, color = GoldAccent)
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            colors = SliderDefaults.colors(thumbColor = GoldAccent, activeTrackColor = GoldAccent),
        )
    }
}
