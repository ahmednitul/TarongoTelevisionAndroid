// onesignal:managed v1
// Centralized OneSignal wrapper.
package com.tarangatelevision.app

import android.content.Context
import com.onesignal.OneSignal
import com.onesignal.debug.LogLevel

object OneSignalManager {
    private var initialized = false

    @Synchronized
    fun initialize(context: Context, appId: String) {
        if (initialized) return
        OneSignal.Debug.logLevel = LogLevel.NONE
        OneSignal.initWithContext(context.applicationContext, appId)
        initialized = true
    }
}
