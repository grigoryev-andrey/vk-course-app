package com.example.vkcourseapp.data

import com.example.vkcourseapp.domain.AppRepository
import com.example.vkcourseapp.domain.AppDetails
import com.example.vkcourseapp.domain.AppsItem
import javax.inject.Inject

class AppRepositoryImpl @Inject constructor(
    private val appApi: AppApi,
): AppRepository {
    override suspend fun getAppDetails(id: String): AppDetails {
        return appApi.getAppDetails(id).toDomain()
    }

    override suspend fun getAppsList(): List<AppsItem> {
        return appApi.getAppsList().toDomain()
    }
}