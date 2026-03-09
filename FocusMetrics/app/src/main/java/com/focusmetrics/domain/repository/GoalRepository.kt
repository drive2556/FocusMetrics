package com.focusmetrics.domain.repository

import com.focusmetrics.domain.model.Goal
import kotlinx.coroutines.flow.Flow

interface GoalRepository {
    fun getForDate(dateDay: String): Flow<Goal?>
    suspend fun getForDateOnce(dateDay: String): Goal?
    suspend fun upsert(goal: Goal)
    suspend fun updateAchievedMinutes(dateDay: String, minutes: Int)
    suspend fun getFromDate(fromDay: String): List<Goal>
}
