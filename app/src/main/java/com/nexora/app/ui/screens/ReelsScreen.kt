package com.nexora.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nexora.app.R
import com.nexora.app.preview.PreviewArtwork
import com.nexora.app.preview.PreviewCatalog
import com.nexora.app.ui.components.NexoraGlassCard
import com.nexora.app.ui.components.NexoraIconButton
import com.nexora.app.ui.components.NexoraIconKind
import com.nexora.app.ui.components.NexoraNotice
import com.nexora.app.ui.components.NexoraScreenTitle
import com.nexora.app.ui.components.PreviewArtworkCard
import com.nexora.app.ui.theme.NexoraColors

@Composable
fun ReelsScreen(modifier: Modifier = Modifier) {
    val likedReels = remember { mutableStateMapOf<String, Boolean>() }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NexoraColors.Ink),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            NexoraScreenTitle(
                title = stringResource(R.string.reels_title),
                subtitle = stringResource(R.string.reels_subtitle),
                modifier = Modifier.padding(horizontal = 0.dp, vertical = 0.dp),
            )
        }
        item { NexoraNotice(text = stringResource(R.string.reels_preview_note)) }
        items(PreviewCatalog.reels, key = PreviewArtwork::title) { artwork ->
            ReelPreviewCard(
                artwork = artwork,
                liked = likedReels[artwork.title] == true,
                onLike = { likedReels[artwork.title] = likedReels[artwork.title] != true },
            )
        }
    }
}

@Composable
private fun ReelPreviewCard(
    artwork: PreviewArtwork,
    liked: Boolean,
    onLike: () -> Unit,
) {
    NexoraGlassCard(modifier = Modifier.fillMaxWidth()) {
        Column {
            PreviewArtworkCard(
                title = artwork.title,
                subtitle = artwork.subtitle,
                colors = artwork.colors,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.82f),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp, end = 12.dp, top = 4.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                NexoraIconButton(
                    kind = NexoraIconKind.Heart,
                    description = stringResource(if (liked) R.string.action_reels_unlike else R.string.action_reels_like),
                    onClick = onLike,
                    tint = if (liked) NexoraColors.Gold else NexoraColors.Ivory,
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = if (liked) {
                        stringResource(R.string.reels_liked_locally)
                    } else {
                        stringResource(R.string.reels_preview_interaction)
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = NexoraColors.Muted,
                )
                Spacer(Modifier.size(4.dp))
            }
        }
    }
}
