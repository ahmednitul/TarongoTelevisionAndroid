package com.tarangatelevision.app

import android.app.Application
import android.util.Log

class TarongoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        try {
            OneSignalManager.initialize(this, "eaa63514-1aab-4b63-b1dc-e47887f317d5")
        } catch (error: Exception) {
            // Push setup must never prevent the television app from launching.
            Log.e("TarongoTV", "Push setup failed; app will continue", error)
        }
    }
}
