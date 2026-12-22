package com.nexora.app.ui.branding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nexora.app.R
import com.nexora.app.ui.theme.NexoraColors

@Composable
fun NexoraEmblem(
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    contentDescription: String = stringResource(R.string.app_name),
) {
    Image(
        painter = painterResource(R.drawable.nexora_emblem),
        contentDescription = contentDescription,
        modifier = modifier.size(size),
    )
}

@Composable
fun NexoraWordmark(
    modifier: Modifier = Modifier,
    showTagline: Boolean = false,
    textAlign: TextAlign = TextAlign.Start,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = if (textAlign == TextAlign.Center) {
            Alignment.CenterHorizontally
        } else {
            Alignment.Start
        },
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.titleLarge,
            color = NexoraColors.Champagne,
            letterSpacing = 2.2.sp,
            textAlign = textAlign,
        )
        if (showTagline) {
            Text(
                text = stringResource(R.string.brand_tagline),
                style = MaterialTheme.typography.labelSmall,
                color = NexoraColors.Muted,
                textAlign = textAlign,
            )
        }
    }
}
