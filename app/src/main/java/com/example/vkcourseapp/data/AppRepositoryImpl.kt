package com.example.vkcourseapp.data

import com.example.vkcourseapp.domain.AppRepository
import com.example.vkcourseapp.domain.AppDetails
import com.example.vkcourseapp.domain.AppsItem

class AppRepositoryImpl: AppRepository {
    private val appApi = AppApi()

    override suspend fun getAppDetails(): AppDetails {
        return appApi.getAppDetails().toDomain()
    }

    override suspend fun getAppsList(): List<AppsItem> {
        return appApi.getAppsList().toDomain()
    }
}