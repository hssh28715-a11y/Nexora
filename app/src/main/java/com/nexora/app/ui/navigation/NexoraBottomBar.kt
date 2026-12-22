package com.nexora.app.ui.navigation

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nexora.app.R
import com.nexora.app.ui.components.NexoraIcon
import com.nexora.app.ui.components.NexoraIconKind
import com.nexora.app.ui.theme.NexoraColors

@Composable
fun NexoraBottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .height(78.dp),
        contentAlignment = Alignment.TopCenter,
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .padding(horizontal = 12.dp),
            shape = NexoraNavShape,
            color = NexoraColors.Surface.copy(alpha = 0.86f),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Brush.linearGradient(
                    listOf(
                        NexoraColors.Champagne.copy(alpha = 0.26f),
                        NexoraColors.Hairline.copy(alpha = 0.72f),
                    ),
                ),
            ),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp)
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                NavDestination(
                    kind = NexoraIconKind.Home,
                    label = stringResource(R.string.nav_home),
                    selected = currentRoute == NexoraRoutes.Home,
                    onClick = { onNavigate(NexoraRoutes.Home) },
                    modifier = Modifier.weight(1f),
                )
                NavDestination(
                    kind = NexoraIconKind.Explore,
                    label = stringResource(R.string.nav_explore),
                    selected = currentRoute == NexoraRoutes.Explore,
                    onClick = { onNavigate(NexoraRoutes.Explore) },
                    modifier = Modifier.weight(1f),
                )
                Spacer(Modifier.width(62.dp))
                NavDestination(
                    kind = NexoraIconKind.Reels,
                    label = stringResource(R.string.nav_reels),
                    selected = currentRoute == NexoraRoutes.Reels,
                    onClick = { onNavigate(NexoraRoutes.Reels) },
                    modifier = Modifier.weight(1f),
                )
                NavDestination(
                    kind = NexoraIconKind.Messages,
                    label = stringResource(R.string.nav_messages),
                    selected = currentRoute == NexoraRoutes.Messages,
                    onClick = { onNavigate(NexoraRoutes.Messages) },
                    modifier = Modifier.weight(1f),
                )
                NavDestination(
                    kind = NexoraIconKind.Profile,
                    label = stringResource(R.string.nav_profile),
                    selected = currentRoute == NexoraRoutes.Profile,
                    onClick = { onNavigate(NexoraRoutes.Profile) },
                    modifier = Modifier.weight(1f),
                )
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-8).dp)
                .clip(CircleShape)
                .clickable(
                    role = Role.Button,
                    onClickLabel = stringResource(R.string.nav_create),
                    onClick = { onNavigate(NexoraRoutes.Create) },
                )
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                color = NexoraColors.Gold,
                shadowElevation = 12.dp,
            ) {
                Box(contentAlignment = Alignment.Center) {
                    NexoraIcon(
                        kind = NexoraIconKind.Create,
                        tint = NexoraColors.Ink,
                        size = 25.dp,
                        description = stringResource(R.string.nav_create),
                    )
                }
            }
            Text(
                text = stringResource(R.string.nav_create),
                style = MaterialTheme.typography.labelSmall,
                color = NexoraColors.Champagne,
            )
        }
    }
}

@Composable
private fun NavDestination(
    kind: NexoraIconKind,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val selectedProgress by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        label = "navigation-selection",
    )
    val iconTint = if (selected) {
        NexoraColors.Gold.copy(alpha = selectedProgress)
    } else {
        NexoraColors.Muted.copy(alpha = 1f - selectedProgress)
    }
    val labelTint = if (selected) {
        NexoraColors.Champagne.copy(alpha = selectedProgress)
    } else {
        NexoraColors.Muted.copy(alpha = 1f - selectedProgress)
    }
    Column(
        modifier = modifier
            .height(60.dp)
            .clip(CircleShape)
            .clickable(role = Role.Tab, onClickLabel = label, onClick = onClick)
            .padding(vertical = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        NexoraIcon(
            kind = kind,
            tint = iconTint,
            size = 22.dp,
            description = label,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = labelTint,
            maxLines = 1,
        )
    }
}

private val NexoraNavShape = GenericShape { size, _ ->
    moveTo(0f, 0f)
    lineTo(size.width * 0.37f, 0f)
    quadraticTo(size.width * 0.5f, 32.dp.toPx(), size.width * 0.63f, 0f)
    lineTo(size.width, 0f)
    lineTo(size.width, size.height)
    lineTo(0f, size.height)
    close()
}
