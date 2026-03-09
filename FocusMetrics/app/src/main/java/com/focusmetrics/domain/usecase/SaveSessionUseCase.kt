package com.focusmetrics.domain.usecase

import com.focusmetrics.domain.model.Session
import com.focusmetrics.domain.repository.GoalRepository
import com.focusmetrics.domain.repository.SessionRepository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

class SaveSessionUseCase @Inject constructor(
    private val sessionRepository: SessionRepository,
    private val goalRepository: GoalRepository
) {
    suspend operator fun invoke(session: Session): Long {
        val id = sessionRepository.insert(session)
        // Update today's goal achieved minutes
        val todayMinutes = sessionRepository
            .getByDateRangeOnce(
                startOfDay(session.dateDay),
                endOfDay(session.dateDay)
            )
            .sumOf { it.actualDurationMs } / 60000
        goalRepository.updateAchievedMinutes(session.dateDay, todayMinutes.toInt())
        return id
    }

    private fun startOfDay(dateDay: String): Long {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.parse(dateDay)?.time ?: 0L
    }

    private fun endOfDay(dateDay: String): Long {
        return startOfDay(dateDay) + 86_400_000L
    }
}
