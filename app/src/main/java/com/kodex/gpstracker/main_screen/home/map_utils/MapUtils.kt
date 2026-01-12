package com.kodex.gpstracker.main_screen.home.map_utils

import androidx.core.graphics.drawable.toBitmap
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay
import com.kodex.gpstracker.R

fun initMyLocationOverlay(mapView: MapView): MyLocationNewOverlay {
    val gpsProvider = GpsMyLocationProvider(mapView.context)
    val myLocationOverlay = MyLocationNewOverlay(gpsProvider, mapView)
    val personBitmap = mapView.context.getDrawable(R.drawable.my_location_over)
        ?.toBitmap()
    val directionBitmap = mapView.context.getDrawable(R.drawable.follow_location)
        ?.toBitmap()
    myLocationOverlay.setPersonIcon(personBitmap)
    myLocationOverlay.setDirectionIcon(directionBitmap)
    myLocationOverlay.enableMyLocation()
    myLocationOverlay.enableFollowLocation()
    return myLocationOverlay
}