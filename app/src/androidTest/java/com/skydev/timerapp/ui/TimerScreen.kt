package com.skydev.timerapp.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.skydev.timerapp.ui.timer.ActionButton
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class TimerScreenTests {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun test_start_click_button() {
        var clicked = false

        composeRule.setContent {
            ActionButton(label = "test"){
                clicked = true
            }
        }

        composeRule
            .onNodeWithTag("action_button")
            .performClick()

        assertTrue(clicked)

    }
}
