package com.focusmetrics.domain.usecase

import com.focusmetrics.domain.repository.AnalyticsRepository
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

class GetStreakUseCase @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
) {
    data class StreakResult(
        val currentStreak: Int,
        val longestStreak: Int
    )

    suspend operator fun invoke(minMinutesPerDay: Int = 1): StreakResult {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val today = sdf.format(Calendar.getInstance().time)

        // Fetch all daily session counts from 365 days ago
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -365)
        val fromDay = sdf.format(cal.time)

        val counts = analyticsRepository.getDailyMinutes(fromDay, today)
        val activeDays = counts
            .filter { it.totalMinutes >= minMinutesPerDay }
            .map { it.dateDay }
            .toSortedSet()

        // Calculate current streak (backwards from today)
        var currentStreak = 0
        val checkCal = Calendar.getInstance()
        var checkDay = sdf.format(checkCal.time)

        while (activeDays.contains(checkDay)) {
            currentStreak++
            checkCal.add(Calendar.DAY_OF_YEAR, -1)
            checkDay = sdf.format(checkCal.time)
        }

        // Calculate longest streak
        var longestStreak = 0
        var streak = 0
        val allDays = activeDays.toList()

        for (i in allDays.indices) {
            if (i == 0) {
                streak = 1
            } else {
                val prev = sdf.parse(allDays[i - 1])!!
                val curr = sdf.parse(allDays[i])!!
                val diff = (curr.time - prev.time) / 86_400_000L
                streak = if (diff == 1L) streak + 1 else 1
            }
            longestStreak = maxOf(longestStreak, streak)
        }

        return StreakResult(
            currentStreak = currentStreak,
            longestStreak = longestStreak
        )
    }
}
