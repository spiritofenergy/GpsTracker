package com.kodex.gpstracker.main_screen.home.ui

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kodex.gpstracker.custom_ui.db.MainDb
import com.kodex.gpstracker.location.data.LocationDataSharer
import com.kodex.gpstracker.main_screen.tracker.data.TrackData
import com.kodex.gpstracker.utils.LOCATION_UPDATE_INTERVAL
import com.kodex.gpstracker.utils.PRIORITY
import com.kodex.gpstracker.utils.SettingsPreferenceManager
import com.kodex.gpstracker.utils.TRACK_COLOR
import com.kodex.gpstracker.utils.TRACK_LINE_WIDTH
import com.kodex.gpstracker.utils.TimerManager
import com.kodex.gpstracker.utils.TimeUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.TimerTask
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private var timerManager: TimerManager,
    private val locationDataSharer: LocationDataSharer,
    private val settingsPreference: SettingsPreferenceManager,
    private val mainDb: MainDb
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

    fun insertTrack(trackData: TrackData) = viewModelScope.launch(Dispatchers.IO) {
        mainDb.trackDao.insertTrack(trackData.copy(
            time =timerState.value
        ))
    }

    fun stopTimer(){
        timerManager.stopTimer()
    }

    fun getLocationUpdateInterval(): String {
        return settingsPreference.getString(
            LOCATION_UPDATE_INTERVAL,
            "5000"
        )

    }
        fun getPriority(): String{
            return settingsPreference.getString(
                PRIORITY, "PRIORITY_HIGH_ACCURACY"
            )
        }

    fun getTrackLineWidth(): String {
        return settingsPreference.getString(
            TRACK_LINE_WIDTH,
            "5"
        )
    }
    fun getTraCKColor(): String{
        return settingsPreference.getString(
            TRACK_COLOR, Color.Red.value.toString()
        )
    }

}
