package com.kodex.gpstracker.main_screen.tracker.ui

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
import com.kodex.gpstracker.utils.TimeUtils
import com.kodex.gpstracker.utils.TimerManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.TimerTask
import javax.inject.Inject

@HiltViewModel
class TrackScreenViewModel @Inject constructor(
    private val mainDb: MainDb
) : ViewModel() {
    val trackList = mainDb.trackDao.getAllTracks()


}