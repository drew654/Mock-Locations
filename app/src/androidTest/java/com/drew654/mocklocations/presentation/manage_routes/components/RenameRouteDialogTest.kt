package com.drew654.mocklocations.presentation.manage_routes.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsFocused
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.Rule
import org.junit.Test

class RenameRouteDialogTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun dialogRequestsFocus() {
        composeTestRule.setContent {
            RenameRouteDialog(
                routeName = "My Route"
            )
        }

        composeTestRule.onNodeWithText("Route name").assertIsFocused()
    }

    @Test
    fun dialogDisplaysRouteName() {
        composeTestRule.setContent {
            RenameRouteDialog(
                routeName = "My Route"
            )
        }

        composeTestRule.onNodeWithText("My Route").assertIsDisplayed()
    }

    @Test
    fun saveButton_isEnabled_whenValuePassed() {
        composeTestRule.setContent {
            RenameRouteDialog(
                routeName = "My Route",
                isSaveRouteEnabled = true
            )
        }

        composeTestRule.onNodeWithText("Save route").assertIsEnabled()
    }

    @Test
    fun saveButton_isNotEnabled_whenValuePassed() {
        composeTestRule.setContent {
            RenameRouteDialog(
                routeName = "My Route",
                isSaveRouteEnabled = false
            )
        }

        composeTestRule.onNodeWithText("Save route").assertIsNotEnabled()
    }

    @Test
    fun saveButton_triggersCallback() {
        var clicked = false
        composeTestRule.setContent {
            RenameRouteDialog(
                routeName = "My Route",
                isSaveRouteEnabled = true,
                onConfirm = { clicked = true }
            )
        }

        composeTestRule.onNodeWithText("Save route").performClick()

        assertTrue(clicked)
    }

    @Test
    fun cancelButton_triggersCallback() {
        var clicked = false
        composeTestRule.setContent {
            RenameRouteDialog(
                routeName = "My Route",
                onDismiss = { clicked = true }
            )
        }

        composeTestRule.onNodeWithText("Cancel").performClick()

        assertTrue(clicked)
    }

    @Test
    fun routeNameTextField_triggersCallback() {
        var updatedRouteName = ""
        composeTestRule.setContent {
            RenameRouteDialog(
                routeName = "My Route",
                onRouteNameChange = { updatedRouteName = it }
            )
        }

        composeTestRule.onNodeWithText("Route name").performTextReplacement("New Route")

        assertEquals("New Route", updatedRouteName)
    }
}
