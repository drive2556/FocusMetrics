package com.focusmetrics.domain.model

data class Preset(
    val id: Long = 0,
    val name: String,
    val durationMs: Long,
    val breakDurationMs: Long,
    val isDefault: Boolean = false,
    val sortOrder: Int = 0
)
