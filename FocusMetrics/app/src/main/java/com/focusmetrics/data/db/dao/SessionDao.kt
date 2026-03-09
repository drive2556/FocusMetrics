package com.focusmetrics.data.db.dao

import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.focusmetrics.data.db.entity.SessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: SessionEntity): Long

    @Update
    suspend fun update(session: SessionEntity)

    @Query("SELECT * FROM sessions WHERE id = :id")
    suspend fun getById(id: Long): SessionEntity?

    @Query("SELECT * FROM sessions ORDER BY start_time DESC")
    fun getAll(): Flow<List<SessionEntity>>

    @Query("SELECT * FROM sessions WHERE start_time >= :fromMs AND start_time < :toMs ORDER BY start_time DESC")
    fun getByDateRange(fromMs: Long, toMs: Long): Flow<List<SessionEntity>>

    @Query("SELECT * FROM sessions WHERE start_time >= :fromMs AND start_time < :toMs ORDER BY start_time DESC")
    suspend fun getByDateRangeOnce(fromMs: Long, toMs: Long): List<SessionEntity>

    @Query("""
        SELECT strftime('%H', datetime(start_time / 1000, 'unixepoch', 'localtime')) AS hour,
               SUM(actual_duration_ms) / 60000 AS totalMinutes,
               COUNT(*) AS sessionCount
        FROM sessions
        WHERE start_time >= :fromMs AND start_time < :toMs
        GROUP BY hour
        ORDER BY hour
    """)
    suspend fun getGroupedByHour(fromMs: Long, toMs: Long): List<HourlyStats>

    @Query("""
        SELECT strftime('%w', datetime(start_time / 1000, 'unixepoch', 'localtime')) AS dayOfWeek,
               SUM(actual_duration_ms) / 60000 AS totalMinutes,
               COUNT(*) AS sessionCount
        FROM sessions
        WHERE start_time >= :fromMs AND start_time < :toMs
        GROUP BY dayOfWeek
        ORDER BY dayOfWeek
    """)
    suspend fun getGroupedByDayOfWeek(fromMs: Long, toMs: Long): List<DayOfWeekStats>

    @Query("""
        SELECT c.name AS categoryName, c.color_hex AS colorHex,
               SUM(s.actual_duration_ms) / 60000 AS totalMinutes,
               COUNT(*) AS sessionCount
        FROM sessions s
        LEFT JOIN categories c ON s.category_id = c.id
        WHERE s.start_time >= :fromMs AND s.start_time < :toMs
        GROUP BY s.category_id
        ORDER BY totalMinutes DESC
    """)
    suspend fun getGroupedByCategory(fromMs: Long, toMs: Long): List<CategoryStats>

    @Query("""
        SELECT COUNT(*) AS totalSessions,
               SUM(CASE WHEN is_completed = 1 THEN 1 ELSE 0 END) AS completedSessions,
               AVG(actual_duration_ms) / 60000.0 AS avgMinutes,
               SUM(actual_duration_ms) / 60000 AS totalMinutes
        FROM sessions
        WHERE start_time >= :fromMs AND start_time < :toMs
    """)
    suspend fun getCompletionStats(fromMs: Long, toMs: Long): CompletionStats?

    @Query("""
        SELECT date_day, SUM(actual_duration_ms) / 60000 AS totalMinutes
        FROM sessions
        WHERE date_day >= :fromDay AND date_day <= :toDay
        GROUP BY date_day
        ORDER BY date_day
    """)
    suspend fun getDailyMinutes(fromDay: String, toDay: String): List<DailyMinutes>

    @Query("""
        SELECT date_day, COUNT(*) AS sessionCount
        FROM sessions
        WHERE date_day >= :fromDay
        GROUP BY date_day
        ORDER BY date_day DESC
    """)
    suspend fun getDailySessionCounts(fromDay: String): List<DailySessionCount>

    @Query("""
        SELECT AVG(CAST(actual_duration_ms AS REAL) / planned_duration_ms) AS dropOffRate,
               planned_duration_ms / 60000 AS plannedMinutes
        FROM sessions
        WHERE start_time >= :fromMs AND start_time < :toMs
          AND is_completed = 0
        GROUP BY planned_duration_ms / 60000
        ORDER BY plannedMinutes
    """)
    suspend fun getDropOffByDuration(fromMs: Long, toMs: Long): List<DropOffStats>

    data class HourlyStats(val hour: String, val totalMinutes: Long, val sessionCount: Int)
    data class DayOfWeekStats(val dayOfWeek: String, val totalMinutes: Long, val sessionCount: Int)
    data class CategoryStats(val categoryName: String?, val colorHex: String?, val totalMinutes: Long, val sessionCount: Int)
    data class CompletionStats(val totalSessions: Int, val completedSessions: Int, val avgMinutes: Double, val totalMinutes: Long)
    data class DailyMinutes(
        @ColumnInfo(name = "date_day") val dateDay: String,
        val totalMinutes: Long
    )
    data class DailySessionCount(
        @ColumnInfo(name = "date_day") val dateDay: String,
        val sessionCount: Int
    )
    data class DropOffStats(val dropOffRate: Double, val plannedMinutes: Int)
}
