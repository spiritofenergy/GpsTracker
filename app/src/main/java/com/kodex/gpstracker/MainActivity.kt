package com.kodex.gpstracker

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.kodex.gpstracker.main_screen.button_nav_bar.data.ButtonMenuItem
import com.kodex.gpstracker.main_screen.button_nav_bar.ui.ButtonMenu
import com.kodex.gpstracker.main_screen.home.data.HomeNavData
import com.kodex.gpstracker.main_screen.home.ui.HomeScreen
import com.kodex.gpstracker.main_screen.settings.data.SettingsNavData
import com.kodex.gpstracker.main_screen.settings.ui.SettingsScreen
import com.kodex.gpstracker.main_screen.track_viewer.data.TrackViewerNavData
import com.kodex.gpstracker.main_screen.track_viewer.ui.TrackerViewerScreen
import com.kodex.gpstracker.main_screen.tracker.ui.TrackerScreen
import com.kodex.gpstracker.main_screen.tracker.data.TrackNavData
import com.kodex.gpstracker.ui.theme.GpsTrackerTheme
import dagger.hilt.android.AndroidEntryPoint
import org.osmdroid.config.Configuration

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setUpOSM(this)
        setContent {
            val navController = rememberNavController()
            val savedInstanceState = remember{
                mutableStateOf(ButtonMenuItem.Home.title)
            }
            GpsTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        ButtonMenu(savedInstanceState.value){savedInstanceTitle ->

                            savedInstanceState.value = savedInstanceTitle
                            when(savedInstanceTitle){
                                ButtonMenuItem.Home.title -> navController.navigate(HomeNavData)
                                ButtonMenuItem.Track.title -> navController.navigate(TrackNavData)
                                ButtonMenuItem.Settings.title -> navController.navigate(SettingsNavData)
                            }

                        }
                    }) {
                    innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = HomeNavData,
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable<HomeNavData> {
                            HomeScreen()
                           // navController.navigate(SettingNavData )
                        }




                        composable<TrackNavData> {
                            TrackerScreen(
                                onTrackClick = {trackData ->
                                    navController.navigate(TrackViewerNavData(
                                        name = trackData.name,
                                        date = trackData.date,
                                        distance = trackData.distance,
                                        time = trackData.time,
                                        averagedSpeed = trackData.averagedSpeed,
                                        geoPoints = trackData.geoPoints
                                    ))
                                }
                            )
                        }

                        composable<SettingsNavData> {
                            SettingsScreen()
                        }

                        composable<TrackViewerNavData> { navBackStackEntry ->
                            val navData = navBackStackEntry.toRoute<TrackViewerNavData>()
                            TrackerViewerScreen(navData = navData)
                        }
                    }
                }
            }
        }
    }
}
private fun setUpOSM(context: Context){
    val config = Configuration.getInstance()
    config.load(context, context.getSharedPreferences("osmdroid", Context.MODE_PRIVATE))
    config.userAgentValue = context.packageName
}
