package com.nexora.app.ui.screens

import org.junit.Assert.assertEquals
import org.junit.Test

class PhotoPickerSelectionTest {
    @Test
    fun cancellingPickerPreservesPreviouslySelectedPhoto() {
        val existingUri = "content://photos/previous"

        assertEquals(
            existingUri,
            selectedPhotoUriAfterPickerResult(currentUri = existingUri, pickedUri = null),
        )
    }

    @Test
    fun selectingAnotherPhotoReplacesPreviousPhoto() {
        assertEquals(
            "content://photos/new",
            selectedPhotoUriAfterPickerResult(
                currentUri = "content://photos/previous",
                pickedUri = "content://photos/new",
            ),
        )
    }
}
