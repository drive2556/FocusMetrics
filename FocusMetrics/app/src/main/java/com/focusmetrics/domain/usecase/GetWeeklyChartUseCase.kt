package com.focusmetrics.domain.usecase

import com.focusmetrics.domain.model.WeeklyData
import com.focusmetrics.domain.repository.AnalyticsRepository
import javax.inject.Inject

class GetWeeklyChartUseCase @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
) {
    suspend operator fun invoke(fromMs: Long, toMs: Long): List<WeeklyData> {
        val raw = analyticsRepository.getDayOfWeekStats(fromMs, toMs)
        // Fill all 7 days even if no data
        val map = raw.associate { it.dayOfWeek.toInt() to it }
        return (0..6).map { day ->
            val entry = map[day]
            WeeklyData(
                dayOfWeek = day,
                totalMinutes = entry?.totalMinutes ?: 0L,
                sessionCount = entry?.sessionCount ?: 0
            )
        }
    }
}
