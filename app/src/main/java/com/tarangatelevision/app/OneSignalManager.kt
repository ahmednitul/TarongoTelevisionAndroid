package com.tarangatelevision.app

import android.content.Context
import android.util.Log
import com.onesignal.OneSignal
import com.onesignal.debug.LogLevel

/**
 * Keeps push initialization from preventing the TV app from opening.
 * If Firebase/OneSignal configuration is incomplete, the WebView can still start.
 */
object OneSignalManager {
    @Volatile
    private var initialized = false

    @Synchronized
    fun initialize(context: Context, appId: String) {
        if (initialized) return
        try {
            OneSignal.Debug.logLevel = LogLevel.NONE
            OneSignal.initWithContext(context.applicationContext, appId)
            initialized = true
            Log.i("TarongoTV", "OneSignal initialization completed")
        } catch (error: Exception) {
            initialized = false
            Log.e(
                "TarongoTV",
                "OneSignal initialization failed; continuing without push notifications",
                error
            )
        }
    }

    fun isInitialized(): Boolean = initialized
}
