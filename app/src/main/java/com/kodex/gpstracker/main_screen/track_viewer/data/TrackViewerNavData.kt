package com.kodex.gpstracker.main_screen.track_viewer.data

import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
data class TrackViewerNavData (

    val name: String,
    val date: String,
    val distance: String,
    val time: String = "",
    val averagedSpeed: String,
    val geoPoints: String
)