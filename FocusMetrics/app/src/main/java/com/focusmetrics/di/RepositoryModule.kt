package com.focusmetrics.di

import com.focusmetrics.data.repository.AnalyticsRepositoryImpl
import com.focusmetrics.data.repository.CategoryRepositoryImpl
import com.focusmetrics.data.repository.GoalRepositoryImpl
import com.focusmetrics.data.repository.PresetRepositoryImpl
import com.focusmetrics.data.repository.SessionRepositoryImpl
import com.focusmetrics.domain.repository.AnalyticsRepository
import com.focusmetrics.domain.repository.CategoryRepository
import com.focusmetrics.domain.repository.GoalRepository
import com.focusmetrics.domain.repository.PresetRepository
import com.focusmetrics.domain.repository.SessionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSessionRepository(impl: SessionRepositoryImpl): SessionRepository

    @Binds
    @Singleton
    abstract fun bindAnalyticsRepository(impl: AnalyticsRepositoryImpl): AnalyticsRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindPresetRepository(impl: PresetRepositoryImpl): PresetRepository

    @Binds
    @Singleton
    abstract fun bindGoalRepository(impl: GoalRepositoryImpl): GoalRepository
}
