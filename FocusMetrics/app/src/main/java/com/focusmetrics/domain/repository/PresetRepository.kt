package com.focusmetrics.domain.repository

import com.focusmetrics.domain.model.Preset
import kotlinx.coroutines.flow.Flow

interface PresetRepository {
    fun getAll(): Flow<List<Preset>>
    suspend fun getAllOnce(): List<Preset>
    suspend fun insert(preset: Preset): Long
    suspend fun update(preset: Preset)
    suspend fun delete(preset: Preset)
    suspend fun deleteById(id: Long)
}
