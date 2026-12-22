package com.example.vkcourseapp.data

import kotlinx.serialization.Serializable

@Serializable
data class AppsItemDto(
    val id: String,
    val name: String,
    val iconUrl: String,
    val description: String,
    val category: String
)