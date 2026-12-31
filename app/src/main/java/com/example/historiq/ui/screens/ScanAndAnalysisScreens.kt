package com.example.historiq.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Compare
import androidx.compose.material.icons.filled.Crop
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.historiq.R
import com.example.historiq.model.DamageType
import com.example.historiq.model.HistoricalObjectReport
import com.example.historiq.model.HistoriqUiState
import com.example.historiq.ui.components.AncientGlassBackground
import com.example.historiq.ui.components.AnimatedConfidenceGauge
import com.example.historiq.ui.components.CharacterFlipCard
import com.example.historiq.ui.components.CyanPill
import com.example.historiq.ui.components.GoldOutlinedButton
import com.example.historiq.ui.components.GoldPrimaryButton
import com.example.historiq.ui.components.HistoriqCard
import com.example.historiq.ui.components.HistoriqLoadingState
import com.example.historiq.ui.components.HistoriqTopBar
import com.example.historiq.ui.components.SampleDemoBadge
import com.example.historiq.ui.components.SectionHeader
import com.example.historiq.ui.components.StatusPill
import com.example.historiq.ui.components.UncertaintyNoticeBanner
import com.example.historiq.ui.theme.AlertAmber
import com.example.historiq.ui.theme.CreamWhite
import com.example.historiq.ui.theme.CyanAccent
import com.example.historiq.ui.theme.DamageCoral
import com.example.historiq.ui.theme.GlassBorderCyan
import com.example.historiq.ui.theme.GlassBorderGold
import com.example.historiq.ui.theme.GlassSurfaceDark
import com.example.historiq.ui.theme.GlassSurfaceElevated
import com.example.historiq.ui.theme.GoldAccent
import com.example.historiq.ui.theme.ObsidianBlack
import com.example.historiq.ui.theme.VerifiedJade
import com.example.historiq.ui.theme.WarmMuted

@Composable
internal fun ArtifactImagePreview(
    report: HistoricalObjectReport,
    selectedImageUri: String?,
    modifier: Modifier = Modifier,
    colorFilter: ColorFilter? = null,
) {
    val context = LocalContext.current
    val decodedBitmap: Bitmap? = remember(selectedImageUri) {
        selectedImageUri?.let { uriStr ->
            runCatching {
                context.contentResolver.openInputStream(Uri.parse(uriStr))?.use { stream ->
                    BitmapFactory.decodeStream(stream)
                }
            }.getOrNull()
        }
    }
    if (decodedBitmap != null) {
        Image(
            bitmap = decodedBitmap.asImageBitmap(),
            contentDescription = report.objectName,
            contentScale = ContentScale.Crop,
            colorFilter = colorFilter,
            modifier = modifier,
        )
    } else {
        val drawableRes = if (report.usesSculptureImage) {
            R.drawable.img_bronze_sculpture
        } else {
            R.drawable.img_stone_inscription
        }
        Image(
            painter = painterResource(id = drawableRes),
            contentDescription = report.objectName,
            contentScale = ContentScale.Crop,
            colorFilter = colorFilter,
            modifier = modifier,
        )
    }
}

// ─── Screen 5: Ancient Object Scanner ────────────────────────────────────────

