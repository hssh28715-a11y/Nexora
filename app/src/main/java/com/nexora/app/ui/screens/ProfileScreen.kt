package com.nexora.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.nexora.app.R
import com.nexora.app.preview.PreviewCatalog
import com.nexora.app.preview.PreviewPost
import com.nexora.app.ui.branding.NexoraEmblem
import com.nexora.app.ui.components.NexoraAvatar
import com.nexora.app.ui.components.NexoraNotice
import com.nexora.app.ui.theme.NexoraColors

private enum class ProfileTab {
    Posts,
    Saved,
}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    var selectedTabName by rememberSaveable { mutableStateOf(ProfileTab.Posts.name) }
    val selectedTab = ProfileTab.valueOf(selectedTabName)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NexoraColors.Ink),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = stringResource(R.string.profile_title),
                    style = MaterialTheme.typography.headlineLarge,
                    color = NexoraColors.Ivory,
                )
                NexoraEmblem(size = 32.dp, contentDescription = null)
            }
        }
        item {
            NexoraNotice(text = stringResource(R.string.profile_preview_note))
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                NexoraAvatar("NX", size = 78.dp, emphasized = true)
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = stringResource(R.string.profile_display_name),
                        style = MaterialTheme.typography.titleLarge,
                        color = NexoraColors.Ivory,
                    )
                    Text(
                        text = stringResource(R.string.profile_handle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NexoraColors.Muted,
                    )
                    Text(
                        text = stringResource(R.string.profile_bio),
                        style = MaterialTheme.typography.bodySmall,
                        color = NexoraColors.Champagne,
                    )
                }
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                ProfileStatistic(stringResource(R.string.profile_posts), "12")
                ProfileStatistic(stringResource(R.string.profile_followers), "4.8K")
                ProfileStatistic(stringResource(R.string.profile_following), "386")
            }
        }
        item {
            ProfileTabs(
                selectedTab = selectedTab,
                onSelect = { selectedTabName = it.name },
            )
        }
        if (selectedTab == ProfileTab.Posts) {
            items(PreviewCatalog.posts.chunked(3), key = { row -> row.first().id }) { row ->
                ProfilePostRow(row)
            }
        } else {
            item {
                NexoraNotice(text = stringResource(R.string.profile_saved_not_connected))
            }
        }
    }
}

@Composable
private fun ProfileStatistic(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium, color = NexoraColors.Champagne)
        Text(label, style = MaterialTheme.typography.labelSmall, color = NexoraColors.Muted)
    }
}

@Composable
private fun ProfileTabs(
    selectedTab: ProfileTab,
    onSelect: (ProfileTab) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(NexoraColors.Surface),
    ) {
        ProfileTab.entries.forEach { tab ->
            val selected = selectedTab == tab
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(
                        role = Role.Tab,
                        onClickLabel = stringResource(
                            if (tab == ProfileTab.Posts) R.string.action_profile_grid else R.string.action_profile_saved,
                        ),
                        onClick = { onSelect(tab) },
                    )
                    .padding(vertical = 13.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = stringResource(
                        if (tab == ProfileTab.Posts) R.string.profile_grid else R.string.profile_saved,
                    ),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected) NexoraColors.Gold else NexoraColors.Muted,
                )
            }
        }
    }
}

@Composable
private fun ProfilePostRow(posts: List<PreviewPost>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        posts.forEach { post ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(0.9f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Brush.linearGradient(post.artwork.colors))
                    .padding(10.dp),
                contentAlignment = Alignment.BottomStart,
            ) {
                Text(
                    text = post.artwork.title.replace('\n', ' '),
                    style = MaterialTheme.typography.labelSmall,
                    color = NexoraColors.Ivory,
                    maxLines = 2,
                )
            }
        }
        repeat(3 - posts.size) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(0.9f),
                color = NexoraColors.Ink,
            ) {}
        }
    }
}
