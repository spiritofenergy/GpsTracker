package com.kodex.gpstracker

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.kodex.gpstracker.main_screen.button_nav_bar.data.ButtonMenuItem
import com.kodex.gpstracker.main_screen.button_nav_bar.ui.ButtonMenu
import com.kodex.gpstracker.main_screen.home.data.HomeNavData
import com.kodex.gpstracker.main_screen.home.ui.HomeScreen
import com.kodex.gpstracker.main_screen.home.ui.HomeScreen2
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
                mutableStateOf(getString(ButtonMenuItem.Home.titleResId))
            }
            var showButtonMenu by remember{ mutableStateOf(true)
            }
            GpsTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showButtonMenu) {
                            ButtonMenu(savedInstanceState.value) { savedInstanceTitle ->

                                savedInstanceState.value = savedInstanceTitle
                                when (savedInstanceTitle) {
                                    getString(ButtonMenuItem.Home.titleResId) -> navController.navigate(HomeNavData)
                                    getString(ButtonMenuItem.Track.titleResId) -> navController.navigate(
                                        TrackNavData
                                    )

                                    getString(ButtonMenuItem.Settings.titleResId) -> navController.navigate(
                                        SettingsNavData
                                    )
                                }
                            }
                        }
                    }
                ) {
                    innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = HomeNavData,
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable<HomeNavData> {
                            HomeScreen2()
                           // navController.navigate(SettingNavData )
                        }




                        composable<TrackNavData> {
                            showButtonMenu = true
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
                            showButtonMenu = true
                            SettingsScreen()
                        }

                        composable<TrackViewerNavData> { navBackStackEntry ->
                            showButtonMenu = false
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
