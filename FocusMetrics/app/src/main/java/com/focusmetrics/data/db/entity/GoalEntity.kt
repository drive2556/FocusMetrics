package com.focusmetrics.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "goals")
data class GoalEntity(
    @PrimaryKey
    @ColumnInfo(name = "date_day")
    val dateDay: String,        // yyyy-MM-dd

    @ColumnInfo(name = "target_minutes")
    val targetMinutes: Int,

    @ColumnInfo(name = "achieved_minutes")
    val achievedMinutes: Int = 0
)
