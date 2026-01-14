package com.kodex.gpstracker.main_screen.home.ui

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kodex.gpstracker.location.data.LocationDataSharer
import com.kodex.gpstracker.utils.TimerManager
import com.kodex.gpstracker.utils.TimeUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.TimerTask
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private var timerManager: TimerManager,
    private val locationDataSharer: LocationDataSharer,
) : ViewModel() {
    val timerState = mutableStateOf("00:00:00:00")
    val locationDataFlow = locationDataSharer.locationDataFlow


    init {
        viewModelScope.launch {
            locationDataSharer.locationDataFlow.collect{locationData ->
                Log.d("LocTag_2", "LocationData: ${locationData.geoPoints}")
            }
        }
    }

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
