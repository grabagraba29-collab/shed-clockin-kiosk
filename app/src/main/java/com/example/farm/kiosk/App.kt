package com.example.farm.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("shed-clockin-kiosk", "engine ready=$ok ($message)") }
    }
}
