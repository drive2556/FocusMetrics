package com.focusmetrics.domain.model

data class Category(
    val id: Long = 0,
    val name: String,
    val colorHex: String,
    val isDefault: Boolean = false,
    val sortOrder: Int = 0
)
