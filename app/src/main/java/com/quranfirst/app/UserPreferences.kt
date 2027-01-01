package com.quranfirst.app

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userPreferencesDataStore by preferencesDataStore(name = "user_preferences")

data class UserPreferences(
    val onboardingCompleted: Boolean = false,
    val focusSetupDeferred: Boolean = true
)

class UserPreferencesRepository(private val context: Context) {
    val preferences: Flow<UserPreferences> = context.userPreferencesDataStore.data.map { values ->
        UserPreferences(
            onboardingCompleted = values[ONBOARDING_COMPLETED] ?: false,
            focusSetupDeferred = values[FOCUS_SETUP_DEFERRED] ?: true
        )
    }

    suspend fun completeOnboarding(focusSetupDeferred: Boolean) {
        context.userPreferencesDataStore.edit { values ->
            values[ONBOARDING_COMPLETED] = true
            values[FOCUS_SETUP_DEFERRED] = focusSetupDeferred
        }
    }

    private companion object {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val FOCUS_SETUP_DEFERRED = booleanPreferencesKey("focus_setup_deferred")
    }
}
