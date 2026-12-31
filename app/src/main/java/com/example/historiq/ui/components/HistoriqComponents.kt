package com.example.historiq.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.historiq.ui.theme.AlertAmber
import com.example.historiq.ui.theme.AntiqueBronze
import com.example.historiq.ui.theme.CreamWhite
import com.example.historiq.ui.theme.CyanAccent
import com.example.historiq.ui.theme.CyanAccentLight
import com.example.historiq.ui.theme.DeepNavy
import com.example.historiq.ui.theme.DeepPurple
import com.example.historiq.ui.theme.GlassBorderCyan
import com.example.historiq.ui.theme.GlassBorderGold
import com.example.historiq.ui.theme.GlassSurfaceDark
import com.example.historiq.ui.theme.GlassSurfaceElevated
import com.example.historiq.ui.theme.GoldAccent
import com.example.historiq.ui.theme.GoldAccentLight
import com.example.historiq.ui.theme.HistoriqDisplayFont
import com.example.historiq.ui.theme.ObsidianBlack
import com.example.historiq.ui.theme.VerifiedJade
import com.example.historiq.ui.theme.WarmMuted

// ─── 1. ANCIENT GLASS BACKGROUND ─────────────────────────────────────────────

@Composable
fun AncientGlassBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val transition = rememberInfiniteTransition(label = "bg_anim")
    val offsetY by transition.animateFloat(
        initialValue = 0f,
        targetValue = 20f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "symbols_parallax",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepNavy, DeepPurple, ObsidianBlack),
                ),
            ),
    ) {
        // Floating parallax ancient symbols in background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = offsetY.dp)
                .alpha(0.06f),
        ) {
            Text("𑀓", style = MaterialTheme.typography.displaySmall, color = GoldAccent, modifier = Modifier.offset(x = 40.dp, y = 80.dp))
            Text("𑌶", style = MaterialTheme.typography.displaySmall, color = CyanAccent, modifier = Modifier.offset(x = 280.dp, y = 160.dp))
            Text("௧", style = MaterialTheme.typography.displaySmall, color = GoldAccent, modifier = Modifier.offset(x = 100.dp, y = 380.dp))
            Text("𑀥", style = MaterialTheme.typography.displaySmall, color = CyanAccent, modifier = Modifier.offset(x = 240.dp, y = 540.dp))
        }

        content()
    }
}

// ─── 2. HISTORIQ LOGO ────────────────────────────────────────────────────────

@Composable
fun HistoriqLogo(
    size: Dp = 64.dp,
    showWordmark: Boolean = true,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(GoldAccent.copy(alpha = 0.28f), Color.Transparent),
                    ),
                )
                .border(
                    BorderStroke(
                        width = 1.5.dp,
                        brush = Brush.sweepGradient(
                            colors = listOf(GoldAccent, CyanAccent, GoldAccent),
                        ),
                    ),
                    CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Canvas(modifier = Modifier.size(size * 0.62f)) {
                val w = this.size.width
                val h = this.size.height
                val stroke = Stroke(width = w * 0.07f, cap = StrokeCap.Round)
                drawLine(GoldAccent, Offset(w * 0.15f, h * 0.85f), Offset(w * 0.85f, h * 0.85f), stroke.width, StrokeCap.Round)
                drawLine(GoldAccent, Offset(w * 0.22f, h * 0.82f), Offset(w * 0.22f, h * 0.34f), stroke.width, StrokeCap.Round)
                drawLine(GoldAccent, Offset(w * 0.78f, h * 0.82f), Offset(w * 0.78f, h * 0.34f), stroke.width, StrokeCap.Round)
                drawLine(GoldAccent, Offset(w * 0.14f, h * 0.36f), Offset(w * 0.50f, h * 0.10f), stroke.width, StrokeCap.Round)
                drawLine(GoldAccent, Offset(w * 0.86f, h * 0.36f), Offset(w * 0.50f, h * 0.10f), stroke.width, StrokeCap.Round)
                drawLine(CyanAccentLight, Offset(w * 0.16f, h * 0.56f), Offset(w * 0.84f, h * 0.56f), stroke.width * 0.65f, StrokeCap.Round)
                drawCircle(GoldAccentLight, radius = w * 0.08f, center = Offset(w * 0.50f, h * 0.34f))
            }
        }
        if (showWordmark) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "HISTORIQ",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontFamily = HistoriqDisplayFont,
                    letterSpacing = 5.sp,
                ),
                color = GoldAccent,
            )
        }
    }
}

// ─── 3. FROSTED GLASS CARDS ──────────────────────────────────────────────────

@Composable
fun HistoriqCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    borderColor: Color = GlassBorderGold,
    containerColor: Color = GlassSurfaceDark,
    contentPadding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val cardModifier = if (onClick != null) modifier.clickable(onClick = onClick) else modifier
    Card(
        modifier = cardModifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(modifier = Modifier.padding(contentPadding), content = content)
    }
}

