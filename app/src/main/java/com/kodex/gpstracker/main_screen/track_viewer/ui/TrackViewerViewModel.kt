package com.kodex.gpstracker.main_screen.track_viewer.ui

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.kodex.gpstracker.custom_ui.db.MainDb
import com.kodex.gpstracker.utils.SettingsPreferenceManager
import com.kodex.gpstracker.utils.TRACK_COLOR
import com.kodex.gpstracker.utils.TRACK_LINE_WIDTH
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TrackViewerViewModel @Inject constructor(
    private val mainDb: MainDb,
    private val settingsPreference: SettingsPreferenceManager,

    ) : ViewModel() {

    fun getTraCKColor(): String{
        return settingsPreference.getString(
            TRACK_COLOR, Color.Red.value.toString()
        )
    }

    fun getTrackLineWidth(): String {
        return settingsPreference.getString(
            TRACK_LINE_WIDTH,
            "5"
        )
    }

}