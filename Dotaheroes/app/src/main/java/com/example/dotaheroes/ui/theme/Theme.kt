package com.example.dotaheroes.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = SoftBluePrimary,
    onPrimary = SoftDark,
    primaryContainer = SoftBlueDark,
    onPrimaryContainer = SoftText,

    secondary = SoftBlueLight,
    onSecondary = SoftDark,
    secondaryContainer = SoftBlueDarker,
    onSecondaryContainer = SoftText,

    tertiary = SoftBlueAccent,
    onTertiary = SoftDark,
    tertiaryContainer = SoftBlueLighter,
    onTertiaryContainer = SoftText,

    background = SoftDark,
    onBackground = SoftText,

    surface = SoftGray,
    onSurface = SoftText,
    surfaceVariant = SoftLightGray,
    onSurfaceVariant = Color(0xFFC5C9D1),

    outline = SoftLightGray,
    outlineVariant = Color(0xFF3A4459),

    error = SoftBlueAccent,
    onError = SoftDark,
    errorContainer = SoftBlueLighter,
    onErrorContainer = SoftDark,

    scrim = Color(0x990A0F1A)
)

private val LightColorScheme = lightColorScheme(
    primary = SoftBluePrimary,
    onPrimary = Color.White,
    primaryContainer = SoftBlueLight,
    onPrimaryContainer = SoftDark,

    secondary = SoftBlueLight,
    onSecondary = SoftDark,
    secondaryContainer = Color(0xFFC8E6F5),
    onSecondaryContainer = SoftDark,

    tertiary = SoftBlueAccent,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD4F0F7),
    onTertiaryContainer = SoftDark,

    background = Color(0xFFF8FAFD),
    onBackground = SoftDark,

    surface = Color.White,
    onSurface = SoftDark,
    surfaceVariant = Color(0xFFE8ECF1),
    onSurfaceVariant = Color(0xFF4A5468),

    outline = Color(0xFFC5C9D1),
    outlineVariant = Color(0xFFE8ECF1),

    error = SoftBlueAccent,
    onError = Color.White,
    errorContainer = Color(0xFFE8F4F8),
    onErrorContainer = Color(0xFF1A7385),

    scrim = Color(0x99000000)
)

@Composable
fun DotaheroesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}