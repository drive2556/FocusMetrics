package com.focusmetrics.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Receives BOOT_COMPLETED. Currently a no-op placeholder.
 * Can be extended to reschedule reminders or check ongoing sessions.
 */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // No active timer to restore — service is not persistent across reboots
        }
    }
}
