package com.focusmetrics.domain.usecase

import com.focusmetrics.domain.model.CategoryData
import com.focusmetrics.domain.repository.AnalyticsRepository
import javax.inject.Inject

class GetCategoryBreakdownUseCase @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
) {
    suspend operator fun invoke(fromMs: Long, toMs: Long): List<CategoryData> {
        val raw = analyticsRepository.getCategoryStats(fromMs, toMs)
        val totalMinutes = raw.sumOf { it.totalMinutes }.coerceAtLeast(1L)
        return raw.map { stat ->
            CategoryData(
                categoryName = stat.categoryName ?: "Uncategorized",
                colorHex = stat.colorHex ?: "#9E9E9E",
                totalMinutes = stat.totalMinutes,
                sessionCount = stat.sessionCount,
                fraction = stat.totalMinutes.toFloat() / totalMinutes
            )
        }
    }
}
