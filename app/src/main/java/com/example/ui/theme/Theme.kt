package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

@Immutable
data class AccentPalette(
    val saffron: Color,
    val saffronSoft: Color,
    val saffronInk: Color,
    val teal: Color,
    val tealSoft: Color,
    val tealInk: Color,
    val gold: Color,
    val goldSoft: Color,
    val cardBorder: Color,
    val heroTint: Color
) {
    val emerald: Color get() = teal
    val emeraldSoft: Color get() = tealSoft
    val rose: Color get() = saffron
    val roseSoft: Color get() = saffronSoft
    val success: Color get() = teal
    val warning: Color get() = gold
}

private val LightAccents = AccentPalette(
    saffron = Terracotta,
    saffronSoft = TerracottaSoft,
    saffronInk = TerracottaInk,
    teal = EmeraldTeal,
    tealSoft = EmeraldTealSoft,
    tealInk = EmeraldTealInk,
    gold = OchreGold,
    goldSoft = OchreGoldSoft,
    cardBorder = InkOutline,
    heroTint = MidnightNavy
)

private val DarkAccents = AccentPalette(
    saffron = NightTerracotta,
    saffronSoft = NightTerracottaSoft,
    saffronInk = NightTerracotta,
    teal = NightTeal,
    tealSoft = NightTealSoft,
    tealInk = NightTeal,
    gold = NightGold,
    goldSoft = NightGoldSoft,
    cardBorder = NightOutline,
    heroTint = MidnightNavyDark
)

private val SepiaAccents = AccentPalette(
    saffron = Color(0xFFB4532A),
    saffronSoft = Color(0xFFF3DEC7),
    saffronInk = Color(0xFF7D3418),
    teal = Color(0xFF2B6859),
    tealSoft = Color(0xFFDCEBE3),
    tealInk = Color(0xFF1A453B),
    gold = Color(0xFF9E6E1A),
    goldSoft = Color(0xFFF3E7C9),
    cardBorder = Color(0xFFDFD1B4),
    heroTint = Color(0xFF3E2D1E)
)

val LocalAccents = staticCompositionLocalOf { LightAccents }

private val LightColors = lightColorScheme(
    primary = MidnightNavy,
    onPrimary = Color.White,
    primaryContainer = MidnightNavySoft,
    onPrimaryContainer = MidnightNavyDark,
    secondary = EmeraldTeal,
    onSecondary = Color.White,
    secondaryContainer = EmeraldTealSoft,
    onSecondaryContainer = EmeraldTealInk,
    tertiary = Terracotta,
    onTertiary = Color.White,
    tertiaryContainer = TerracottaSoft,
    onTertiaryContainer = TerracottaInk,
    background = PaperIvory,
    onBackground = InkPrimary,
    surface = PaperIvory,
    onSurface = InkPrimary,
    surfaceContainerLowest = PaperElevated,
    surfaceContainerLow = PaperElevated,
    surfaceContainer = PaperTonal,
    surfaceContainerHigh = InkOutlineSubtle,
    surfaceVariant = PaperTonal,
    onSurfaceVariant = InkSecondary,
    outline = InkOutline,
    outlineVariant = InkOutlineSubtle
)

private val DarkColors = darkColorScheme(
    primary = NightPrimary,
    onPrimary = NightOnPrimary,
    primaryContainer = NightTonal,
    onPrimaryContainer = NightTextPrimary,
    secondary = NightTeal,
    onSecondary = NightOnPrimary,
    secondaryContainer = NightTealSoft,
    onSecondaryContainer = NightTeal,
    tertiary = NightTerracotta,
    onTertiary = NightOnPrimary,
    tertiaryContainer = NightTerracottaSoft,
    onTertiaryContainer = NightTerracotta,
    background = NightCanvas,
    onBackground = NightTextPrimary,
    surface = NightCanvas,
    onSurface = NightTextPrimary,
    surfaceContainerLowest = NightCard,
    surfaceContainerLow = NightCard,
    surfaceContainer = NightTonal,
    surfaceContainerHigh = NightOutline,
    surfaceVariant = NightTonal,
    onSurfaceVariant = NightTextSecondary,
    outline = NightOutline,
    outlineVariant = NightTonal
)

private val SepiaColors = lightColorScheme(
    primary = Color(0xFF3E2D1E),
    onPrimary = Color(0xFFFFF9EC),
    primaryContainer = Color(0xFFEADCC2),
    onPrimaryContainer = Color(0xFF2C2117),
    secondary = Color(0xFF2B6859),
    onSecondary = Color(0xFFFFF9EC),
    secondaryContainer = Color(0xFFDCEBE3),
    onSecondaryContainer = Color(0xFF1A453B),
    tertiary = Color(0xFFB4532A),
    onTertiary = Color(0xFFFFF9EC),
    tertiaryContainer = Color(0xFFF3DEC7),
    onTertiaryContainer = Color(0xFF7D3418),
    background = Color(0xFFFBF3E1),
    onBackground = Color(0xFF2C2117),
    surface = Color(0xFFFBF3E1),
    onSurface = Color(0xFF2C2117),
    surfaceContainerLowest = Color(0xFFFFF9EC),
    surfaceContainerLow = Color(0xFFFFF9EC),
    surfaceContainer = Color(0xFFF1E6CC),
    surfaceContainerHigh = Color(0xFFE8D9B9),
    surfaceVariant = Color(0xFFF1E6CC),
    onSurfaceVariant = Color(0xFF5D4C3A),
    outline = Color(0xFFD2C2A1),
    outlineVariant = Color(0xFFE6D8B8)
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DailyPulseTheme(
    themeMode: String = "light",
    fontScale: String = "normal",
    readingComfort: String = "default",
    content: @Composable () -> Unit
) {
    val isSepia = readingComfort == "sepia"
    val darkTheme = when {
        isSepia -> false
        themeMode == "dark" -> true
        themeMode == "system" -> isSystemInDarkTheme()
        else -> false
    }
    val colors = when {
        isSepia -> SepiaColors
        darkTheme -> DarkColors
        else -> LightColors
    }
    val accents = when {
        isSepia -> SepiaAccents
        darkTheme -> DarkAccents
        else -> LightAccents
    }
    val scaleMultiplier = when (fontScale) {
        "small" -> 0.9f
        "large" -> 1.15f
        else -> 1.0f
    }
    val baseDensity = LocalDensity.current
    val scaledDensity = Density(
        density = baseDensity.density,
        fontScale = baseDensity.fontScale * scaleMultiplier
    )

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    CompositionLocalProvider(
        LocalAccents provides accents,
        LocalDensity provides scaledDensity
    ) {
        MaterialTheme(
            colorScheme = colors,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
