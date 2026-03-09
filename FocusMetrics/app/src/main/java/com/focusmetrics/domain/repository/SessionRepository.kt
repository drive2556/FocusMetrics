package com.focusmetrics.domain.repository

import com.focusmetrics.domain.model.Session
import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    fun getAll(): Flow<List<Session>>
    fun getByDateRange(fromMs: Long, toMs: Long): Flow<List<Session>>
    suspend fun getByDateRangeOnce(fromMs: Long, toMs: Long): List<Session>
    suspend fun insert(session: Session): Long
    suspend fun update(session: Session)
    suspend fun getById(id: Long): Session?
}
