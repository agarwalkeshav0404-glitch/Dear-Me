package com.dearme.app

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class NavigationTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun tabsOpenPlaceholdersAndReturnToToday() {
        for (tab in listOf("Plan", "Alarm", "Focus", "More")) {
            compose.onNodeWithText(tab).performClick()
            compose.onNode(hasText(tab) and isSelected()).assertExists()
            compose.onNodeWithText("Placeholder · $tab is not available yet.").assertExists()
        }
        compose.onNodeWithText("Today").performClick()
        compose.onNodeWithText("Hello, Alex").assertExists()
        compose.onNodeWithText("Travel home").performScrollTo().assertIsDisplayed()
    }

    @Test fun startOnlyOpensFocusPreview() {
        compose.onNodeWithText("Start working").performScrollTo().performClick()
        compose.onNodeWithText("No focus session has started.").assertExists()
        compose.runOnUiThread { compose.activity.onBackPressedDispatcher.onBackPressed() }
        compose.onNodeWithText("Start working").assertExists()
    }
}
