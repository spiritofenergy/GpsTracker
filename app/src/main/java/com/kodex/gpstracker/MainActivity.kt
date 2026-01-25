package com.kodex.gpstracker

import android.Manifest
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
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
import com.kodex.gpstracker.main_screen.settings.data.SettingsNavData
import com.kodex.gpstracker.main_screen.settings.ui.SettingsScreen
import com.kodex.gpstracker.main_screen.track_viewer.data.TrackViewerNavData
import com.kodex.gpstracker.main_screen.track_viewer.ui.TrackerViewerScreen
import com.kodex.gpstracker.main_screen.tracker.ui.TrackerScreen
import com.kodex.gpstracker.main_screen.tracker.data.TrackNavData
import com.kodex.gpstracker.ui.theme.GpsTrackerTheme
import com.kodex.gpstracker.utils.PermissionManager
import dagger.hilt.android.AndroidEntryPoint
import org.osmdroid.config.Configuration

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private var isPermissionGranted = mutableStateOf(false)
    private lateinit var fineLocationPermission: ActivityResultLauncher<String>
    private lateinit var bgLocationPermission: ActivityResultLauncher<String>

    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setUpOSM(this)

        fineLocationPermission = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->
            isPermissionGranted.value = isGranted
            if (isGranted) {
                PermissionManager.checkBackgroundLocation(
                    this,
                    onPermissionGranted = {
                        Toast.makeText(this, "Permission 61 granted", Toast.LENGTH_LONG).show()
                    },
                    onPermissionDenied = {
                    }
                )
            }
        }
        bgLocationPermission = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->
            Toast.makeText(
                this,
                "Permission NO Вы не сможете 69 granted: $isGranted",
                Toast.LENGTH_LONG
            ).show()
        }
        PermissionManager.checkFineLocation(
            this,
            onPermissionGranted = {
                Toast.makeText(this, "Permission granted", Toast.LENGTH_LONG).show()
            },
            onPermissionDenied = {
                fineLocationPermission.launch(
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            }
        )



                PermissionManager.checkFineLocation(
                    this,
                    onPermissionGranted = {
                        isPermissionGranted.value = true
                        Toast.makeText(this, "Fine Permission granted", Toast.LENGTH_LONG).show()
                        PermissionManager.checkBackgroundLocation(
                            this,
                            onPermissionGranted = {
                                Toast.makeText(this, "Permission BG granted", Toast.LENGTH_LONG)
                                    .show()
                            },
                            onPermissionDenied = {
                                Toast.makeText(this, "Permission BG denied", Toast.LENGTH_LONG)
                                    .show()
                                bgLocationPermission.launch(
                                    Manifest.permission.ACCESS_BACKGROUND_LOCATION
                                )
                            }
                        )
                    },
                    onPermissionDenied = {
                        Toast.makeText(this, "Permission denied", Toast.LENGTH_LONG).show()
                        fineLocationPermission.launch(
                            Manifest.permission.ACCESS_FINE_LOCATION
                        )
                    }
                )



                setContent {
                    val navController = rememberNavController()
                    val savedInstanceState = remember {
                        mutableStateOf(getString(ButtonMenuItem.Home.titleResId))
                    }
                    var showButtonMenu by remember {
                        mutableStateOf(true)
                    }
                    GpsTrackerTheme {
                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            bottomBar = {
                                if (showButtonMenu) {
                                    ButtonMenu(savedInstanceState.value) { savedInstanceTitle ->

                                        savedInstanceState.value = savedInstanceTitle
                                        when (savedInstanceTitle) {
                                            getString(ButtonMenuItem.Home.titleResId) -> navController.navigate(
                                                HomeNavData
                                            )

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
                        ) { innerPadding ->
                            NavHost(
                                navController = navController,
                                startDestination = HomeNavData,
                                modifier = Modifier.padding(innerPadding)
                            ) {

                                composable<HomeNavData> {
                                    HomeScreen(
                                        isPermissionGranted.value,
                                        onRequestPermission = {
                                            fineLocationPermission.launch(
                                                Manifest.permission.ACCESS_FINE_LOCATION
                                            )
                                        }
                                    )
                                }
                                composable<TrackNavData> {
                                    showButtonMenu = true
                                    TrackerScreen(
                                        onTrackClick = { trackData ->
                                            navController.navigate(
                                                TrackViewerNavData(
                                                    name = trackData.name,
                                                    date = trackData.date,
                                                    distance = trackData.distance,
                                                    time = trackData.time,
                                                    averagedSpeed = trackData.averagedSpeed,
                                                    geoPoints = trackData.geoPoints
                                                )
                                            )
                                        }
                                    )
                                }

                                composable<SettingsNavData> {
                                    showButtonMenu = true
                                    SettingsScreen()
                                }

                                composable<TrackViewerNavData> { navBackStackEntry ->
                                    showButtonMenu = false
                                    val navData =
                                        navBackStackEntry.toRoute<TrackViewerNavData>()
                                    TrackerViewerScreen(navData = navData)
                                }
                            }
                        }
                    }

                }
            }
    }

                    private fun setUpOSM(context: Context) {
                val config = Configuration.getInstance()
                config.load(context, context.getSharedPreferences("osmdroid", Context.MODE_PRIVATE))
                config.userAgentValue = context.packageName
            }

