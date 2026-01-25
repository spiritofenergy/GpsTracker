package com.kodex.gpstracker.main_screen.track_viewer.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.kodex.gpstracker.R
import com.kodex.gpstracker.custom_ui.Map
import com.kodex.gpstracker.custom_ui.RoundedCornerText
import com.kodex.gpstracker.location.data.MapData
import com.kodex.gpstracker.main_screen.home.map_utils.getPolyLineFromString
import com.kodex.gpstracker.main_screen.track_viewer.data.TrackViewerNavData

@Composable
fun TrackerViewerScreen(
    viewModel: TrackViewerViewModel = hiltViewModel(),
    navData: TrackViewerNavData
) {

    val geoPoints = remember {
        getPolyLineFromString(navData.geoPoints)
    }


    Map(
        lineColor = Color(viewModel.getTraCKColor().toULong()).toArgb(),
        lineWidth = viewModel.getTrackLineWidth().toFloat(),
        timerText = navData.time,
        mapData = MapData(name = navData.name,navData.averagedSpeed, navData.distance,"0.0"),
        geoPointsList = geoPoints,
        topTextPanel = {
           RoundedCornerText(text = stringResource(R.string.name_track) + ": ${navData.name}", fontSize = 18,
               fontWeight = FontWeight.Bold)

       },
        topButtonIconId = R.drawable.my_location_over,
        middleButtonIconId = R.drawable.my_location,
        bottomButtonIconId = R.drawable.ic_finish,

        onTopButtonClick = { mapView, myLocationOverlay ->
            myLocationOverlay.disableFollowLocation()
            mapView.controller.animateTo(geoPoints.first() )
        },

        onMiddleButtonClick = { mapView, myLocationOverlay ->
            myLocationOverlay.enableFollowLocation()
            mapView.controller.animateTo(myLocationOverlay.myLocation)

        },
        onBottomButtonClick = {mapView, myLocationOverlay ->
            myLocationOverlay.disableFollowLocation()
            mapView.controller.animateTo(geoPoints.last() )
        },
        onPolylineInit = { _ ->

        }
    )
}
