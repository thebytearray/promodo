package org.thebytearray.promodo.presentation.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.thebytearray.promodo.data.model.TimerSettings
import org.thebytearray.promodo.data.repository.SettingsRepository

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    
    private val settingsRepository = SettingsRepository(application)
    
    private val _settings = MutableStateFlow(TimerSettings())
    val settings: StateFlow<TimerSettings> = _settings.asStateFlow()
    
    init {
        viewModelScope.launch {
            settingsRepository.settingsFlow.collectLatest { settings ->
                _settings.value = settings
            }
        }
    }
    
    fun updateFocusTime(minutes: Int) {
        viewModelScope.launch {
            settingsRepository.updateFocusTime(minutes)
        }
    }
    
    fun updateBreakTime(minutes: Int) {
        viewModelScope.launch {
            settingsRepository.updateBreakTime(minutes)
        }
    }
    
    fun updateTheme(isDark: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateTheme(isDark)
        }
    }
    
    fun updateAlarmEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateAlarmEnabled(enabled)
        }
    }
    
    fun updateVibrateEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateVibrateEnabled(enabled)
        }
    }
    
    fun updateAlarmSoundUri(uri: String?) {
        viewModelScope.launch {
            settingsRepository.updateAlarmSoundUri(uri)
        }
    }
}

