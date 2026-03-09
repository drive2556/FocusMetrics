package com.focusmetrics.data.repository

import com.focusmetrics.data.db.dao.PresetDao
import com.focusmetrics.data.db.entity.PresetEntity
import com.focusmetrics.domain.model.Preset
import com.focusmetrics.domain.repository.PresetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PresetRepositoryImpl @Inject constructor(
    private val presetDao: PresetDao
) : PresetRepository {

    override fun getAll(): Flow<List<Preset>> =
        presetDao.getAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun getAllOnce(): List<Preset> =
        presetDao.getAllOnce().map { it.toDomain() }

    override suspend fun insert(preset: Preset): Long =
        presetDao.insert(preset.toEntity())

    override suspend fun update(preset: Preset) =
        presetDao.update(preset.toEntity())

    override suspend fun delete(preset: Preset) =
        presetDao.delete(preset.toEntity())

    override suspend fun deleteById(id: Long) =
        presetDao.deleteById(id)

    private fun PresetEntity.toDomain() = Preset(
        id = id, name = name, durationMs = durationMs,
        breakDurationMs = breakDurationMs, isDefault = isDefault, sortOrder = sortOrder
    )

    private fun Preset.toEntity() = PresetEntity(
        id = id, name = name, durationMs = durationMs,
        breakDurationMs = breakDurationMs, isDefault = isDefault, sortOrder = sortOrder
    )
}
