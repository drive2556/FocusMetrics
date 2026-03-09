package com.focusmetrics.domain.usecase

import com.focusmetrics.domain.model.DropOffData
import com.focusmetrics.domain.repository.AnalyticsRepository
import javax.inject.Inject

class GetDropOffRateUseCase @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
) {
    suspend operator fun invoke(fromMs: Long, toMs: Long): List<DropOffData> {
        val raw = analyticsRepository.getDropOffByDuration(fromMs, toMs)
        return raw.map { stat ->
            DropOffData(
                plannedMinutes = stat.plannedMinutes,
                completionRate = (1.0 - stat.dropOffRate).toFloat().coerceIn(0f, 1f)
            )
        }
    }
}
