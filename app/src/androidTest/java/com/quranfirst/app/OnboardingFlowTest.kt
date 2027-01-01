package com.quranfirst.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class OnboardingFlowTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun userCanCompleteOnboardingAndReachHomeWithoutFocus() {
        composeRule.onNodeWithText("Mulai").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("Lanjutkan").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("Nanti saja").assertIsDisplayed().performClick()

        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodes(
                androidx.compose.ui.test.hasText("Selamat datang")
            ).fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Selamat datang").assertIsDisplayed()
        composeRule.onNodeWithText("Belum diatur — fitur ini tidak aktif.").assertIsDisplayed()
    }
}
