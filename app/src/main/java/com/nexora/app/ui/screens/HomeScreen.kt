package com.nexora.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nexora.app.R
import com.nexora.app.preview.PreviewCatalog
import com.nexora.app.preview.PreviewStory
import com.nexora.app.ui.branding.NexoraWordmark
import com.nexora.app.ui.components.NexoraAvatar
import com.nexora.app.ui.components.NexoraNotice
import com.nexora.app.ui.components.NexoraPostCard
import com.nexora.app.ui.theme.NexoraColors

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val likedPosts = remember { mutableStateListOf<String>() }
    val savedPosts = remember { mutableStateListOf<String>() }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NexoraColors.Ink),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                NexoraWordmark(showTagline = false)
                Spacer(Modifier.weight(1f))
                Text(
                    text = stringResource(R.string.home_title),
                    style = MaterialTheme.typography.labelMedium,
                    color = NexoraColors.Muted,
                )
            }
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = stringResource(R.string.stories_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = NexoraColors.Ivory,
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(PreviewCatalog.stories, key = PreviewStory::name) { story ->
                        StoryAvatar(story)
                    }
                }
            }
        }
        item {
            NexoraNotice(text = stringResource(R.string.presentation_fixture_note))
        }
        items(PreviewCatalog.posts, key = { it.id }) { post ->
            NexoraPostCard(
                post = post,
                liked = post.id in likedPosts,
                saved = post.id in savedPosts,
                onLike = {
                    if (post.id in likedPosts) likedPosts.remove(post.id) else likedPosts.add(post.id)
                },
                onSave = {
                    if (post.id in savedPosts) savedPosts.remove(post.id) else savedPosts.add(post.id)
                },
            )
        }
    }
}

@Composable
private fun StoryAvatar(story: PreviewStory) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(7.dp),
    ) {
        Surface(
            shape = CircleShape,
            color = NexoraColors.Ink,
            border = BorderStroke(
                width = if (story.hasNewStory) 1.5.dp else 1.dp,
                color = if (story.hasNewStory) NexoraColors.Gold else NexoraColors.Hairline,
            ),
        ) {
            NexoraAvatar(
                initials = story.initials,
                size = 52.dp,
                emphasized = story.hasNewStory,
            )
        }
        Text(
            text = if (story.name == "Your story") stringResource(R.string.story_your_story) else story.name,
            style = MaterialTheme.typography.labelSmall,
            color = NexoraColors.Muted,
        )
    }
}
