package com.example.route.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = BrandPrimary,
    onPrimary = Color.White,
    primaryContainer = BrandPrimaryLight.copy(alpha = 0.2f),
    onPrimaryContainer = BrandPrimaryLight,
    secondary = BrandSecondary,
    onSecondary = Color.Black,
    secondaryContainer = BrandSecondaryDark.copy(alpha = 0.2f),
    onSecondaryContainer = BrandSecondary,
    tertiary = BrandAccent,
    onTertiary = Color.White,
    background = DarkBg,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    error = SafetyDanger,
    onError = Color.White,
    errorContainer = SafetyDangerBg,
    outline = DarkBorder
)

private val LightColorScheme = lightColorScheme(
    primary = BrandPrimary,
    onPrimary = Color.White,
    primaryContainer = BrandPrimary.copy(alpha = 0.12f),
    onPrimaryContainer = BrandPrimary,
    secondary = BrandSecondaryDark,
    onSecondary = Color.White,
    secondaryContainer = BrandSecondary.copy(alpha = 0.15f),
    onSecondaryContainer = BrandSecondaryDark,
    tertiary = BrandAccentDark,
    onTertiary = Color.White,
    background = LightBg,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    error = SafetyDanger,
    onError = Color.White,
    errorContainer = SafetyDangerBg,
    outline = LightBorder
)

@Composable
fun RouteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
