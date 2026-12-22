package com.example.vkcourseapp.domain

interface AppRepository {
    suspend fun getAppDetails(id: String): AppDetails
    suspend fun getAppsList(): List<AppsItem>
}