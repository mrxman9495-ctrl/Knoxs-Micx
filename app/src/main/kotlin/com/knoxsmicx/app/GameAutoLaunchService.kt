package com.knoxsmicx.app

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.content.Intent
import android.provider.Settings
import android.widget.Toast

/**
 * Opt-in foreground game watcher. Android requires the user to enable this service in Accessibility.
 * It auto-starts the existing mixer only for the selected game and only if the user enabled the switch.
 */
class GameAutoLaunchService : AccessibilityService() {
    @Volatile private var autoStarted = false
    @Volatile private var starting = false
    @Volatile private var foregroundPackage = ""

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (!Prefs.autoLaunch(this) || event == null) return
        val pkg = event.packageName?.toString() ?: return
        foregroundPackage = pkg
        val target = Prefs.target(this)

        if (pkg == target) {
            if (!Prefs.overlay(this) || !Settings.canDrawOverlays(this)) return
            if (Engine.live) {
                runCatching { startForegroundService(Intent(this, BoardService::class.java)) }
                return
            }
            if (starting || autoStarted || Engine.shizukuState() != Engine.ShizukuState.READY) return
            starting = true
            Engine.start(
                this,
                target,
                Prefs.micGain(this) / 100f,
                Prefs.memeGain(this) / 100f,
                Prefs.echoCancel(this)
            ) { err ->
                starting = false
                if (err == null && Prefs.autoLaunch(this) && foregroundPackage == target) {
                    autoStarted = true
                    runCatching { startForegroundService(Intent(this, BoardService::class.java)) }
                } else if (err == null) {
                    Engine.stop(this)
                } else if (err != null) {
                    Toast.makeText(this, "Auto launch failed: $err. Open Knox MicX and check Shizuku.", Toast.LENGTH_LONG).show()
                }
            }
        } else if (autoStarted && event.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            // Only stop a session this accessibility service started; don't interrupt a manual session.
            autoStarted = false
            Engine.stop(this)
            runCatching { stopService(Intent(this, BoardService::class.java)) }
        }
    }

    override fun onInterrupt() {}

    override fun onServiceConnected() {
        super.onServiceConnected()
    }

    override fun onDestroy() {
        if (autoStarted) {
            autoStarted = false
            Engine.stop(this)
            runCatching { stopService(Intent(this, BoardService::class.java)) }
        }
        super.onDestroy()
    }
}