package com.kodex.gpstracker.location

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class LocationService: Service() {

    override fun onBind(intent: Intent?): IBinder? {

        return null
    }

    override fun onCreate() {
        Log.d("LocTag_1", "Service create")
        super.onCreate()

    }

    override fun onDestroy() {
        Log.d("LocTag_2", "Service destroy")
        super.onDestroy()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("LocTag_3", "Service onStartCommand ${intent?.getStringExtra("test")}")
        return START_STICKY
    }
}