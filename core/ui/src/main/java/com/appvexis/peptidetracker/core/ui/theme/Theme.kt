package com.appvexis.peptidetracker.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF4ECDC4),          // Dark Mode Primary (Teal)
    onPrimary = Color(0xFF0F0F1A),        // Dark Mode Text on Primary
    primaryContainer = Color(0xFF2AB7A9), // Variant Teal
    onPrimaryContainer = Color(0xFFF0F0F5),
    secondary = Color(0xFFF7B267),        // Amber Secondary
    onSecondary = Color(0xFF0F0F1A),
    background = Color(0xFF0F0F1A),       // Navy-Black Background
    onBackground = Color(0xFFF0F0F5),
    surface = Color(0xFF1A1A2E),          // Elevated Surface
    onSurface = Color(0xFFF0F0F5),
    surfaceVariant = Color(0xFF252540),   // High Elevation Surface
    onSurfaceVariant = Color(0xFF8888A0),
    error = Color(0xFFFF6B6B),            // Coral Red for errors
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0D9488),          // Light Mode Primary (Darker Teal)
    onPrimary = Color.White,
    primaryContainer = Color(0xFF0F766E), // Variant Dark Teal
    onPrimaryContainer = Color.White,
    secondary = Color(0xFFD97706),        // Strong Amber Secondary
    onSecondary = Color.White,
    background = Color(0xFFF8F9FC),       // Clean Off-White Background
    onBackground = Color(0xFF1A1A2E),
    surface = Color(0xFFFFFFFF),          // Pure White Surface
    onSurface = Color(0xFF1A1A2E),
    surfaceVariant = Color(0xFFF0F1F5),   // High Elevation Surface
    onSurfaceVariant = Color(0xFF6B7280),
    error = Color(0xFFDC2626),            // Rich Red for errors
    onError = Color.White
)

@Composable
fun PepLogTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    val rememberedColors = remember { colors.copy() }.apply {
        updateColorsFrom(colors)
    }

    CompositionLocalProvider(
        LocalPepLogColors provides rememberedColors,
        LocalSpacing provides Spacing()
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

/**
 * Accessor object for custom styling tokens in Compose components.
 * e.g. PepLogTheme.colors.surfaceHigh or PepLogTheme.spacing.medium
 */
object PepLogTheme {
    val colors: PepLogColors
        @Composable
        @ReadOnlyComposable
        get() = LocalPepLogColors.current

    val spacing: Spacing
        @Composable
        @ReadOnlyComposable
        get() = LocalSpacing.current
}
