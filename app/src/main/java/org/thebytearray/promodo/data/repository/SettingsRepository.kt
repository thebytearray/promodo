package org.thebytearray.promodo.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.thebytearray.promodo.data.model.TimerSettings

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "timer_settings")

class SettingsRepository(private val context: Context) {
    
    private object PreferencesKeys {
        val FOCUS_TIME = intPreferencesKey("focus_time")
        val BREAK_TIME = intPreferencesKey("break_time")
        val IS_DARK_THEME = booleanPreferencesKey("is_dark_theme")
        val IS_ALARM_ENABLED = booleanPreferencesKey("is_alarm_enabled")
        val IS_VIBRATE_ENABLED = booleanPreferencesKey("is_vibrate_enabled")
        val ALARM_SOUND_URI = androidx.datastore.preferences.core.stringPreferencesKey("alarm_sound_uri")
    }
    
    val settingsFlow: Flow<TimerSettings> = context.dataStore.data.map { preferences ->
        TimerSettings(
            focusTimeMinutes = preferences[PreferencesKeys.FOCUS_TIME] ?: 25,
            breakTimeMinutes = preferences[PreferencesKeys.BREAK_TIME] ?: 5,
            isDarkTheme = preferences[PreferencesKeys.IS_DARK_THEME] ?: false,
            isAlarmEnabled = preferences[PreferencesKeys.IS_ALARM_ENABLED] ?: true,
            isVibrateEnabled = preferences[PreferencesKeys.IS_VIBRATE_ENABLED] ?: true,
            alarmSoundUri = preferences[PreferencesKeys.ALARM_SOUND_URI]
        )
    }
    
    suspend fun updateFocusTime(minutes: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.FOCUS_TIME] = minutes
        }
    }
    
    suspend fun updateBreakTime(minutes: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.BREAK_TIME] = minutes
        }
    }
    
    suspend fun updateTheme(isDark: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_DARK_THEME] = isDark
        }
    }
    
    suspend fun updateAlarmEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_ALARM_ENABLED] = enabled
        }
    }
    
    suspend fun updateVibrateEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_VIBRATE_ENABLED] = enabled
        }
    }
    
    suspend fun updateAlarmSoundUri(uri: String?) {
        context.dataStore.edit { preferences ->
            if (uri != null) {
                preferences[PreferencesKeys.ALARM_SOUND_URI] = uri
            } else {
                preferences.remove(PreferencesKeys.ALARM_SOUND_URI)
            }
        }
    }
}

