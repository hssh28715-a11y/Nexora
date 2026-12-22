package com.nexora.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class NexoraLaunchTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun launchShowsWelcomeThenEntersHomeFeed() {
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Enter NEXORA").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Enter NEXORA").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("The daily edit").assertIsDisplayed()
        composeRule.onNodeWithText("Your circle").assertIsDisplayed()
    }

    @Test
    fun allMainDestinationsAndCreateScreenAreReachable() {
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Enter NEXORA").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Enter NEXORA").performClick()

        composeRule.onNodeWithContentDescription("Explore").performClick()
        composeRule.onNodeWithText("Find a little inspiration for your next chapter.").assertIsDisplayed()

        composeRule.onNodeWithContentDescription("Reels").performClick()
        composeRule.onNodeWithText("Short-form visual stories.").assertIsDisplayed()

        composeRule.onNodeWithContentDescription("Messages").performClick()
        composeRule.onNodeWithText("Private conversations, thoughtfully presented.").assertIsDisplayed()

        composeRule.onNodeWithContentDescription("Profile").performClick()
        composeRule.onNodeWithText("NEXORA Member").assertIsDisplayed()

        composeRule.onNodeWithContentDescription("Create").performClick()
        composeRule.onNodeWithText("Create a post").assertIsDisplayed()
        composeRule.onNodeWithText("Choose a photo").assertIsDisplayed()
    }
}
