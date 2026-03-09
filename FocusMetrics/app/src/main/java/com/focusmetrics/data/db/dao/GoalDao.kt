package com.focusmetrics.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.focusmetrics.data.db.entity.GoalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GoalDao {

    @Query("SELECT * FROM goals WHERE date_day = :dateDay")
    fun getForDate(dateDay: String): Flow<GoalEntity?>

    @Query("SELECT * FROM goals WHERE date_day = :dateDay")
    suspend fun getForDateOnce(dateDay: String): GoalEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(goal: GoalEntity)

    @Query("UPDATE goals SET achieved_minutes = :minutes WHERE date_day = :dateDay")
    suspend fun updateAchievedMinutes(dateDay: String, minutes: Int)

    @Query("SELECT * FROM goals WHERE date_day >= :fromDay ORDER BY date_day DESC")
    suspend fun getFromDate(fromDay: String): List<GoalEntity>
}