@Composable
fun ScannerScreen(
    uiState: HistoriqUiState,
    onGalleryImageSelected: (String?) -> Unit,
    onScanAndAnalyze: () -> Unit,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED,
        )
    }
    var flashEnabled by remember { mutableStateOf(false) }
    var zoomLevel by remember { mutableStateOf(1.0f) }
    var showCropOverlay by remember { mutableStateOf(false) }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        hasCameraPermission = granted
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) {
            onGalleryImageSelected(uri.toString())
        }
    }

    // Laser scan animation
    val transition = rememberInfiniteTransition(label = "laser")
    val laserY by transition.animateFloat(
        initialValue = 0f,
        targetValue = 260f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "laser_y",
    )

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "Ancient Object Scanner",
                subtitle = "Holographic Reticle Camera",
                onBack = onBack,
                actions = { SampleDemoBadge(modifier = Modifier.padding(end = 12.dp)) },
            )

            if (uiState.isAnalyzing) {
                HistoriqLoadingState(
                    message = uiState.analysisMessage.ifBlank { "Scanning surface texture..." },
                    modifier = Modifier.weight(1f),
                )
                return@AncientGlassBackground
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Holographic Frame Viewfinder with Laser Line & Corner Brackets
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(280.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .border(1.5.dp, GoldAccent, RoundedCornerShape(20.dp)),
                    ) {
                        ArtifactImagePreview(
                            report = uiState.activeReport,
                            selectedImageUri = uiState.selectedImageUri,
                            modifier = Modifier.fillMaxSize(),
                        )

                        // Laser scan line overlay
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val stroke = Stroke(width = 3.dp.toPx())
                            drawLine(
                                color = CyanAccent,
                                start = Offset(0f, laserY.dp.toPx()),
                                end = Offset(size.width, laserY.dp.toPx()),
                                strokeWidth = stroke.width,
                            )
                        }

                        // Holographic Corner Brackets
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                                .border(1.dp, CyanAccent.copy(alpha = 0.6f), RoundedCornerShape(12.dp)),
                        )

                        // Live Blur & Lighting Feedback Pill
                        Row(
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .padding(12.dp),
                        ) {
                            StatusPill(
                                text = "Good Lighting • Phone Steady",
                                color = VerifiedJade,
                                icon = Icons.Filled.CheckCircle,
                            )
                        }

                        // Camera Controls Bar (Flash, Zoom, Crop)
                        Row(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .background(GlassSurfaceDark.copy(alpha = 0.85f))
                                .padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            IconButton(onClick = { flashEnabled = !flashEnabled }) {
                                Icon(Icons.Filled.FlashOn, contentDescription = "Flash", tint = if (flashEnabled) GoldAccent else WarmMuted)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.ZoomIn, contentDescription = "Zoom", tint = CyanAccent, modifier = Modifier.size(18.dp))
                                Text(" ${String.format("%.1f", zoomLevel)}x", style = MaterialTheme.typography.labelSmall, color = CreamWhite)
                            }
                            IconButton(onClick = { showCropOverlay = !showCropOverlay }) {
                                Icon(Icons.Filled.Crop, contentDescription = "Crop", tint = if (showCropOverlay) CyanAccent else WarmMuted)
                            }
                        }
                    }
                }

                item {
                    HistoriqCard {
                        SectionHeader(title = "Scan Controls", icon = Icons.Filled.Tune)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Zoom Level", style = MaterialTheme.typography.labelMedium, color = WarmMuted)
                        Slider(
                            value = zoomLevel,
                            onValueChange = { zoomLevel = it },
                            valueRange = 1.0f..4.0f,
                            colors = SliderDefaults.colors(thumbColor = GoldAccent, activeTrackColor = GoldAccent),
                        )
                    }
                }

                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        GoldOutlinedButton(
                            text = "Import Gallery",
                            onClick = {
                                galleryLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                                )
                            },
                            icon = Icons.Filled.PhotoLibrary,
                            modifier = Modifier.weight(1f),
                        )
                        GoldPrimaryButton(
                            text = "Scan & Analyze",
                            onClick = onScanAndAnalyze,
                            icon = Icons.Filled.AutoAwesome,
                            modifier = Modifier.weight(1.3f),
                        )
                    }
                }
            }
        }
    }
}

// ─── Screen 6: Object Identification & Multi-Stage Processing ─────────────────

@Composable
fun ObjectIdentificationScreen(
    uiState: HistoriqUiState,
    onContinueToLanguage: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "Object Identification",
                subtitle = "Multi-Stage Neural Analysis",
                onBack = onBack,
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item {
                    HistoriqCard(borderColor = GlassBorderCyan) {
                        SectionHeader(title = "Multi-Stage Analysis Pipeline", icon = Icons.Filled.AutoAwesome)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            StatusPill(text = "1. Enhancing", color = VerifiedJade)
                            StatusPill(text = "2. Detecting", color = VerifiedJade)
                            StatusPill(text = "3. Script ID", color = VerifiedJade)
                            StatusPill(text = "4. History", color = VerifiedJade)
                        }
                    }
                }

                item {
                    HistoriqCard {
                        Text(report.objectName, style = MaterialTheme.typography.headlineMedium, color = GoldAccent)
                        Spacer(modifier = Modifier.height(4.dp))
                        CyanPill(text = report.category)
                        Spacer(modifier = Modifier.height(12.dp))
                        AnimatedConfidenceGauge(
                            label = "Object Classifier Confidence",
                            confidence = report.objectConfidence,
                        )
                    }
                }

                item {
                    HistoriqCard {
                        SectionHeader(title = "Estimated Period & Origin", icon = Icons.Filled.FindInPage)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Period: ${report.estimatedPeriod}", style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Origin: ${report.possibleOrigin}", style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                    }
                }

                item {
                    GoldPrimaryButton(
                        text = "Proceed to Script Identification",
                        onClick = onContinueToLanguage,
                        icon = Icons.Filled.Translate,
                    )
                }
            }
        }
    }
}

