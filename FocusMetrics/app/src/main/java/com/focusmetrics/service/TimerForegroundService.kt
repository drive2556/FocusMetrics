package com.focusmetrics.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import com.focusmetrics.MainActivity
import com.focusmetrics.R
import com.focusmetrics.domain.model.Session
import com.focusmetrics.domain.model.TimerPhase
import com.focusmetrics.domain.model.TimerState
import com.focusmetrics.domain.usecase.SaveSessionUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class TimerForegroundService : Service() {

    @Inject lateinit var saveSessionUseCase: SaveSessionUseCase

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var tickJob: Job? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private val notificationManager by lazy { getSystemService(NotificationManager::class.java) }

    companion object {
        const val CHANNEL_ID = "timer_channel"
        const val NOTIFICATION_ID = 1001

        const val ACTION_START = "ACTION_START"
        const val ACTION_PAUSE = "ACTION_PAUSE"
        const val ACTION_RESUME = "ACTION_RESUME"
        const val ACTION_STOP = "ACTION_STOP"
        const val ACTION_SKIP_BREAK = "ACTION_SKIP_BREAK"

        const val EXTRA_PLANNED_MS = "EXTRA_PLANNED_MS"
        const val EXTRA_BREAK_MS = "EXTRA_BREAK_MS"
        const val EXTRA_CATEGORY_ID = "EXTRA_CATEGORY_ID"
        const val EXTRA_CATEGORY_NAME = "EXTRA_CATEGORY_NAME"
        const val EXTRA_PRESET_ID = "EXTRA_PRESET_ID"

        private val _timerState = MutableStateFlow(TimerState())
        val timerState: StateFlow<TimerState> = _timerState.asStateFlow()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> handleStart(intent)
            ACTION_PAUSE -> handlePause()
            ACTION_RESUME -> handleResume()
            ACTION_STOP -> handleStop(saveSession = true)
            ACTION_SKIP_BREAK -> handleSkipBreak()
        }
        return START_STICKY
    }

    private fun handleStart(intent: Intent) {
        val plannedMs = intent.getLongExtra(EXTRA_PLANNED_MS, 25 * 60 * 1000L)
        val breakMs = intent.getLongExtra(EXTRA_BREAK_MS, 5 * 60 * 1000L)
        val categoryId = if (intent.hasExtra(EXTRA_CATEGORY_ID))
            intent.getLongExtra(EXTRA_CATEGORY_ID, -1).takeIf { it >= 0 } else null
        val categoryName = intent.getStringExtra(EXTRA_CATEGORY_NAME)
        val presetId = if (intent.hasExtra(EXTRA_PRESET_ID))
            intent.getLongExtra(EXTRA_PRESET_ID, -1).takeIf { it >= 0 } else null

        _timerState.value = TimerState(
            phase = TimerPhase.RUNNING,
            plannedDurationMs = plannedMs,
            remainingMs = plannedMs,
            elapsedMs = 0L,
            breakDurationMs = breakMs,
            categoryId = categoryId,
            categoryName = categoryName,
            presetId = presetId,
            startTimeMs = System.currentTimeMillis()
        )

        acquireWakeLock()
        startForeground(NOTIFICATION_ID, buildNotification())
        startTick()
    }

    private fun handlePause() {
        tickJob?.cancel()
        val state = _timerState.value
        _timerState.value = state.copy(
            phase = when (state.phase) {
                TimerPhase.RUNNING, TimerPhase.OVERTIME -> TimerPhase.PAUSED
                TimerPhase.BREAK_RUNNING -> TimerPhase.BREAK_PAUSED
                else -> state.phase
            }
        )
        releaseWakeLock()
        notificationManager.notify(NOTIFICATION_ID, buildNotification())
    }

    private fun handleResume() {
        val state = _timerState.value
        _timerState.value = state.copy(
            phase = when (state.phase) {
                TimerPhase.PAUSED -> if (state.remainingMs <= 0) TimerPhase.OVERTIME else TimerPhase.RUNNING
                TimerPhase.BREAK_PAUSED -> TimerPhase.BREAK_RUNNING
                else -> state.phase
            }
        )
        acquireWakeLock()
        startTick()
    }

    private fun handleStop(saveSession: Boolean) {
        tickJob?.cancel()
        val state = _timerState.value

        if (saveSession && state.startTimeMs > 0) {
            val actualMs = state.elapsedMs
            scope.launch {
                val dateDay = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(state.startTimeMs))
                saveSessionUseCase(
                    Session(
                        categoryId = state.categoryId,
                        categoryName = state.categoryName,
                        categoryColorHex = null,
                        presetId = state.presetId,
                        startTime = state.startTimeMs,
                        endTime = System.currentTimeMillis(),
                        plannedDurationMs = state.plannedDurationMs,
                        actualDurationMs = actualMs,
                        isCompleted = state.phase == TimerPhase.BREAK_RUNNING ||
                                state.phase == TimerPhase.BREAK_PAUSED ||
                                state.overtimeMs > 0,
                        dateDay = dateDay
                    )
                )
            }
        }

        _timerState.value = TimerState()
        releaseWakeLock()
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun handleSkipBreak() {
        tickJob?.cancel()
        _timerState.value = TimerState()
        releaseWakeLock()
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun startTick() {
        tickJob?.cancel()
        tickJob = scope.launch {
            while (true) {
                delay(1000L)
                val state = _timerState.value
                val newState = when (state.phase) {
                    TimerPhase.RUNNING -> {
                        val newRemaining = state.remainingMs - 1000L
                        if (newRemaining <= 0) {
                            // Transition to overtime
                            state.copy(phase = TimerPhase.OVERTIME, remainingMs = 0, elapsedMs = state.elapsedMs + 1000L, overtimeMs = 0L)
                        } else {
                            state.copy(remainingMs = newRemaining, elapsedMs = state.elapsedMs + 1000L)
                        }
                    }
                    TimerPhase.OVERTIME -> {
                        state.copy(overtimeMs = state.overtimeMs + 1000L, elapsedMs = state.elapsedMs + 1000L)
                    }
                    TimerPhase.BREAK_RUNNING -> {
                        val newBreakRemaining = state.breakRemainingMs - 1000L
                        if (newBreakRemaining <= 0) {
                            // Break done — reset
                            _timerState.value = TimerState()
                            releaseWakeLock()
                            stopForeground(STOP_FOREGROUND_REMOVE)
                            stopSelf()
                            break
                        } else {
                            state.copy(breakRemainingMs = newBreakRemaining)
                        }
                    }
                    else -> state
                }
                _timerState.value = newState
                notificationManager.notify(NOTIFICATION_ID, buildNotification())
            }
        }
    }

    private fun buildNotification() = run {
        val state = _timerState.value

        val contentText = when (state.phase) {
            TimerPhase.RUNNING, TimerPhase.PAUSED -> formatMs(state.remainingMs) + " remaining"
            TimerPhase.OVERTIME -> "+" + formatMs(state.overtimeMs) + " overtime"
            TimerPhase.BREAK_RUNNING, TimerPhase.BREAK_PAUSED -> formatMs(state.breakRemainingMs) + " break"
            TimerPhase.IDLE -> ""
        }

        val contentTitle = when (state.phase) {
            TimerPhase.OVERTIME -> getString(R.string.notification_overtime)
            TimerPhase.BREAK_RUNNING, TimerPhase.BREAK_PAUSED -> getString(R.string.notification_break_running)
            else -> getString(R.string.notification_timer_running)
        }

        val openIntent = PendingIntent.getActivity(
            this, 0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(contentTitle)
            .setContentText(contentText + if (state.categoryName != null) " · ${state.categoryName}" else "")
            .setContentIntent(openIntent)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setShowWhen(false)

        // Action buttons
        when (state.phase) {
            TimerPhase.RUNNING, TimerPhase.OVERTIME, TimerPhase.BREAK_RUNNING -> {
                builder.addAction(0, getString(R.string.notification_action_pause), makePendingIntent(ACTION_PAUSE))
                builder.addAction(0, getString(R.string.notification_action_stop), makePendingIntent(ACTION_STOP))
            }
            TimerPhase.PAUSED, TimerPhase.BREAK_PAUSED -> {
                builder.addAction(0, getString(R.string.notification_action_resume), makePendingIntent(ACTION_RESUME))
                builder.addAction(0, getString(R.string.notification_action_stop), makePendingIntent(ACTION_STOP))
            }
            else -> {}
        }

        builder.build()
    }

    private fun makePendingIntent(action: String): PendingIntent {
        val intent = Intent(this, TimerForegroundService::class.java).apply { this.action = action }
        return PendingIntent.getService(this, action.hashCode(), intent, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
    }

    private fun formatMs(ms: Long): String {
        val totalSec = ms / 1000
        val min = totalSec / 60
        val sec = totalSec % 60
        return "%02d:%02d".format(min, sec)
    }

    private fun acquireWakeLock() {
        if (wakeLock?.isHeld == true) return
        val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
        wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "FocusMetrics:TimerWakeLock").also {
            it.acquire(4 * 60 * 60 * 1000L) // max 4 hours
        }
    }

    private fun releaseWakeLock() {
        if (wakeLock?.isHeld == true) {
            wakeLock?.release()
        }
        wakeLock = null
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            getString(R.string.notification_channel_timer),
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = getString(R.string.notification_channel_timer_desc)
            setShowBadge(false)
        }
        notificationManager.createNotificationChannel(channel)
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        handleStop(saveSession = true)
        super.onTaskRemoved(rootIntent)
    }

    override fun onDestroy() {
        tickJob?.cancel()
        releaseWakeLock()
        super.onDestroy()
    }
}
