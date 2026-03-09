package com.focusmetrics.domain.repository

import com.focusmetrics.data.db.dao.SessionDao

interface AnalyticsRepository {
    suspend fun getHourlyStats(fromMs: Long, toMs: Long): List<SessionDao.HourlyStats>
    suspend fun getDayOfWeekStats(fromMs: Long, toMs: Long): List<SessionDao.DayOfWeekStats>
    suspend fun getCategoryStats(fromMs: Long, toMs: Long): List<SessionDao.CategoryStats>
    suspend fun getCompletionStats(fromMs: Long, toMs: Long): SessionDao.CompletionStats?
    suspend fun getDailyMinutes(fromDay: String, toDay: String): List<SessionDao.DailyMinutes>
    suspend fun getDailySessionCounts(fromDay: String): List<SessionDao.DailySessionCount>
    suspend fun getDropOffByDuration(fromMs: Long, toMs: Long): List<SessionDao.DropOffStats>
}