// ─── Screen 7: AI Language & Script Detection ────────────────────────────────

@Composable
fun LanguageDetectionScreen(
    uiState: HistoriqUiState,
    onContinueToDamage: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "AI Language Detection",
                subtitle = "Script vs Language Identification",
                onBack = onBack,
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item {
                    UncertaintyNoticeBanner(
                        text = "IMPORTANT: Script (letterform geometry) is distinct from Language (words & syntax). Grantha and Tamil-Brahmi scripts can encode Old Tamil, Sanskrit, or bilingual grants.",
                    )
                }

                item {
                    HistoriqCard(borderColor = GlassBorderGold) {
                        CyanPill(text = "Detected Script Family")
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(report.detectedScript, style = MaterialTheme.typography.headlineMedium, color = GoldAccent)
                        Spacer(modifier = Modifier.height(10.dp))
                        AnimatedConfidenceGauge(
                            label = "Script Paleography Confidence",
                            confidence = report.scriptConfidence,
                            barColor = CyanAccent,
                        )
                    }
                }

                item {
                    HistoriqCard {
                        SectionHeader(title = "Character Details Flip Cards")
                        Spacer(modifier = Modifier.height(8.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(report.characterBoxDetails) { detail ->
                                CharacterFlipCard(
                                    character = detail.character,
                                    phonetics = detail.phonetics,
                                    sound = detail.sound,
                                    meaning = detail.meaning,
                                    confidence = detail.confidence,
                                )
                            }
                        }
                    }
                }

                item {
                    GoldPrimaryButton(
                        text = "Detect Damaged Glyphs",
                        onClick = onContinueToDamage,
                        icon = Icons.Filled.FindInPage,
                    )
                }
            }
        }
    }
}

// ─── Screen 8: Damaged Letter Detection ──────────────────────────────────────

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DamagedLetterDetectionScreen(
    uiState: HistoriqUiState,
    onToggleOverlay: () -> Unit,
    onSelectFilter: (DamageType?) -> Unit,
    onToggleEnhancedTextMode: () -> Unit,
    onToggleMissingSuggestions: () -> Unit,
    onOpenImageComparison: () -> Unit,
    onContinueToRestoration: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "Damaged Letter Detection",
                subtitle = "Surface Erosion & Spalling Filter",
                onBack = onBack,
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item {
                    HistoriqCard {
                        SectionHeader(title = "Filter Damage Types", icon = Icons.Filled.Tune)
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            FilterChip(
                                selected = uiState.highlightedDamageFilter == null,
                                onClick = { onSelectFilter(null) },
                                label = { Text("All Zone Types (${report.damageRegions.size})") },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = GoldAccent, selectedLabelColor = ObsidianBlack),
                            )
                            DamageType.entries.forEach { dt ->
                                val count = report.damageRegions.count { it.type == dt }
                                FilterChip(
                                    selected = uiState.highlightedDamageFilter == dt,
                                    onClick = { onSelectFilter(dt) },
                                    label = { Text("${dt.label} ($count)") },
                                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = CyanAccent, selectedLabelColor = ObsidianBlack),
                                )
                            }
                        }
                    }
                }

                items(report.damageRegions) { region ->
                    HistoriqCard(borderColor = DamageCoral) {
                        StatusPill(text = region.label, color = DamageCoral)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(region.description, style = MaterialTheme.typography.bodyMedium, color = CreamWhite)
                    }
                }

                item {
                    GoldPrimaryButton(
                        text = "Proceed to AI Text Restoration",
                        onClick = onContinueToRestoration,
                        icon = Icons.Filled.AutoAwesome,
                    )
                }
            }
        }
    }
}
