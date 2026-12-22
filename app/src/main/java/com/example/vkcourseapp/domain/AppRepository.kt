package com.example.vkcourseapp.domain

interface AppRepository {
    suspend fun getAppDetails(): AppDetails
    suspend fun getAppsList(): List<AppsItem>
}