package org.thebytearray.promodo.data.model

data class TimerSettings(
    val focusTimeMinutes: Int = 25,
    val breakTimeMinutes: Int = 5,
    val isDarkTheme: Boolean = false,
    val isAlarmEnabled: Boolean = true,
    val isVibrateEnabled: Boolean = true,
    val alarmSoundUri: String? = null 
)

