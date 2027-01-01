package com.quranfirst.app

import org.junit.Assert.assertEquals
import org.junit.Test

class UserPreferencesTest {
    @Test
    fun defaultsKeepOnboardingIncompleteAndFocusDeferred() {
        assertEquals(
            UserPreferences(onboardingCompleted = false, focusSetupDeferred = true),
            UserPreferences()
        )
    }

    @Test
    fun preferencesRepresentCompletedOnboardingWithoutEnablingFocus() {
        val saved = UserPreferences(onboardingCompleted = true, focusSetupDeferred = true)
        assertEquals(true, saved.onboardingCompleted)
        assertEquals(true, saved.focusSetupDeferred)
    }
}
