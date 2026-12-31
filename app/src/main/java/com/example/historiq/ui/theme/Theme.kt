package com.example.historiq.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val HistoriqDarkColorScheme = darkColorScheme(
    primary = GoldAccent,
    onPrimary = ObsidianBlack,
    primaryContainer = Color(0xFF2A200B),
    onPrimaryContainer = GoldAccentLight,
    secondary = CyanAccent,
    onSecondary = ObsidianBlack,
    secondaryContainer = Color(0xFF0F3033),
    onSecondaryContainer = CyanAccentLight,
    tertiary = VerifiedJade,
    onTertiary = ObsidianBlack,
    background = DeepNavy,
    onBackground = CreamWhite,
    surface = GlassSurfaceDark,
    onSurface = CreamWhite,
    surfaceVariant = GlassSurfaceElevated,
    onSurfaceVariant = WarmMuted,
    outline = GlassBorderGold,
    outlineVariant = GlassBorderCyan,
    error = ErrorCrimson,
    onError = Color.White,
)

private val HistoriqLightColorScheme = lightColorScheme(
    primary = BronzeDark,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE7D3A6),
    onPrimaryContainer = ParchmentInk,
    secondary = CyanAccent,
    onSecondary = Color.White,
    secondaryContainer = ParchmentSurface,
    onSecondaryContainer = ParchmentInk,
    tertiary = VerifiedJade,
    onTertiary = Color.White,
    background = ParchmentBackground,
    onBackground = ParchmentInk,
    surface = Color.White,
    onSurface = ParchmentInk,
    surfaceVariant = ParchmentSurface,
    onSurfaceVariant = ParchmentMuted,
    outline = Color(0x66A87935),
    outlineVariant = Color(0xFFD8CCB4),
    error = ErrorCrimson,
    onError = Color.White,
)

val HistoriqShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun HISTORIQTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) HistoriqDarkColorScheme else HistoriqLightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = HistoriqShapes,
        content = content,
    )
}
