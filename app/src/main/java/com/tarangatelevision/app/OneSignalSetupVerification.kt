// onesignal:managed v1
// Debug-only verification helper. Safe to keep; never runs in release builds.
// Called from MainActivity.onCreate(). It requests permission only in debug
// builds and logs the first real (non-local) push subscription ID.
package com.tarangatelevision.app

import android.content.Context
import android.content.pm.ApplicationInfo
import android.util.Log
import com.onesignal.OneSignal
import com.onesignal.user.subscriptions.IPushSubscriptionObserver
import com.onesignal.user.subscriptions.PushSubscriptionChangedState
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object OneSignalSetupVerification {
    private val installed = AtomicBoolean(false)
    private val logged = AtomicBoolean(false)
    private lateinit var appContext: Context

    fun installIfDebug(context: Context) {
        val debug = (context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
        if (!debug || !installed.compareAndSet(false, true)) return
        appContext = context.applicationContext
        OneSignal.User.pushSubscription.addObserver(object : IPushSubscriptionObserver {
            override fun onPushSubscriptionChange(state: PushSubscriptionChangedState) {
                report(state.current.id)
            }
        })
        report(OneSignal.User.pushSubscription.id)
        CoroutineScope(Dispatchers.Main).launch {
            OneSignal.Notifications.requestPermission(false)
        }
    }

    private fun report(id: String) {
        if (id.isBlank() || id.startsWith("local-") || !logged.compareAndSet(false, true)) return
        Log.i("OneSignalVerify", "Push subscription registered: $id")
    }
}
