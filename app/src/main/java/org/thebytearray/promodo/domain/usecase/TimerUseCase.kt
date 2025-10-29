package org.thebytearray.promodo.domain.usecase

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.thebytearray.promodo.domain.model.TimerState
import org.thebytearray.promodo.domain.model.TimerStatus

class TimerUseCase {
    
    fun startTimer(initialSeconds: Int): Flow<TimerState> = flow {
        var remainingSeconds = initialSeconds
        val totalSeconds = initialSeconds
        
        emit(TimerState(
            status = TimerStatus.RUNNING,
            totalSeconds = totalSeconds,
            remainingSeconds = remainingSeconds
        ))
        
        while (remainingSeconds > 0) {
            delay(1000)
            remainingSeconds--
            
            if (remainingSeconds == 0) {
                emit(TimerState(
                    status = TimerStatus.COMPLETED,
                    totalSeconds = totalSeconds,
                    remainingSeconds = 0
                ))
            } else {
                emit(TimerState(
                    status = TimerStatus.RUNNING,
                    totalSeconds = totalSeconds,
                    remainingSeconds = remainingSeconds
                ))
            }
        }
    }
}

