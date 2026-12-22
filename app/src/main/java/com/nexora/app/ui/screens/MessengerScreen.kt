package com.nexora.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.nexora.app.R
import com.nexora.app.preview.PreviewCatalog
import com.nexora.app.preview.PreviewConversation
import com.nexora.app.ui.components.NexoraAvatar
import com.nexora.app.ui.components.NexoraIconButton
import com.nexora.app.ui.components.NexoraIconKind
import com.nexora.app.ui.components.NexoraNotice
import com.nexora.app.ui.components.NexoraScreenTitle
import com.nexora.app.ui.theme.NexoraColors

@Composable
fun MessengerScreen(
    onOpenConversation: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NexoraColors.Ink),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            NexoraScreenTitle(
                title = stringResource(R.string.messenger_title),
                subtitle = stringResource(R.string.messenger_subtitle),
                modifier = Modifier.padding(horizontal = 0.dp, vertical = 0.dp),
            )
        }
        item { NexoraNotice(text = stringResource(R.string.messenger_preview_note)) }
        items(PreviewCatalog.conversations, key = PreviewConversation::id) { conversation ->
            ConversationRow(conversation) { onOpenConversation(conversation.id) }
        }
    }
}

@Composable
private fun ConversationRow(
    conversation: PreviewConversation,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .clickable(
                role = Role.Button,
                onClickLabel = stringResource(R.string.action_open_conversation),
                onClick = onClick,
            )
            .padding(horizontal = 6.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        NexoraAvatar(conversation.initials, size = 54.dp, emphasized = conversation.unreadCount > 0)
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 13.dp, end = 8.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = conversation.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = NexoraColors.Ivory,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = conversation.time,
                    style = MaterialTheme.typography.labelSmall,
                    color = NexoraColors.Muted,
                )
            }
            Text(
                text = conversation.preview,
                style = MaterialTheme.typography.bodySmall,
                color = NexoraColors.Muted,
                maxLines = 1,
            )
        }
        if (conversation.unreadCount > 0) {
            Surface(
                modifier = Modifier.size(22.dp),
                shape = CircleShape,
                color = NexoraColors.Gold,
            ) {
                BoxCount(conversation.unreadCount)
            }
        }
    }
}

@Composable
private fun BoxCount(count: Int) {
    androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
        Text(
            text = count.toString(),
            style = MaterialTheme.typography.labelSmall,
            color = NexoraColors.Ink,
        )
    }
}

@Composable
fun ConversationScreen(
    conversationId: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val conversation = PreviewCatalog.conversations.firstOrNull { it.id == conversationId }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexoraColors.Ink)
            .padding(horizontal = 18.dp, vertical = 8.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            NexoraIconButton(
                kind = NexoraIconKind.Back,
                description = stringResource(R.string.action_back),
                onClick = onBack,
            )
            NexoraAvatar(conversation?.initials.orEmpty(), size = 42.dp)
            Text(
                text = conversation?.name ?: stringResource(R.string.messenger_title),
                modifier = Modifier.padding(start = 12.dp),
                style = MaterialTheme.typography.titleMedium,
                color = NexoraColors.Ivory,
            )
        }
        Spacer(Modifier.size(20.dp))
        NexoraNotice(text = stringResource(R.string.conversation_preview_note))
        Spacer(Modifier.size(18.dp))
        if (conversation != null) {
            MessageBubble(text = stringResource(R.string.preview_message_greeting), fromSelf = false)
            MessageBubble(text = conversation.preview, fromSelf = true)
            MessageBubble(text = stringResource(R.string.preview_message_reply), fromSelf = false)
        }
    }
}

@Composable
private fun MessageBubble(text: String, fromSelf: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (fromSelf) Arrangement.End else Arrangement.Start,
    ) {
        Surface(
            color = if (fromSelf) NexoraColors.DeepGold else NexoraColors.Surface,
            shape = MaterialTheme.shapes.large,
        ) {
            Text(
                text = text,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = NexoraColors.Ivory,
            )
        }
    }
    Spacer(Modifier.size(10.dp))
}
