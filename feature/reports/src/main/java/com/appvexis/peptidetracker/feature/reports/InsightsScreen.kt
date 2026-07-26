package com.appvexis.peptidetracker.feature.reports

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.appvexis.peptidetracker.core.ui.components.PepLogCard
import com.appvexis.peptidetracker.core.ui.theme.PepLogTheme

@Composable
fun InsightsScreen(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PepLogTheme.colors.background),
        contentAlignment = Alignment.Center
    ) {
        PepLogCard(
            modifier = Modifier.padding(PepLogTheme.spacing.medium),
            isGlassmorphic = true
        ) {
            Column(
                modifier = Modifier.padding(PepLogTheme.spacing.large),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Insights & Analytics",
                    style = androidx.compose.material3.MaterialTheme.typography.headlineMedium,
                    color = PepLogTheme.colors.textPrimary
                )
                Spacer(modifier = Modifier.height(PepLogTheme.spacing.small))
                Text(
                    text = "Health charts, subjective symptom reports, biomarker correlation plots, and PK modeling summaries will be visualized here.",
                    style = androidx.compose.material3.MaterialTheme.typography.bodyLarge,
                    color = PepLogTheme.colors.textSecondary
                )
            }
        }
    }
}