@Composable
fun RotatingBorderCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    contentPadding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val borderBrush = Brush.sweepGradient(
        colors = listOf(GoldAccent, CyanAccent, GoldAccentLight, GoldAccent),
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .border(BorderStroke(1.5.dp, borderBrush), RoundedCornerShape(20.dp))
            .background(GlassSurfaceElevated)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(contentPadding),
    ) {
        Column(content = content)
    }
}

// ─── 4. BUTTONS ──────────────────────────────────────────────────────────────

@Composable
fun GoldPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: ImageVector? = null,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = GoldAccent,
            contentColor = ObsidianBlack,
            disabledContainerColor = AntiqueBronze.copy(alpha = 0.35f),
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
        contentPadding = PaddingValues(horizontal = 20.dp),
    ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun CyanPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: ImageVector? = null,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = CyanAccent,
            contentColor = ObsidianBlack,
        ),
        contentPadding = PaddingValues(horizontal = 20.dp),
    ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun GoldOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: ImageVector? = null,
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.2.dp, GoldAccent),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = GoldAccent,
        ),
    ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

// ─── 5. TOP APP BAR ──────────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoriqTopBar(
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    actions: @Composable () -> Unit = {},
) {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldAccent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = GoldAccent,
                    )
                }
            }
        },
        actions = { actions() },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = GlassSurfaceDark.copy(alpha = 0.85f),
            titleContentColor = MaterialTheme.colorScheme.onBackground,
        ),
    )
}

// ─── 6. CONFIDENCE & STATUS PILLS ────────────────────────────────────────────

@Composable
fun AnimatedConfidenceGauge(
    label: String,
    confidence: Float,
    modifier: Modifier = Modifier,
    barColor: Color = GoldAccent,
) {
    val animatedProgress = remember { Animatable(0f) }
    LaunchedEffect(confidence) {
        animatedProgress.animateTo(
            targetValue = confidence,
            animationSpec = tween(1200, easing = FastOutSlowInEasing),
        )
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = WarmMuted,
            )
            Text(
                text = "${(animatedProgress.value * 100).toInt()}% Confidence",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = barColor,
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { animatedProgress.value.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = barColor,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )
    }
}

@Composable
fun StatusPill(
    text: String,
    color: Color = GoldAccent,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = color.copy(alpha = 0.16f),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, color.copy(alpha = 0.5f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            if (icon != null) {
                Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = color,
                maxLines = 1,
            )
        }
    }
}

@Composable
fun CyanPill(
    text: String,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier,
) {
    StatusPill(text = text, color = CyanAccent, icon = icon, modifier = modifier)
}

@Composable
fun UncertaintyNoticeBanner(
    text: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = AlertAmber.copy(alpha = 0.14f),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, AlertAmber.copy(alpha = 0.5f)),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = Icons.Filled.WarningAmber,
                contentDescription = null,
                tint = AlertAmber,
                modifier = Modifier.size(22.dp),
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = CreamWhite,
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = GoldAccent,
                modifier = Modifier.size(20.dp),
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = GoldAccent,
        )
    }
}

@Composable
fun HistoriqLoadingState(
    message: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        CircularProgressIndicator(color = GoldAccent, strokeWidth = 3.dp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = WarmMuted,
            textAlign = TextAlign.Center,
        )
    }
}

// ─── 7. FLOATING BOTTOM BAR WITH EXPANDING SCAN ORB ──────────────────────────

enum class HistoriqBottomTab(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    HOME("home", "Home", Icons.Filled.Home),
    LIBRARY("saved", "Library", Icons.Filled.CollectionsBookmark),
    SCAN("scanner", "Scan", Icons.Filled.DocumentScanner),
    GUIDE("assistant", "Guide", Icons.Filled.Psychology),
    PROFILE("profile", "Profile", Icons.Filled.Person),
}

