package com.appvexis.peptidetracker.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.appvexis.peptidetracker.core.ui.theme.PepLogTheme

/**
 * Premium Loading State with centered progress indicator and supporting description.
 */
@Composable
fun PepLogLoadingState(
    modifier: Modifier = Modifier,
    message: String = "Loading your peptide data..."
) {
    val colors = PepLogTheme.colors
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(48.dp),
            color = colors.primary,
            strokeWidth = 3.dp
        )
        Spacer(modifier = Modifier.height(PepLogTheme.spacing.medium))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Premium Empty State showing descriptive message, custom icon and CTA button.
 */
@Composable
fun PepLogEmptyState(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    icon: ImageVector = Icons.Default.Inbox,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    val colors = PepLogTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(PepLogTheme.spacing.large),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = colors.textSecondary.copy(alpha = 0.4f)
        )
        Spacer(modifier = Modifier.height(PepLogTheme.spacing.medium))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = colors.textPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(PepLogTheme.spacing.small))
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(0.8f)
        )
        if (actionText != null && onActionClick != null) {
            Spacer(modifier = Modifier.height(PepLogTheme.spacing.large))
            PepLogButton(
                text = actionText,
                onClick = onActionClick,
                variant = PepLogButtonVariant.Outlined
            )
        }
    }
}

/**
 * Premium Error State displaying diagnostic details, warn icons, and retry CTAs.
 */
@Composable
fun PepLogErrorState(
    title: String = "Something went wrong",
    errorMessage: String,
    modifier: Modifier = Modifier,
    icon: ImageVector = Icons.Default.ErrorOutline,
    retryText: String? = "Try Again",
    onRetryClick: (() -> Unit)? = null
) {
    val colors = PepLogTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(PepLogTheme.spacing.large),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = colors.accent.copy(alpha = 0.8f)
        )
        Spacer(modifier = Modifier.height(PepLogTheme.spacing.medium))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = colors.textPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(PepLogTheme.spacing.small))
        Text(
            text = errorMessage,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(0.85f)
        )
        if (retryText != null && onRetryClick != null) {
            Spacer(modifier = Modifier.height(PepLogTheme.spacing.large))
            PepLogButton(
                text = retryText,
                onClick = onRetryClick,
                variant = PepLogButtonVariant.Primary
            )
        }
    }
}
