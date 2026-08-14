package com.example.route.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Core Brand Colors
val BrandPrimary = Color(0xFF6C5CE7)       // Royal Purple
val BrandPrimaryLight = Color(0xFFA29BFE)
val BrandSecondary = Color(0xFF00CEC9)     // Safe Emerald Teal
val BrandSecondaryDark = Color(0xFF00A8A4)
val BrandAccent = Color(0xFFFD79A8)        // Reassuring Rose Pink
val BrandAccentDark = Color(0xFFE84393)

// Safety Status Colors
val SafetySafe = Color(0xFF2ED573)         // Emerald Safe
val SafetySafeBg = Color(0x202ED573)
val SafetyModerate = Color(0xFFFFA502)     // Caution Amber
val SafetyModerateBg = Color(0x20FFA502)
val SafetyDanger = Color(0xFFFF4757)       // SOS Alert Crimson
val SafetyDangerBg = Color(0x20FF4757)
val SafetyNight = Color(0xFF3742FA)        // Night Lighting Blue

// Surface and Backgrounds (Light & Dark)
val LightBg = Color(0xFFF8F9FE)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFF1F3FB)
val LightTextPrimary = Color(0xFF2D3436)
val LightTextSecondary = Color(0xFF636E72)
val LightBorder = Color(0xFFE2E8F0)

val DarkBg = Color(0xFF0F111A)
val DarkSurface = Color(0xFF181B28)
val DarkSurfaceVariant = Color(0xFF23273A)
val DarkTextPrimary = Color(0xFFF5F6FA)
val DarkTextSecondary = Color(0xFFA4B0BE)
val DarkBorder = Color(0xFF2F3542)

// Gradients
val PrimaryGradient = Brush.horizontalGradient(
    colors = listOf(Color(0xFF6C5CE7), Color(0xFF8E44AD))
)

val SafeGradient = Brush.horizontalGradient(
    colors = listOf(Color(0xFF00CEC9), Color(0xFF2ED573))
)

val SOSGradient = Brush.radialGradient(
    colors = listOf(Color(0xFFFF4757), Color(0xFFD63031))
)

val GlassCardGradientLight = Brush.verticalGradient(
    colors = listOf(Color(0xE6FFFFFF), Color(0xCCF1F3FB))
)

val GlassCardGradientDark = Brush.verticalGradient(
    colors = listOf(Color(0xE6181B28), Color(0xCC23273A))
)
