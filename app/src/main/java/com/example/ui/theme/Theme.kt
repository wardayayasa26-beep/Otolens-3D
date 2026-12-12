package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val OtoLensDarkColorScheme = darkColorScheme(
    primary = MotorsportOrange,
    onPrimary = Color(0xFF1A0900),
    primaryContainer = MotorsportOrangeDark,
    onPrimaryContainer = MotorsportOrangeLight,
    secondary = CadCyan,
    onSecondary = Color(0xFF001F27),
    secondaryContainer = CadCyanDark,
    onSecondaryContainer = CadCyanSoft,
    tertiary = StatusEmerald,
    onTertiary = Color(0xFF00210D),
    tertiaryContainer = StatusEmeraldBg,
    onTertiaryContainer = Color(0xFF86EFAC),
    background = ObsidianDeep,
    onBackground = TextPrimaryDark,
    surface = CarbonSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = CarbonElevated,
    onSurfaceVariant = TextSecondaryDark,
    surfaceContainerLowest = ObsidianDeep,
    surfaceContainerLow = CarbonSurface,
    surfaceContainer = CarbonElevated,
    surfaceContainerHigh = CarbonHigh,
    outline = SteelBorder,
    outlineVariant = Color(0xFF1F2B3D),
    error = SignalRed,
    onError = Color.White,
    errorContainer = SignalRedBg,
    onErrorContainer = Color(0xFFFCA5A5)
)

private val OtoLensLightColorScheme = lightColorScheme(
    primary = OrangePrimaryLight,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE0C7),
    onPrimaryContainer = Color(0xFF471B00),
    secondary = CyanSecondaryLight,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD2F3FC),
    onSecondaryContainer = Color(0xFF003242),
    tertiary = Color(0xFF15803D),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDCFCE7),
    onTertiaryContainer = Color(0xFF052E16),
    background = WorkshopWhite,
    onBackground = TextPrimaryLight,
    surface = WorkshopCard,
    onSurface = TextPrimaryLight,
    surfaceVariant = WorkshopElevated,
    onSurfaceVariant = TextSecondaryLight,
    outline = WorkshopOutline,
    outlineVariant = Color(0xFFE2E8F0),
    error = Color(0xFFDC2626),
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF7F1D1D)
)

@Composable
fun OtoLensTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) OtoLensDarkColorScheme else OtoLensLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = OtoLensTypography,
        content = content
    )
}
