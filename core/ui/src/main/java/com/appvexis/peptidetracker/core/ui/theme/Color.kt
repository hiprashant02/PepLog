package com.appvexis.peptidetracker.core.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Curated custom color system for the PepLog Application.
 */
class PepLogColors(
    background: Color,
    surface: Color,
    surfaceHigh: Color,
    primary: Color,
    primaryVariant: Color,
    secondary: Color,
    accent: Color,
    textPrimary: Color,
    textSecondary: Color,
    success: Color,
    isDark: Boolean
) {
    var background by mutableStateOf(background)
        private set
    var surface by mutableStateOf(surface)
        private set
    var surfaceHigh by mutableStateOf(surfaceHigh)
        private set
    var primary by mutableStateOf(primary)
        private set
    var primaryVariant by mutableStateOf(primaryVariant)
        private set
    var secondary by mutableStateOf(secondary)
        private set
    var accent by mutableStateOf(accent)
        private set
    var textPrimary by mutableStateOf(textPrimary)
        private set
    var textSecondary by mutableStateOf(textSecondary)
        private set
    var success by mutableStateOf(success)
        private set
    var isDark by mutableStateOf(isDark)
        private set

    fun copy(
        background: Color = this.background,
        surface: Color = this.surface,
        surfaceHigh: Color = this.surfaceHigh,
        primary: Color = this.primary,
        primaryVariant: Color = this.primaryVariant,
        secondary: Color = this.secondary,
        accent: Color = this.accent,
        textPrimary: Color = this.textPrimary,
        textSecondary: Color = this.textSecondary,
        success: Color = this.success,
        isDark: Boolean = this.isDark
    ): PepLogColors = PepLogColors(
        background = background,
        surface = surface,
        surfaceHigh = surfaceHigh,
        primary = primary,
        primaryVariant = primaryVariant,
        secondary = secondary,
        accent = accent,
        textPrimary = textPrimary,
        textSecondary = textSecondary,
        success = success,
        isDark = isDark
    )

    fun updateColorsFrom(other: PepLogColors) {
        background = other.background
        surface = other.surface
        surfaceHigh = other.surfaceHigh
        primary = other.primary
        primaryVariant = other.primaryVariant
        secondary = other.secondary
        accent = other.accent
        textPrimary = other.textPrimary
        textSecondary = other.textSecondary
        success = other.success
        isDark = other.isDark
    }
}

// Dark Theme Color Tokens (Deep, clinical/science trust-building theme)
val DarkColors = PepLogColors(
    background = Color(0xFF0F0F1A),       // Deep Navy-Black
    surface = Color(0xFF1A1A2E),          // Elevated Card Surface
    surfaceHigh = Color(0xFF252540),      // Dialog / Sheet Surface
    primary = Color(0xFF4ECDC4),          // Muted Medical Teal
    primaryVariant = Color(0xFF2AB7A9),   // Deeper Medical Teal
    secondary = Color(0xFFF7B267),        // Warm Amber / Call To Action
    accent = Color(0xFFFF6B6B),           // Soft Coral / Missed Doses / Alarms
    textPrimary = Color(0xFFF0F0F5),      // Soft Off-White
    textSecondary = Color(0xFF8888A0),    // Muted Gray-Blue
    success = Color(0xFF4CAF50),          // Medical Green
    isDark = true
)

// Light Theme Color Tokens
val LightColors = PepLogColors(
    background = Color(0xFFF8F9FC),       // Clean Warm Off-White
    surface = Color(0xFFFFFFFF),          // White Cards
    surfaceHigh = Color(0xFFF0F1F5),      // Light Gray Elevated Components
    primary = Color(0xFF0D9488),          // Rich Teal
    primaryVariant = Color(0xFF0F766E),   // Deep Teal
    secondary = Color(0xFFD97706),        // Strong Amber
    accent = Color(0xFFDC2626),           // Alarm Red
    textPrimary = Color(0xFF1A1A2E),      // Dark Charcoal
    textSecondary = Color(0xFF6B7280),    // Cool Slate Gray
    success = Color(0xFF388E3C),          // Darker Success Green
    isDark = false
)

val LocalPepLogColors = staticCompositionLocalOf { DarkColors }
