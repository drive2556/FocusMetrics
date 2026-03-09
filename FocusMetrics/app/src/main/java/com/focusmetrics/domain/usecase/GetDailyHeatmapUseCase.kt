package com.focusmetrics.domain.usecase

import com.focusmetrics.domain.model.HeatmapDay
import com.focusmetrics.domain.repository.AnalyticsRepository
import javax.inject.Inject

class GetDailyHeatmapUseCase @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
) {
    suspend operator fun invoke(fromDay: String, toDay: String): List<HeatmapDay> {
        val daily = analyticsRepository.getDailyMinutes(fromDay, toDay)
        val maxMinutes = daily.maxOfOrNull { it.totalMinutes } ?: 1L

        return daily.map { day ->
            val intensity = when {
                day.totalMinutes == 0L -> 0
                day.totalMinutes < maxMinutes * 0.25 -> 1
                day.totalMinutes < maxMinutes * 0.50 -> 2
                day.totalMinutes < maxMinutes * 0.75 -> 3
                else -> 4
            }
            HeatmapDay(
                dateDay = day.dateDay,
                totalMinutes = day.totalMinutes,
                intensity = intensity
            )
        }
    }
}
