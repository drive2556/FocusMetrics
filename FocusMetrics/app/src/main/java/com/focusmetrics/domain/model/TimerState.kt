package com.focusmetrics.domain.model

enum class TimerPhase {
    IDLE,
    RUNNING,
    PAUSED,
    OVERTIME,
    BREAK_RUNNING,
    BREAK_PAUSED
}

data class TimerState(
    val phase: TimerPhase = TimerPhase.IDLE,
    val plannedDurationMs: Long = 0L,
    val remainingMs: Long = 0L,
    val elapsedMs: Long = 0L,
    val overtimeMs: Long = 0L,
    val breakRemainingMs: Long = 0L,
    val breakDurationMs: Long = 0L,
    val categoryId: Long? = null,
    val categoryName: String? = null,
    val presetId: Long? = null,
    val sessionId: Long? = null,
    val startTimeMs: Long = 0L
) {
    val isActive: Boolean
        get() = phase != TimerPhase.IDLE

    val displayMs: Long
        get() = when (phase) {
            TimerPhase.RUNNING, TimerPhase.PAUSED -> remainingMs
            TimerPhase.OVERTIME -> overtimeMs
            TimerPhase.BREAK_RUNNING, TimerPhase.BREAK_PAUSED -> breakRemainingMs
            TimerPhase.IDLE -> plannedDurationMs
        }

    val progressFraction: Float
        get() = when (phase) {
            TimerPhase.RUNNING, TimerPhase.PAUSED ->
                if (plannedDurationMs <= 0) 0f else (1f - remainingMs.toFloat() / plannedDurationMs).coerceIn(0f, 1f)
            TimerPhase.OVERTIME -> 1f
            TimerPhase.BREAK_RUNNING, TimerPhase.BREAK_PAUSED ->
                if (breakDurationMs <= 0) 0f else (1f - breakRemainingMs.toFloat() / breakDurationMs).coerceIn(0f, 1f)
            TimerPhase.IDLE -> 0f
        }
}
