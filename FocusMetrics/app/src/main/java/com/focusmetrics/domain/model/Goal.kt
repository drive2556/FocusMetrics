package com.focusmetrics.domain.model

data class Goal(
    val dateDay: String,
    val targetMinutes: Int,
    val achievedMinutes: Int = 0
) {
    val progressFraction: Float
        get() = if (targetMinutes <= 0) 0f else (achievedMinutes.toFloat() / targetMinutes).coerceIn(0f, 1f)

    val isAchieved: Boolean
        get() = achievedMinutes >= targetMinutes
}
