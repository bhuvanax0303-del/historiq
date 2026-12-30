package com.example.historiq.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Compare
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.example.historiq.ui.components.ConfidenceBar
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
import com.example.historiq.ui.theme.AntiqueGold
import com.example.historiq.ui.theme.DamageCoral
import com.example.historiq.ui.theme.ObsidianBlack
import com.example.historiq.ui.theme.VerifiedJade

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
    var cameraFeedback by remember { mutableStateOf<String?>(null) }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        hasCameraPermission = granted
        cameraFeedback = if (granted) {
            "Camera permission granted. Frame the inscription clearly inside the reticle, then tap Scan & Analyze."
        } else {
            "Camera permission denied. You can still upload an inscription photo from your gallery or test with the built-in temple sample."
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) {
            onGalleryImageSelected(uri.toString())
            cameraFeedback = "Image loaded from gallery. Ready for analysis."
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        HistoriqTopBar(
            title = "Ancient Object Scanner",
            subtitle = "Capture or upload an artifact",
            onBack = onBack,
            actions = { SampleDemoBadge(modifier = Modifier.padding(end = 12.dp)) },
        )

        if (uiState.isAnalyzing) {
            HistoriqLoadingState(
                message = uiState.analysisMessage.ifBlank { "Analyzing inscription..." },
                modifier = Modifier.weight(1f),
            )
            return@Column
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .border(1.5.dp, AntiqueGold, RoundedCornerShape(20.dp)),
                ) {
                    ArtifactImagePreview(
                        report = uiState.activeReport,
                        selectedImageUri = uiState.selectedImageUri,
                        modifier = Modifier.fillMaxSize(),
                    )
                    // Viewfinder corner guides
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val pad = 28f
                        val len = 54f
                        val stroke = 5f
                        val c = AntiqueGold
                        drawLine(c, Offset(pad, pad), Offset(pad + len, pad), stroke)
                        drawLine(c, Offset(pad, pad), Offset(pad, pad + len), stroke)
                        drawLine(c, Offset(size.width - pad, pad), Offset(size.width - pad - len, pad), stroke)
                        drawLine(c, Offset(size.width - pad, pad), Offset(size.width - pad, pad + len), stroke)
                        drawLine(c, Offset(pad, size.height - pad), Offset(pad + len, size.height - pad), stroke)
                        drawLine(c, Offset(pad, size.height - pad), Offset(pad, size.height - pad - len), stroke)
                        drawLine(c, Offset(size.width - pad, size.height - pad), Offset(size.width - pad - len, size.height - pad), stroke)
                        drawLine(c, Offset(size.width - pad, size.height - pad), Offset(size.width - pad, size.height - pad - len), stroke)
                    }
                    Surface(
                        color = ObsidianBlack.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(12.dp),
                    ) {
                        Text(
                            text = if (uiState.selectedImageUri != null) "Gallery Image Preview"
                            else "Sample Temple Inscription",
                            style = MaterialTheme.typography.labelSmall,
                            color = AntiqueGold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        )
                    }
                }
            }

            if (cameraFeedback != null) {
                item {
                    UncertaintyNoticeBanner(text = cameraFeedback!!)
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    GoldOutlinedButton(
                        text = if (hasCameraPermission) "Capture" else "Camera Access",
                        onClick = {
                            if (hasCameraPermission) {
                                cameraFeedback = "Simulated capture ready with current preview frame."
                            } else {
                                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        },
                        icon = Icons.Filled.CameraAlt,
                        modifier = Modifier.weight(1f),
                    )
                    GoldOutlinedButton(
                        text = "Gallery",
                        onClick = {
                            galleryLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                            )
                        },
                        icon = Icons.Filled.PhotoLibrary,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            item {
                HistoriqCard {
                    SectionHeader(title = "Capture Guidelines", icon = Icons.Filled.CheckCircle)
                    Spacer(modifier = Modifier.height(10.dp))
                    listOf(
                        "Hold the phone parallel to the stone or manuscript surface.",
                        "Use soft angled daylight to reveal shallow carved grooves.",
                        "Avoid harsh flash glare over wet or polished granite.",
                        "Include the full damaged span so erosion context is preserved.",
                    ).forEach { tip ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text("•", color = MaterialTheme.colorScheme.primary)
                            Text(
                                text = tip,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            item {
                GoldPrimaryButton(
                    text = "Scan and Analyze",
                    onClick = onScanAndAnalyze,
                    icon = Icons.Filled.AutoAwesome,
                )
            }
        }
    }
}

// ─── Screen 6: Object Identification ─────────────────────────────────────────

@Composable
fun ObjectIdentificationScreen(
    uiState: HistoriqUiState,
    onContinueToLanguage: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        HistoriqTopBar(
            title = "Object Identification",
            subtitle = "Step 1 of 6 • Classification",
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                ArtifactImagePreview(
                    report = report,
                    selectedImageUri = uiState.selectedImageUri,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(18.dp)),
                )
            }
            item {
                HistoriqCard {
                    StatusPill(text = report.category, icon = Icons.Filled.AutoAwesome)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = report.objectName,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    ConfidenceBar(
                        label = "AI Object Classification Confidence",
                        confidence = report.objectConfidence,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Possible Period: ${report.estimatedPeriod}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            item {
                UncertaintyNoticeBanner(
                    text = "Demo AI classification is shown for workflow preview. Confirm material dating and provenance with museum or epigraphy specialists.",
                )
            }
            item {
                GoldPrimaryButton(
                    text = "Continue to Language Detection",
                    onClick = onContinueToLanguage,
                    icon = Icons.Filled.Translate,
                )
            }
        }
    }
}

// ─── Screen 7: AI Language Detection ─────────────────────────────────────────

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LanguageDetectionScreen(
    uiState: HistoriqUiState,
    onContinueToDamage: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        HistoriqTopBar(
            title = "AI Language Detection",
            subtitle = "Step 2 of 6 • Script vs. Language",
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                ArtifactImagePreview(
                    report = report,
                    selectedImageUri = uiState.selectedImageUri,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clip(RoundedCornerShape(16.dp)),
                )
            }
            item {
                HistoriqCard {
                    SectionHeader(title = "Script Identification", icon = Icons.Filled.Translate)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = report.detectedScript,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    ConfidenceBar(
                        label = "Writing System Confidence",
                        confidence = report.scriptConfidence,
                    )
                }
            }
            item {
                HistoriqCard {
                    SectionHeader(title = "Possible Language", icon = Icons.Filled.AutoAwesome)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = report.possibleLanguage,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = report.languageNote,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            item {
                HistoriqCard {
                    SectionHeader(title = "Recognized Ancient Characters")
                    Spacer(modifier = Modifier.height(10.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        report.recognizedCharacters.forEach { glyph ->
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            ) {
                                Text(
                                    text = glyph,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Original OCR Preview",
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
                GoldPrimaryButton(
                    text = "Detect Damaged Letters",
                    onClick = onContinueToDamage,
                    icon = Icons.Filled.FindInPage,
                )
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
    onToggleEnhancedText: () -> Unit,
    onToggleMissingSuggestions: () -> Unit,
    onOpenImageComparison: () -> Unit,
    onContinueToRestoration: () -> Unit,
    onBack: () -> Unit,
) {
    val report = uiState.activeReport
    val filteredRegions = report.damageRegions.filter {
        uiState.highlightedDamageFilter == null || it.type == uiState.highlightedDamageFilter
    }
    val enhancedFilter = remember {
        ColorFilter.colorMatrix(
            ColorMatrix().apply {
                setToScale(1.22f, 1.18f, 1.12f, 1f)
            },
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        HistoriqTopBar(
            title = "Damaged Letter Detection",
            subtitle = "Step 3 of 6 • Surface Inspection",
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .border(1.5.dp, AntiqueGold, RoundedCornerShape(18.dp)),
                ) {
                    ArtifactImagePreview(
                        report = report,
                        selectedImageUri = uiState.selectedImageUri,
                        colorFilter = if (uiState.enhancedTextMode) enhancedFilter else null,
                        modifier = Modifier.fillMaxSize(),
                    )
                    if (uiState.showDamageOverlay) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            filteredRegions.forEach { region ->
                                val boxColor = when (region.type) {
                                    DamageType.FADED -> AntiqueGold
                                    DamageType.BROKEN -> AlertAmber
                                    DamageType.MISSING -> DamageCoral
                                    DamageType.EROSION -> Color(0xFF7FA6C9)
                                }
                                val topLeft = Offset(
                                    size.width * region.leftFraction,
                                    size.height * region.topFraction,
                                )
                                val rectSize = Size(
                                    size.width * region.widthFraction,
                                    size.height * region.heightFraction,
                                )
                                drawRect(
                                    color = boxColor.copy(alpha = 0.22f),
                                    topLeft = topLeft,
                                    size = rectSize,
                                )
                                drawRect(
                                    color = boxColor,
                                    topLeft = topLeft,
                                    size = rectSize,
                                    style = Stroke(width = 3.5f),
                                )
                            }
                        }
                    }
                    Surface(
                        color = ObsidianBlack.copy(alpha = 0.78f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp),
                    ) {
                        Text(
                            text = if (uiState.enhancedTextMode) "Enhanced View" else "Original View",
                            style = MaterialTheme.typography.labelSmall,
                            color = VerifiedJade,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        )
                    }
                }
            }

            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    FilterChip(
                        selected = uiState.highlightedDamageFilter == null,
                        onClick = { onSelectFilter(null) },
                        label = { Text("All (${report.damageRegions.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = ObsidianBlack,
                        ),
                    )
                    DamageType.entries.forEach { type ->
                        FilterChip(
                            selected = uiState.highlightedDamageFilter == type,
                            onClick = { onSelectFilter(type) },
                            label = { Text(type.label.substringBefore(" ")) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = ObsidianBlack,
                            ),
                        )
                    }
                }
            }

            // Four required separate actions
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        GoldOutlinedButton(
                            text = if (uiState.showDamageOverlay) "Hide Damaged" else "Detect Damaged",
                            onClick = onToggleOverlay,
                            icon = Icons.Filled.FindInPage,
                            modifier = Modifier.weight(1f),
                        )
                        GoldOutlinedButton(
                            text = if (uiState.enhancedTextMode) "Original Text" else "Enhance Text",
                            onClick = onToggleEnhancedText,
                            icon = Icons.Filled.Tune,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        GoldOutlinedButton(
                            text = "Suggest Missing",
                            onClick = {
                                onToggleMissingSuggestions()
                                onContinueToRestoration()
                            },
                            icon = Icons.Filled.AutoAwesome,
                            modifier = Modifier.weight(1f),
                        )
                        GoldOutlinedButton(
                            text = "Compare Images",
                            onClick = onOpenImageComparison,
                            icon = Icons.Filled.Compare,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            item {
                SectionHeader(title = "Detected Surface Zones", icon = Icons.Filled.FindInPage)
            }

            items(filteredRegions.size) { index ->
                val region = filteredRegions[index]
                val zoneColor = when (region.type) {
                    DamageType.FADED -> AntiqueGold
                    DamageType.BROKEN -> AlertAmber
                    DamageType.MISSING -> DamageCoral
                    DamageType.EROSION -> Color(0xFF7FA6C9)
                }
                HistoriqCard(borderColor = zoneColor.copy(alpha = 0.55f), contentPadding = 12.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(zoneColor),
                            )
                            Text(region.label, style = MaterialTheme.typography.titleMedium)
                        }
                        Text(
                            text = region.type.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = zoneColor,
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = region.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ConfidenceBar(
                        label = "Degradation Severity",
                        confidence = region.severity,
                        barColor = zoneColor,
                    )
                }
            }

            item {
                GoldPrimaryButton(
                    text = "Continue to AI Text Restoration",
                    onClick = onContinueToRestoration,
                    icon = Icons.Filled.AutoAwesome,
                )
            }
        }
    }
}
