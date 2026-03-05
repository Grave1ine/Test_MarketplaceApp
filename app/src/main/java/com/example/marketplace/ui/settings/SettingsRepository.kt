package com.example.marketplace.ui.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

val Context.settingsDataStore by preferencesDataStore(name = "settings")

class SettingsRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        val THEME_KEY = booleanPreferencesKey("dark_theme")
        val LANGUAGE_KEY = stringPreferencesKey("language")
    }

    private val dataStore = context.settingsDataStore

    val isDarkTheme: Flow<Boolean> = dataStore.data
        .map { prefs -> prefs[THEME_KEY] ?: false }

    val language: Flow<String> = dataStore.data
        .map { prefs -> prefs[LANGUAGE_KEY] ?: "ru" }

    suspend fun toggleTheme() {
        dataStore.edit { prefs ->
            val current = prefs[THEME_KEY] ?: false
            prefs[THEME_KEY] = !current
        }
    }

    suspend fun toggleLanguage() {
        dataStore.edit { prefs ->
            val current = prefs[LANGUAGE_KEY] ?: "ru"
            prefs[LANGUAGE_KEY] = if (current == "ru") "en" else "ru"
        }
    }
}