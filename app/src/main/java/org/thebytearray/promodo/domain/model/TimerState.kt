package org.thebytearray.promodo.domain.model

enum class TimerMode {
    FOCUS, BREAK
}

enum class TimerStatus {
    IDLE, RUNNING, PAUSED, COMPLETED
}

data class TimerState(
    val mode: TimerMode = TimerMode.FOCUS,
    val status: TimerStatus = TimerStatus.IDLE,
    val totalSeconds: Int = 0,
    val remainingSeconds: Int = 0
) {
    val progress: Float
        get() = if (totalSeconds > 0) {
            (totalSeconds - remainingSeconds).toFloat() / totalSeconds.toFloat()
        } else 0f
    
    val formattedTime: String
        get() {
            val minutes = remainingSeconds / 60
            val seconds = remainingSeconds % 60
            return String.format("%02d:%02d", minutes, seconds)
        }
}

