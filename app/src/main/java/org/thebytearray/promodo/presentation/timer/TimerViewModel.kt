package org.thebytearray.promodo.presentation.timer

import android.app.Application
import android.content.Context
import android.media.RingtoneManager
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.thebytearray.promodo.data.model.TimerSettings
import org.thebytearray.promodo.data.repository.SettingsRepository
import org.thebytearray.promodo.domain.model.TimerMode
import org.thebytearray.promodo.domain.model.TimerState
import org.thebytearray.promodo.domain.model.TimerStatus
import org.thebytearray.promodo.domain.usecase.TimerUseCase

class TimerViewModel(application: Application) : AndroidViewModel(application) {
    
    private val settingsRepository = SettingsRepository(application)
    private val timerUseCase = TimerUseCase()
    
    private val _timerState = MutableStateFlow(TimerState())
    val timerState: StateFlow<TimerState> = _timerState.asStateFlow()
    
    private val _settings = MutableStateFlow(TimerSettings())
    val settings: StateFlow<TimerSettings> = _settings.asStateFlow()
    
    private var timerJob: Job? = null
    
    init {
        viewModelScope.launch {
            settingsRepository.settingsFlow.collectLatest { settings ->
                _settings.value = settings
                // If timer is not running, update the initial time
                if (_timerState.value.status == TimerStatus.IDLE) {
                    val seconds = when (_timerState.value.mode) {
                        TimerMode.FOCUS -> settings.focusTimeMinutes * 60
                        TimerMode.BREAK -> settings.breakTimeMinutes * 60
                    }
                    _timerState.value = _timerState.value.copy(
                        totalSeconds = seconds,
                        remainingSeconds = seconds
                    )
                }
            }
        }
    }
    
    fun startTimer() {
        if (_timerState.value.status == TimerStatus.RUNNING) return
        
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            timerUseCase.startTimer(_timerState.value.remainingSeconds).collectLatest { state ->
                _timerState.value = state.copy(mode = _timerState.value.mode)
                
                if (state.status == TimerStatus.COMPLETED) {
                    onTimerCompleted()
                }
            }
        }
    }
    
    fun pauseTimer() {
        timerJob?.cancel()
        _timerState.value = _timerState.value.copy(status = TimerStatus.PAUSED)
    }
    
    fun restartTimer() {
        timerJob?.cancel()
        val seconds = when (_timerState.value.mode) {
            TimerMode.FOCUS -> _settings.value.focusTimeMinutes * 60
            TimerMode.BREAK -> _settings.value.breakTimeMinutes * 60
        }
        _timerState.value = TimerState(
            mode = _timerState.value.mode,
            status = TimerStatus.IDLE,
            totalSeconds = seconds,
            remainingSeconds = seconds
        )
    }
    
    fun toggleMode() {
        timerJob?.cancel()
        val newMode = if (_timerState.value.mode == TimerMode.FOCUS) {
            TimerMode.BREAK
        } else {
            TimerMode.FOCUS
        }
        val seconds = when (newMode) {
            TimerMode.FOCUS -> _settings.value.focusTimeMinutes * 60
            TimerMode.BREAK -> _settings.value.breakTimeMinutes * 60
        }
        _timerState.value = TimerState(
            mode = newMode,
            status = TimerStatus.IDLE,
            totalSeconds = seconds,
            remainingSeconds = seconds
        )
    }
    
    private fun onTimerCompleted() {
        val context = getApplication<Application>()
        
        // Play alarm if enabled
        if (_settings.value.isAlarmEnabled) {
            try {
                val alarmUri = if (_settings.value.alarmSoundUri != null) {
                    android.net.Uri.parse(_settings.value.alarmSoundUri)
                } else {
                    RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                }
                val ringtone = RingtoneManager.getRingtone(context, alarmUri)
                ringtone.play()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        
        // Vibrate if enabled
        if (_settings.value.isVibrateEnabled) {
            vibrate(context)
        }
    }
    
    @Suppress("DEPRECATION")
    private fun vibrate(context: Context) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
                val vibrator = vibratorManager.defaultVibrator
                vibrator.vibrate(VibrationEffect.createOneShot(1000, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator.vibrate(VibrationEffect.createOneShot(1000, VibrationEffect.DEFAULT_AMPLITUDE))
                } else {
                    vibrator.vibrate(1000)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}

