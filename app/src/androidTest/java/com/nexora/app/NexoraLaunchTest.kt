package com.nexora.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class NexoraLaunchTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun launchScreenShowsBrandAndFoundationLabel() {
        composeRule.onNodeWithText("NEXORA").assertIsDisplayed()
        composeRule.onNodeWithText("Project foundation").assertIsDisplayed()
    }
}
