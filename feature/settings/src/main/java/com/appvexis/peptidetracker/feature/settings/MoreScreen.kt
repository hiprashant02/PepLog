package com.appvexis.peptidetracker.feature.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appvexis.peptidetracker.core.ui.components.PepLogCard
import com.appvexis.peptidetracker.core.ui.theme.OutfitFontFamily
import com.appvexis.peptidetracker.core.ui.theme.PepLogTheme

@Composable
fun MoreScreen(
    onNavigateToEncyclopedia: () -> Unit,
    onNavigateToCalculator: () -> Unit,
    modifier: Modifier = Modifier
) {
    val options = listOf(
        MoreOption(
            title = "Peptide Encyclopedia",
            description = "Detailed reference guide for 100+ peptides, dosing ranges, and safety reports.",
            icon = Icons.AutoMirrored.Filled.MenuBook,
            onClick = onNavigateToEncyclopedia
        ),
        MoreOption(
            title = "Reconstitution Calculator",
            description = "Calculate syringe units and concentrations for bacteriostatic water dilution.",
            icon = Icons.Default.Calculate,
            onClick = onNavigateToCalculator
        ),
        MoreOption(
            title = "Inventory Tracker",
            description = "Track vial stocks, purchase history, batch details, and expiration countdowns. (Phase 11)",
            icon = Icons.Default.Inventory2,
            onClick = { /* Will be wired in Phase 11 */ }
        ),
        MoreOption(
            title = "App Settings",
            description = "Configure theme, language, automated backups, and Google account linking. (Phase 22)",
            icon = Icons.Default.Settings,
            onClick = { /* Will be wired in Phase 22 */ }
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(PepLogTheme.colors.background)
            .padding(PepLogTheme.spacing.medium)
    ) {
        Text(
            text = "More Options",
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = PepLogTheme.colors.textPrimary,
            modifier = Modifier.padding(bottom = PepLogTheme.spacing.medium)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            verticalArrangement = Arrangement.spacedBy(PepLogTheme.spacing.medium),
            modifier = Modifier.fillMaxSize()
        ) {
            items(options.size) { index ->
                val option = options[index]
                PepLogCard(
                    onClick = option.onClick,
                    isGlassmorphic = false,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(PepLogTheme.spacing.small),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(PepLogTheme.colors.primary.copy(alpha = 0.12f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = option.icon,
                                contentDescription = null,
                                tint = PepLogTheme.colors.primary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(PepLogTheme.spacing.medium))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = option.title,
                                fontFamily = OutfitFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = PepLogTheme.colors.textPrimary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = option.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = PepLogTheme.colors.textSecondary,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

private data class MoreOption(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)
