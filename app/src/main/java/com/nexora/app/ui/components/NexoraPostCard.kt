package com.nexora.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nexora.app.R
import com.nexora.app.preview.PreviewPost
import com.nexora.app.ui.theme.NexoraColors

@Composable
fun NexoraPostCard(
    post: PreviewPost,
    liked: Boolean,
    saved: Boolean,
    onLike: () -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier,
) {
    NexoraGlassCard(modifier = modifier.fillMaxWidth()) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                NexoraAvatar(post.initials, size = 42.dp, emphasized = true)
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 11.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(post.author, style = MaterialTheme.typography.titleMedium, color = NexoraColors.Ivory)
                    Text(post.location, style = MaterialTheme.typography.bodySmall, color = NexoraColors.Muted)
                }
            }

            PreviewArtworkCard(
                title = post.artwork.title,
                subtitle = post.artwork.subtitle,
                colors = post.artwork.colors,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.94f),
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, end = 10.dp, top = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                NexoraIconButton(
                    kind = NexoraIconKind.Heart,
                    description = stringResource(if (liked) R.string.action_unlike_post else R.string.action_like_post),
                    onClick = onLike,
                    tint = if (liked) NexoraColors.Gold else NexoraColors.Ivory,
                )
                Spacer(Modifier.weight(1f))
                NexoraIconButton(
                    kind = NexoraIconKind.Bookmark,
                    description = stringResource(if (saved) R.string.action_unsave_post else R.string.action_save_post),
                    onClick = onSave,
                    tint = if (saved) NexoraColors.Gold else NexoraColors.Ivory,
                )
            }
            Text(
                text = stringResource(R.string.like_count, (post.appreciationCount + if (liked) 1 else 0).toString()),
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.labelLarge,
                color = NexoraColors.Champagne,
            )
            Text(
                text = post.caption,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = NexoraColors.Ivory,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = post.handle,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                style = MaterialTheme.typography.labelSmall,
                color = NexoraColors.Muted,
            )
        }
    }
}

@Composable
fun PreviewArtworkCard(
    title: String,
    subtitle: String,
    colors: List<androidx.compose.ui.graphics.Color>,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Brush.linearGradient(colors))
            .padding(22.dp),
        contentAlignment = Alignment.BottomStart,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                color = NexoraColors.Ivory,
                lineHeight = MaterialTheme.typography.headlineLarge.lineHeight,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = NexoraColors.Champagne,
            )
        }
        NexoraEmblemMark(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp),
        )
    }
}

@Composable
private fun NexoraEmblemMark(modifier: Modifier = Modifier) {
    androidx.compose.foundation.Image(
        painter = androidx.compose.ui.res.painterResource(R.drawable.nexora_emblem),
        contentDescription = null,
        modifier = modifier.size(34.dp),
        alpha = 0.45f,
    )
}
