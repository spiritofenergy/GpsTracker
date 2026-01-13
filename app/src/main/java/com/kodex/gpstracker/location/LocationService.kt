package com.kodex.gpstracker.location

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.ContentProviderClient
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.os.Looper
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.navigationevent.NavigationEventDispatcher
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.kodex.gpstracker.R
import com.kodex.gpstracker.location.data.LocationData
import com.kodex.gpstracker.location.data.LocationDataSharer
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.osmdroid.util.GeoPoint
import javax.inject.Inject
import kotlin.time.ExperimentalTime

@AndroidEntryPoint
class LocationService: Service() {
    @Inject
    lateinit var locationDataSharer: LocationDataSharer
    private var updateLocationTime = 3000L
    private var locationPriority = Priority.PRIORITY_HIGH_ACCURACY
    private lateinit var locationProviderClient: FusedLocationProviderClient

      private val locationCallback = object : LocationCallback() {
          override fun onLocationResult(locationResult: LocationResult) {
              super.onLocationResult(locationResult)
              val location = locationResult.lastLocation
              if (location != null) {
                  val geoPoint = GeoPoint(
                      location.latitude,
                      location.longitude,
                      location.altitude
                  )
                  val locationData = LocationData(
                      speed = location.speed,
                      distance = 0.0f,
                      startServiceTime = 0L,
                      geoPoint = geoPoint,
                  )
                  CoroutineScope(Dispatchers.IO).launch {
                      locationDataSharer.updateLocation(
                          locationData
                      )
                  }
              }
          }
      }

    override fun onBind(intent: Intent?): IBinder? {

        return null
    }

    override fun onCreate() {
        initLocationProviderClient()
         super.onCreate()

    }

    override fun onDestroy() {
        locationProviderClient.removeLocationUpdates(locationCallback)
        super.onDestroy()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        showNotification()
        startLocationUpdates()
        return START_STICKY
    }

    private fun initLocationProviderClient() {
       /* val locationRequest = LocationRequest.Builder(
            locationPriority, updateLocationTime)
            .build()*/
        locationProviderClient = LocationServices
            .getFusedLocationProviderClient(this)
    }

    private fun startLocationUpdates() {
        val locationRequest = LocationRequest.Builder(
            locationPriority, updateLocationTime)
            .build()

        locationProviderClient.requestLocationUpdates(
            locationRequest,
            locationCallback,
            Looper.myLooper(),

        )
    }

    private fun showNotification() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "channel_1",
                "Location Service",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
        val intent = Intent(this, LocationService::class.java)
        val contentIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(
            this,
            "channel_1")
            .setContentTitle("GPS Tracker - Location Service")
            .setContentText("GPS Tracker Running")
            .setSmallIcon(R.drawable.my_location)
            .setContentIntent(contentIntent)
            .build()
        startForeground(10,notification)

    }
}