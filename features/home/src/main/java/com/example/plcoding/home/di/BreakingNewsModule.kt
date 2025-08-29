package com.example.plcoding.home.di

import com.example.plcoding.home.data.model.BreakingNewsApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object BreakingNewsModule {

    @Provides
    @Singleton
    fun providesBreakingNewsApi(retrofit: Retrofit): BreakingNewsApiService {
        return retrofit.create(BreakingNewsApiService::class.java)
    }
}