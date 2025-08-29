package com.example.plcoding.home.di

import com.example.plcoding.home.data.repository.BreakingNewsRepositoryImpl
import com.example.plcoding.home.domain.repository.BreakingNewsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindsRepository(
        repositoryImpl: BreakingNewsRepositoryImpl
    ): BreakingNewsRepository
}