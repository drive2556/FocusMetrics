package com.focusmetrics.data.repository

import com.focusmetrics.data.db.dao.SessionDao
import com.focusmetrics.domain.repository.AnalyticsRepository
import javax.inject.Inject

class AnalyticsRepositoryImpl @Inject constructor(
    private val sessionDao: SessionDao
) : AnalyticsRepository {

    override suspend fun getHourlyStats(fromMs: Long, toMs: Long): List<SessionDao.HourlyStats> =
        sessionDao.getGroupedByHour(fromMs, toMs)

    override suspend fun getDayOfWeekStats(fromMs: Long, toMs: Long): List<SessionDao.DayOfWeekStats> =
        sessionDao.getGroupedByDayOfWeek(fromMs, toMs)

    override suspend fun getCategoryStats(fromMs: Long, toMs: Long): List<SessionDao.CategoryStats> =
        sessionDao.getGroupedByCategory(fromMs, toMs)

    override suspend fun getCompletionStats(fromMs: Long, toMs: Long): SessionDao.CompletionStats? =
        sessionDao.getCompletionStats(fromMs, toMs)

    override suspend fun getDailyMinutes(fromDay: String, toDay: String): List<SessionDao.DailyMinutes> =
        sessionDao.getDailyMinutes(fromDay, toDay)

    override suspend fun getDailySessionCounts(fromDay: String): List<SessionDao.DailySessionCount> =
        sessionDao.getDailySessionCounts(fromDay)

    override suspend fun getDropOffByDuration(fromMs: Long, toMs: Long): List<SessionDao.DropOffStats> =
        sessionDao.getDropOffByDuration(fromMs, toMs)
}
