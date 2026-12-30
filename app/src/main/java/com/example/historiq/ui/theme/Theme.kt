package com.example.historiq.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.core.view.WindowCompat

private val HistoriqDarkColorScheme = darkColorScheme(
    primary = AntiqueGold,
    onPrimary = ObsidianBlack,
    primaryContainer = Color(0xFF332610),
    onPrimaryContainer = AntiqueGoldLight,
    secondary = AntiqueBronze,
    onSecondary = CreamWhite,
    secondaryContainer = CharcoalElevated,
    onSecondaryContainer = CreamWhite,
    tertiary = VerifiedJade,
    onTertiary = ObsidianBlack,
    background = ObsidianBlack,
    onBackground = CreamWhite,
    surface = CharcoalSurface,
    onSurface = CreamWhite,
    surfaceVariant = CharcoalElevated,
    onSurfaceVariant = WarmMuted,
    outline = GoldBorderSubtle,
    outlineVariant = Color(0xFF2D2A24),
    error = ErrorCrimson,
    onError = Color.White,
)

private val HistoriqLightColorScheme = lightColorScheme(
    primary = BronzeDark,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE7D3A6),
    onPrimaryContainer = ParchmentInk,
    secondary = AntiqueBronze,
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
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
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
