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

/** Debug-only push verification. Failure here must not crash the TV app. */
object OneSignalSetupVerification {
    private val installed = AtomicBoolean(false)
    private val logged = AtomicBoolean(false)

    fun installIfDebug(context: Context) {
        val debug = (context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
        if (!debug || !OneSignalManager.isInitialized() ||
            !installed.compareAndSet(false, true)
        ) return

        try {
            OneSignal.User.pushSubscription.addObserver(
                object : IPushSubscriptionObserver {
                    override fun onPushSubscriptionChange(state: PushSubscriptionChangedState) {
                        report(state.current.id)
                    }
                }
            )
            report(OneSignal.User.pushSubscription.id)
            CoroutineScope(Dispatchers.Main).launch {
                try {
                    OneSignal.Notifications.requestPermission(false)
                } catch (error: Exception) {
                    Log.e("TarongoTV", "Notification permission request failed", error)
                }
            }
        } catch (error: Exception) {
            Log.e("TarongoTV", "Debug push verification failed; app will continue", error)
            installed.set(false)
        }
    }

    private fun report(id: String) {
        if (id.isBlank() || id.startsWith("local-") || !logged.compareAndSet(false, true)) return
        Log.i("OneSignalVerify", "Push subscription registered: $id")
    }
}
