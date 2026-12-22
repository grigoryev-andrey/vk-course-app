package com.example.vkcourseapp.data

import retrofit2.http.GET
import retrofit2.http.Path

interface AppApi {
    @GET("catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): AppDetailsDto

    @GET("catalog")
    suspend fun getAppsList(): List<AppsItemDto>
}