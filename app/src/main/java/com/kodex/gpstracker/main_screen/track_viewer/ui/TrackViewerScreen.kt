package com.kodex.gpstracker.main_screen.track_viewer.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kodex.gpstracker.R
import com.kodex.gpstracker.custom_ui.RoundedCornerText
import com.kodex.gpstracker.custom_ui.TrackDialog
import com.kodex.gpstracker.main_screen.home.map_utils.geoPointsToString
import com.kodex.gpstracker.main_screen.home.map_utils.initMyLocationOverlay
import com.kodex.gpstracker.main_screen.home.map_utils.startLocationService
import com.kodex.gpstracker.main_screen.home.map_utils.stopLocationService
import com.kodex.gpstracker.main_screen.track_viewer.data.TrackViewerNavData
import com.kodex.gpstracker.main_screen.tracker.data.TrackData
import com.kodex.gpstracker.utils.TimeUtils
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Polyline
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

@Composable
fun TrackerViewerScreen(
    viewModel: TrackViewerViewModel = hiltViewModel(),
    navData: TrackViewerNavData
) {
    val context = LocalContext.current
    var myLocationOverlay by remember {
        mutableStateOf<MyLocationNewOverlay?>(null)
    }

    var myPolyLine by remember {
        mutableStateOf<Polyline?>(null)
    }

    val mapView = remember {
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(15.0)

        }
    }

    LaunchedEffect(Unit) {
        myPolyLine = Polyline().apply {
            outlinePaint.color = Color(viewModel.getTraCKColor().toULong()).toArgb()
            outlinePaint.strokeWidth = viewModel.getTrackLineWidth().toFloat()
        }
        myLocationOverlay = initMyLocationOverlay(mapView)
        mapView.overlays.add(myPolyLine)
        mapView.overlays.add(myLocationOverlay)
    }
    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            {
                mapView
            },
            Modifier.fillMaxSize()
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.SpaceBetween
        )
        {
            Column() {
                RoundedCornerText(text = "Time: ${navData.time}")
                Spacer(Modifier.padding(3.dp))
                RoundedCornerText(text = "Average Speed: $navData.averagedSpeed km/h")
                Spacer(Modifier.padding(3.dp))
                RoundedCornerText(text = "Speed: 0.0  km/h")
                Spacer(Modifier.padding(3.dp))
                RoundedCornerText(
                    text = "Distance: ${navData.time}distance km",
                    fontSize = 22,
                    fontWeight = FontWeight.Bold
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth(), horizontalAlignment = Alignment.End
            ) {
                Spacer(Modifier.height(5.dp))

                FloatingActionButton(
                    onClick = {
                        myLocationOverlay?.enableFollowLocation()
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.my_location_over),
                        contentDescription = "1"
                    )
                }

                Spacer(Modifier.height(5.dp))
                FloatingActionButton(
                    onClick = {
                        mapView.controller.animateTo(myLocationOverlay?.myLocation)
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.my_location),
                        contentDescription = "2"
                    )
                }
                Spacer(Modifier.height(5.dp))
                FloatingActionButton(
                    onClick = {

                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.stop_location),
                        contentDescription = "3"
                    )
                }
            }
        }
    }
}
