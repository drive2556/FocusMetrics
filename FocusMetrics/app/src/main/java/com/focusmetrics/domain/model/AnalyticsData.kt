package com.focusmetrics.domain.model

data class AnalyticsData(
    val totalMinutes: Long = 0,
    val sessionsCompleted: Int = 0,
    val totalSessions: Int = 0,
    val avgSessionMinutes: Double = 0.0,
    val completionRate: Float = 0f,
    val hourlyMinutes: List<HourlyData> = emptyList(),
    val weeklyMinutes: List<WeeklyData> = emptyList(),
    val categoryBreakdown: List<CategoryData> = emptyList(),
    val dropOffData: List<DropOffData> = emptyList(),
    val heatmapData: List<HeatmapDay> = emptyList()
)

data class HourlyData(
    val hour: Int,           // 0-23
    val totalMinutes: Long,
    val sessionCount: Int
)

data class WeeklyData(
    val dayOfWeek: Int,      // 0=Sunday, 6=Saturday
    val totalMinutes: Long,
    val sessionCount: Int
)

data class CategoryData(
    val categoryName: String,
    val colorHex: String,
    val totalMinutes: Long,
    val sessionCount: Int,
    val fraction: Float = 0f
)

data class DropOffData(
    val plannedMinutes: Int,
    val completionRate: Float    // 0-1
)

data class HeatmapDay(
    val dateDay: String,         // yyyy-MM-dd
    val totalMinutes: Long,
    val intensity: Int           // 0-4
)
