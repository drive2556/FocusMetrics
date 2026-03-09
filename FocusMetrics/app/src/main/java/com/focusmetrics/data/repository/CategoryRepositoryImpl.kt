package com.focusmetrics.data.repository

import com.focusmetrics.data.db.dao.CategoryDao
import com.focusmetrics.data.db.entity.CategoryEntity
import com.focusmetrics.domain.model.Category
import com.focusmetrics.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {

    override fun getAll(): Flow<List<Category>> =
        categoryDao.getAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun getAllOnce(): List<Category> =
        categoryDao.getAllOnce().map { it.toDomain() }

    override suspend fun insert(category: Category): Long =
        categoryDao.insert(category.toEntity())

    override suspend fun update(category: Category) =
        categoryDao.update(category.toEntity())

    override suspend fun delete(category: Category) =
        categoryDao.delete(category.toEntity())

    override suspend fun deleteById(id: Long) =
        categoryDao.deleteById(id)

    private fun CategoryEntity.toDomain() = Category(
        id = id, name = name, colorHex = colorHex, isDefault = isDefault, sortOrder = sortOrder
    )

    private fun Category.toEntity() = CategoryEntity(
        id = id, name = name, colorHex = colorHex, isDefault = isDefault, sortOrder = sortOrder
    )
}
