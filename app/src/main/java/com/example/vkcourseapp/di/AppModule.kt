package com.example.vkcourseapp.di

import com.example.vkcourseapp.data.AppApi
import com.example.vkcourseapp.data.AppRepositoryImpl
import com.example.vkcourseapp.domain.AppRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideAppApi(): AppApi {
        return AppApi()
    }

    @Provides
    @Singleton
    fun provideAppRepository(appApi: AppApi): AppRepository {
        return AppRepositoryImpl(appApi)
    }
}