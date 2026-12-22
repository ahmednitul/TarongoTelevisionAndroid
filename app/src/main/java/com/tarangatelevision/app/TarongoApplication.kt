// onesignal:managed v1
package com.tarangatelevision.app

import android.app.Application

class TarongoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        OneSignalManager.initialize(this, "eaa63514-1aab-4b63-b1dc-e47887f317d5")
    }
}
