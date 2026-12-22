package com.nexora.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nexora.app.R
import com.nexora.app.preview.PreviewArtwork
import com.nexora.app.preview.PreviewCatalog
import com.nexora.app.ui.components.NexoraIcon
import com.nexora.app.ui.components.NexoraIconKind
import com.nexora.app.ui.components.PreviewArtworkCard
import com.nexora.app.ui.components.NexoraScreenTitle
import com.nexora.app.ui.theme.NexoraColors

@Composable
fun ExploreScreen(modifier: Modifier = Modifier) {
    var query by rememberSaveable { mutableStateOf("") }
    val matches = PreviewCatalog.explore.filter { artwork ->
        query.isBlank() ||
            artwork.title.contains(query, ignoreCase = true) ||
            artwork.subtitle.contains(query, ignoreCase = true)
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 148.dp),
        modifier = modifier
            .fillMaxSize()
            .background(NexoraColors.Ink),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 12.dp, bottom = 26.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
            NexoraScreenTitle(
                title = stringResource(R.string.explore_title),
                subtitle = stringResource(R.string.explore_subtitle),
                modifier = Modifier.padding(horizontal = 0.dp, vertical = 0.dp),
            )
        }
        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp),
                placeholder = { Text(stringResource(R.string.explore_search_hint)) },
                leadingIcon = {
                    NexoraIcon(
                        NexoraIconKind.Search,
                        tint = NexoraColors.Muted,
                        description = stringResource(R.string.action_search),
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NexoraColors.Gold,
                    unfocusedBorderColor = NexoraColors.Hairline,
                    focusedTextColor = NexoraColors.Ivory,
                    unfocusedTextColor = NexoraColors.Ivory,
                    cursorColor = NexoraColors.Gold,
                ),
            )
        }
        if (matches.isEmpty()) {
            item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 36.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = stringResource(R.string.explore_no_results),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NexoraColors.Muted,
                    )
                }
            }
        } else {
            items(matches, key = PreviewArtwork::title) { artwork ->
                ExploreTile(artwork)
            }
        }
    }
}

@Composable
private fun ExploreTile(artwork: PreviewArtwork) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.82f)
            .clip(RoundedCornerShape(18.dp)),
    ) {
        PreviewArtworkCard(
            title = artwork.title,
            subtitle = artwork.subtitle,
            colors = artwork.colors,
            modifier = Modifier.fillMaxSize(),
        )
    }
}
