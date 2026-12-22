package com.nexora.app.ui.screens

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nexora.app.R
import com.nexora.app.ui.components.NexoraAvatar
import com.nexora.app.ui.components.NexoraGlassCard
import com.nexora.app.ui.components.NexoraIconButton
import com.nexora.app.ui.components.NexoraIconKind
import com.nexora.app.ui.components.NexoraNotice
import com.nexora.app.ui.components.NexoraPrimaryButton
import com.nexora.app.ui.components.NexoraScreenTitle
import com.nexora.app.ui.theme.NexoraColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

@Composable
fun CreateScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedUriString by rememberSaveable { mutableStateOf<String?>(null) }
    var caption by rememberSaveable { mutableStateOf("") }
    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        selectedUriString = selectedPhotoUriAfterPickerResult(
            currentUri = selectedUriString,
            pickedUri = uri?.toString(),
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexoraColors.Ink)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        androidx.compose.foundation.layout.Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            NexoraIconButton(
                kind = NexoraIconKind.Back,
                description = stringResource(R.string.action_back),
                onClick = onBack,
            )
            NexoraScreenTitle(
                title = stringResource(R.string.create_title),
                modifier = Modifier.weight(1f),
            )
        }

        NexoraNotice(text = stringResource(R.string.create_preview_note))

        if (selectedUriString == null) {
            NexoraGlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(290.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(22.dp))
                        .background(NexoraColors.Surface),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.padding(24.dp),
                    ) {
                        NexoraAvatar(initials = "N", size = 68.dp, emphasized = true)
                        Text(
                            text = stringResource(R.string.photo_picker_empty),
                            style = MaterialTheme.typography.bodyMedium,
                            color = NexoraColors.Muted,
                        )
                        NexoraPrimaryButton(
                            text = stringResource(R.string.create_choose_photo),
                            onClick = {
                                photoPicker.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                                )
                            },
                        )
                    }
                }
            }
        } else {
            SelectedImagePreview(
                uri = Uri.parse(selectedUriString!!),
                onChooseAnother = {
                    photoPicker.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                    )
                },
                onRemove = { selectedUriString = null },
            )
        }

        OutlinedTextField(
            value = caption,
            onValueChange = { caption = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.create_caption_hint)) },
            minLines = 3,
            maxLines = 5,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NexoraColors.Gold,
                unfocusedBorderColor = NexoraColors.Hairline,
                focusedTextColor = NexoraColors.Ivory,
                unfocusedTextColor = NexoraColors.Ivory,
                cursorColor = NexoraColors.Gold,
            ),
        )
        Text(
            text = stringResource(R.string.create_caption_local_only),
            style = MaterialTheme.typography.bodySmall,
            color = NexoraColors.Muted,
        )
    }
}

@Composable
private fun SelectedImagePreview(
    uri: Uri,
    onChooseAnother: () -> Unit,
    onRemove: () -> Unit,
) {
    val context = LocalContext.current
    val loadState by produceState<PhotoPreviewState>(
        initialValue = PhotoPreviewState.Loading,
        key1 = uri,
    ) {
        value = try {
            val bitmap = withContext(Dispatchers.IO) {
                decodeBoundedPreview(context.contentResolver, uri)
            }
            if (bitmap == null) PhotoPreviewState.Failed else PhotoPreviewState.Loaded(bitmap)
        } catch (_: IOException) {
            PhotoPreviewState.Failed
        } catch (_: SecurityException) {
            PhotoPreviewState.Failed
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.9f)
                .clip(RoundedCornerShape(22.dp))
                .background(NexoraColors.Surface),
            contentAlignment = Alignment.Center,
        ) {
            when (val state = loadState) {
                PhotoPreviewState.Loading -> Text(
                    text = stringResource(R.string.photo_preview_loading),
                    color = NexoraColors.Muted,
                    style = MaterialTheme.typography.bodyMedium,
                )
                PhotoPreviewState.Failed -> Text(
                    text = stringResource(R.string.preview_loading_error),
                    color = NexoraColors.Champagne,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(24.dp),
                )
                is PhotoPreviewState.Loaded -> Image(
                    bitmap = state.bitmap.asImageBitmap(),
                    contentDescription = stringResource(R.string.selected_photo_description),
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
            }
        }
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            NexoraPrimaryButton(
                text = stringResource(R.string.create_choose_another),
                onClick = onChooseAnother,
                modifier = Modifier.weight(1f),
            )
            androidx.compose.material3.OutlinedButton(
                onClick = onRemove,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 14.dp),
            ) {
                Text(stringResource(R.string.action_remove_photo))
            }
        }
    }
}

private sealed interface PhotoPreviewState {
    data object Loading : PhotoPreviewState
    data class Loaded(val bitmap: Bitmap) : PhotoPreviewState
    data object Failed : PhotoPreviewState
}

internal fun selectedPhotoUriAfterPickerResult(
    currentUri: String?,
    pickedUri: String?,
): String? = pickedUri ?: currentUri

private fun decodeBoundedPreview(
    contentResolver: android.content.ContentResolver,
    uri: Uri,
): Bitmap? {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null

    val maxDimension = maxOf(bounds.outWidth, bounds.outHeight)
    var sampleSize = 1
    while (maxDimension / sampleSize > 1_400) sampleSize *= 2
    val options = BitmapFactory.Options().apply {
        inSampleSize = sampleSize
        inPreferredConfig = Bitmap.Config.RGB_565
    }
    return contentResolver.openInputStream(uri)?.use {
        BitmapFactory.decodeStream(it, null, options)
    }
}
