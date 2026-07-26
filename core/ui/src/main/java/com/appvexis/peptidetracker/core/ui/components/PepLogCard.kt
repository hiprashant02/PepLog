package com.appvexis.peptidetracker.core.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.appvexis.peptidetracker.core.ui.theme.PepLogTheme

/**
 * Custom Card component supporting standard Material 3 elevation and high-end glassmorphism.
 */
@Composable
fun PepLogCard(
    modifier: Modifier = Modifier,
    isGlassmorphic: Boolean = false,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(24.dp)
    val colors = PepLogTheme.colors
    
    val cardModifier = modifier
        .clip(shape)
        .let {
            if (onClick != null) it.clickable(onClick = onClick) else it
        }

    if (isGlassmorphic) {
        // Premium glassmorphic style with subtle gradient border and semi-transparent overlay
        val glassBackground = if (colors.isDark) {
            Color(0x0DFFFFFF) // 5% White overlay in dark mode
        } else {
            Color(0xC0FFFFFF) // 75% White overlay in light mode
        }
        
        val borderBrush = Brush.linearGradient(
            colors = if (colors.isDark) {
                listOf(
                    Color(0x26FFFFFF), // Muted top highlight
                    Color(0x05FFFFFF), // Transparent sides
                    Color(0x1A4ECDC4)  // Teal accent glow at the bottom
                )
            } else {
                listOf(
                    Color(0x80FFFFFF),
                    Color(0x1AFFFFFF),
                    Color(0x260D9488)
                )
            }
        )

        Box(
            modifier = cardModifier
                .background(glassBackground)
                .border(BorderStroke(1.dp, borderBrush), shape)
                .padding(PepLogTheme.spacing.medium)
        ) {
            content()
        }
    } else {
        // Standard premium card using elevation theme colors
        Surface(
            modifier = cardModifier,
            shape = shape,
            color = colors.surface,
            border = BorderStroke(
                width = 1.dp,
                color = if (colors.isDark) Color(0xFF252540) else Color(0xFFE5E7EB)
            )
        ) {
            Box(modifier = Modifier.padding(PepLogTheme.spacing.medium)) {
                content()
            }
        }
    }
}
