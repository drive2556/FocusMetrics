package com.focusmetrics.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "sessions",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["category_id"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index("category_id"),
        Index("start_time"),
        Index("date_day")
    ]
)
data class SessionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "category_id")
    val categoryId: Long?,

    @ColumnInfo(name = "preset_id")
    val presetId: Long?,

    @ColumnInfo(name = "start_time")
    val startTime: Long,       // epoch millis

    @ColumnInfo(name = "end_time")
    val endTime: Long?,        // epoch millis, null if in-progress

    @ColumnInfo(name = "planned_duration_ms")
    val plannedDurationMs: Long,

    @ColumnInfo(name = "actual_duration_ms")
    val actualDurationMs: Long,

    @ColumnInfo(name = "is_completed")
    val isCompleted: Boolean,

    @ColumnInfo(name = "date_day")
    val dateDay: String,       // yyyy-MM-dd for grouping

    @ColumnInfo(name = "notes")
    val notes: String = ""
)
