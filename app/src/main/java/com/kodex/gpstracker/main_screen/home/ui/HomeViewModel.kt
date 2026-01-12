package com.kodex.gpstracker.main_screen.home.ui

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.kodex.gpstracker.utils.TimerManager
import com.kodex.gpstracker.utils.TimeUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.TimerTask
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private var timerManager: TimerManager
) : ViewModel() {
    val timerState = mutableStateOf("00:00:00:00")

    fun startTimer(startTimerInMillis: Long) {
        timerManager.startTimer(object : TimerTask() {
            override fun run() {
                timerState.value = TimeUtils.getTimerTime(startTimerInMillis)
            }
        })

    }
    fun stopTimer(){
        timerManager.stopTimer()
    }
}
