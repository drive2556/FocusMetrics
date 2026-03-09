package com.focusmetrics.service

import android.content.Context
import android.content.Intent
import com.focusmetrics.domain.model.TimerState
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Hilt-injectable singleton that exposes the service's StateFlow and
 * sends Intents to control the TimerForegroundService.
 */
@Singleton
class TimerServiceRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    val timerState: StateFlow<TimerState> = TimerForegroundService.timerState

    fun startTimer(
        plannedMs: Long,
        breakMs: Long,
        categoryId: Long?,
        categoryName: String?,
        presetId: Long?
    ) {
        val intent = Intent(context, TimerForegroundService::class.java).apply {
            action = TimerForegroundService.ACTION_START
            putExtra(TimerForegroundService.EXTRA_PLANNED_MS, plannedMs)
            putExtra(TimerForegroundService.EXTRA_BREAK_MS, breakMs)
            categoryId?.let { putExtra(TimerForegroundService.EXTRA_CATEGORY_ID, it) }
            categoryName?.let { putExtra(TimerForegroundService.EXTRA_CATEGORY_NAME, it) }
            presetId?.let { putExtra(TimerForegroundService.EXTRA_PRESET_ID, it) }
        }
        context.startForegroundService(intent)
    }

    fun pauseTimer() = sendAction(TimerForegroundService.ACTION_PAUSE)
    fun resumeTimer() = sendAction(TimerForegroundService.ACTION_RESUME)
    fun stopTimer() = sendAction(TimerForegroundService.ACTION_STOP)
    fun skipBreak() = sendAction(TimerForegroundService.ACTION_SKIP_BREAK)

    private fun sendAction(action: String) {
        context.startService(Intent(context, TimerForegroundService::class.java).apply { this.action = action })
    }
}
