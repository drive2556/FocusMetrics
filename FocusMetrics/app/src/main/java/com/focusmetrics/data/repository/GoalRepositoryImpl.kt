package com.focusmetrics.data.repository

import com.focusmetrics.data.db.dao.GoalDao
import com.focusmetrics.data.db.entity.GoalEntity
import com.focusmetrics.domain.model.Goal
import com.focusmetrics.domain.repository.GoalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GoalRepositoryImpl @Inject constructor(
    private val goalDao: GoalDao
) : GoalRepository {

    override fun getForDate(dateDay: String): Flow<Goal?> =
        goalDao.getForDate(dateDay).map { it?.toDomain() }

    override suspend fun getForDateOnce(dateDay: String): Goal? =
        goalDao.getForDateOnce(dateDay)?.toDomain()

    override suspend fun upsert(goal: Goal) =
        goalDao.upsert(goal.toEntity())

    override suspend fun updateAchievedMinutes(dateDay: String, minutes: Int) =
        goalDao.updateAchievedMinutes(dateDay, minutes)

    override suspend fun getFromDate(fromDay: String): List<Goal> =
        goalDao.getFromDate(fromDay).map { it.toDomain() }

    private fun GoalEntity.toDomain() = Goal(
        dateDay = dateDay,
        targetMinutes = targetMinutes,
        achievedMinutes = achievedMinutes
    )

    private fun Goal.toEntity() = GoalEntity(
        dateDay = dateDay,
        targetMinutes = targetMinutes,
        achievedMinutes = achievedMinutes
    )
}
