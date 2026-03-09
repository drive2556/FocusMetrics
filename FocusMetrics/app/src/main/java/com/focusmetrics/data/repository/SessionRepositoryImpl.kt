package com.focusmetrics.data.repository

import com.focusmetrics.data.db.dao.CategoryDao
import com.focusmetrics.data.db.dao.SessionDao
import com.focusmetrics.data.db.entity.SessionEntity
import com.focusmetrics.domain.model.Session
import com.focusmetrics.domain.repository.SessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SessionRepositoryImpl @Inject constructor(
    private val sessionDao: SessionDao,
    private val categoryDao: CategoryDao
) : SessionRepository {

    override fun getAll(): Flow<List<Session>> =
        sessionDao.getAll().map { entities -> entities.map { it.toDomain() } }

    override fun getByDateRange(fromMs: Long, toMs: Long): Flow<List<Session>> =
        sessionDao.getByDateRange(fromMs, toMs).map { entities -> entities.map { it.toDomain() } }

    override suspend fun getByDateRangeOnce(fromMs: Long, toMs: Long): List<Session> =
        sessionDao.getByDateRangeOnce(fromMs, toMs).map { it.toDomain() }

    override suspend fun insert(session: Session): Long =
        sessionDao.insert(session.toEntity())

    override suspend fun update(session: Session) =
        sessionDao.update(session.toEntity())

    override suspend fun getById(id: Long): Session? =
        sessionDao.getById(id)?.toDomain()

    private suspend fun SessionEntity.toDomain(): Session {
        val category = categoryId?.let { categoryDao.getById(it) }
        return Session(
            id = id,
            categoryId = categoryId,
            categoryName = category?.name,
            categoryColorHex = category?.colorHex,
            presetId = presetId,
            startTime = startTime,
            endTime = endTime,
            plannedDurationMs = plannedDurationMs,
            actualDurationMs = actualDurationMs,
            isCompleted = isCompleted,
            dateDay = dateDay,
            notes = notes
        )
    }

    private fun Session.toEntity(): SessionEntity = SessionEntity(
        id = id,
        categoryId = categoryId,
        presetId = presetId,
        startTime = startTime,
        endTime = endTime,
        plannedDurationMs = plannedDurationMs,
        actualDurationMs = actualDurationMs,
        isCompleted = isCompleted,
        dateDay = dateDay,
        notes = notes
    )
}
