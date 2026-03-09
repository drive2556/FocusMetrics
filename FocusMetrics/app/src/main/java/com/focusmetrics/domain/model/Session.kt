package com.focusmetrics.domain.model

data class Session(
    val id: Long = 0,
    val categoryId: Long?,
    val categoryName: String?,
    val categoryColorHex: String?,
    val presetId: Long?,
    val startTime: Long,
    val endTime: Long?,
    val plannedDurationMs: Long,
    val actualDurationMs: Long,
    val isCompleted: Boolean,
    val dateDay: String,
    val notes: String = ""
)