@Composable
fun HistoriqBottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
) {
    var expandedScanMenu by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.BottomCenter,
    ) {
        // Expanded Scan Orb Options Menu (Camera, Gallery, Draw)
        if (expandedScanMenu) {
            Surface(
                color = GlassSurfaceElevated,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, GlassBorderCyan),
                modifier = Modifier
                    .offset(y = (-70).dp)
                    .padding(horizontal = 24.dp),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable {
                            expandedScanMenu = false
                            onNavigate("scanner")
                        },
                    ) {
                        Surface(color = GoldAccent, shape = CircleShape, modifier = Modifier.size(42.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Filled.CameraAlt, contentDescription = "Camera", tint = ObsidianBlack, modifier = Modifier.size(20.dp))
                            }
                        }
                        Text("Camera", style = MaterialTheme.typography.labelSmall, color = CreamWhite)
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable {
                            expandedScanMenu = false
                            onNavigate("scanner")
                        },
                    ) {
                        Surface(color = CyanAccent, shape = CircleShape, modifier = Modifier.size(42.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Filled.PhotoLibrary, contentDescription = "Gallery", tint = ObsidianBlack, modifier = Modifier.size(20.dp))
                            }
                        }
                        Text("Gallery", style = MaterialTheme.typography.labelSmall, color = CreamWhite)
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable {
                            expandedScanMenu = false
                            onNavigate("scanner")
                        },
                    ) {
                        Surface(color = VerifiedJade, shape = CircleShape, modifier = Modifier.size(42.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Filled.Create, contentDescription = "Draw", tint = ObsidianBlack, modifier = Modifier.size(20.dp))
                            }
                        }
                        Text("Draw", style = MaterialTheme.typography.labelSmall, color = CreamWhite)
                    }
                }
            }
        }

        // Floating Frosted Dock Container
        Surface(
            color = GlassSurfaceDark.copy(alpha = 0.92f),
            shape = RoundedCornerShape(28.dp),
            border = BorderStroke(1.dp, GlassBorderGold),
            shadowElevation = 8.dp,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                HistoriqBottomTab.entries.forEach { tab ->
                    val selected = currentRoute == tab.route

                    if (tab == HistoriqBottomTab.SCAN) {
                        // Raised Glowing Orb Center Action Button
                        Surface(
                            onClick = { expandedScanMenu = !expandedScanMenu },
                            shape = CircleShape,
                            color = GoldAccent,
                            border = BorderStroke(2.dp, CyanAccent),
                            shadowElevation = 10.dp,
                            modifier = Modifier
                                .size(52.dp)
                                .offset(y = (-10).dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.DocumentScanner,
                                    contentDescription = "Scan Inscription",
                                    tint = ObsidianBlack,
                                    modifier = Modifier.size(26.dp),
                                )
                            }
                        }
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onNavigate(tab.route) },
                        ) {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.label,
                                tint = if (selected) GoldAccent else WarmMuted,
                                modifier = Modifier.size(22.dp),
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) GoldAccent else WarmMuted,
                            )
                            if (selected) {
                                Box(
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(width = 12.dp, height = 2.dp)
                                        .clip(CircleShape)
                                        .background(CyanAccent),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// ─── 8. GLOWING GUIDE ORB & SKELETON LOADER ──────────────────────────────────

@Composable
fun GlowingGuideOrb(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "orb_pulse")
    val pulseScale by transition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "scale",
    )

    Box(
        modifier = modifier
            .size(56.dp)
            .graphicsLayer {
                scaleX = pulseScale
                scaleY = pulseScale
            }
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    colors = listOf(CyanAccent, GoldAccent, Color.Transparent),
                ),
            )
            .border(1.5.dp, GoldAccentLight, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Filled.Psychology,
            contentDescription = null,
            tint = ObsidianBlack,
            modifier = Modifier.size(30.dp),
        )
    }
}

@Composable
fun CharacterFlipCard(
    character: String,
    phonetics: String,
    sound: String?,
    meaning: String?,
    confidence: Float,
    modifier: Modifier = Modifier,
) {
    var isFlipped by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .size(width = 100.dp, height = 110.dp)
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, if (isFlipped) CyanAccent else GlassBorderGold, RoundedCornerShape(14.dp))
            .background(if (isFlipped) GlassSurfaceElevated else GlassSurfaceDark)
            .clickable { isFlipped = !isFlipped }
            .padding(8.dp),
        contentAlignment = Alignment.Center,
    ) {
        if (!isFlipped) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(character, style = MaterialTheme.typography.headlineMedium, color = GoldAccent)
                Text(phonetics, style = MaterialTheme.typography.labelSmall, color = WarmMuted)
                Text("${(confidence * 100).toInt()}%", style = MaterialTheme.typography.labelSmall, color = CyanAccent)
            }
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(sound ?: "Phonetic", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = CyanAccent, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(4.dp))
                Text(meaning ?: "Glyph unit", style = MaterialTheme.typography.labelSmall, color = CreamWhite, textAlign = TextAlign.Center, maxLines = 2)
            }
        }
    }
}

@Composable
fun LiquidPageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(pageCount) { index ->
            val selected = currentPage == index
            Box(
                modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .height(8.dp)
                    .width(if (selected) 28.dp else 8.dp)
                    .clip(CircleShape)
                    .background(
                        if (selected) GoldAccent else WarmMuted.copy(alpha = 0.4f),
                    ),
            )
        }
    }
}

@Composable
fun SampleDemoBadge(modifier: Modifier = Modifier) {
    StatusPill(
        text = "Demo AI Epigraphist",
        color = VerifiedJade,
        icon = Icons.Filled.AutoAwesome,
        modifier = modifier,
    )
}
