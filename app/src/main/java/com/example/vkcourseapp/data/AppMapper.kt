package com.example.vkcourseapp.data

import com.example.vkcourseapp.domain.AppDetails
import com.example.vkcourseapp.domain.AppsItem

fun AppDetailsDto.toDomain(): AppDetails = AppDetails(
    id = this.id,
    name = this.name,
    developer = this.developer,
    category = this.category,
    ageRating = this.ageRating,
    size = this.size.toFloat(),
    iconUrl = this.icon,
    screenshotUrlList = this.screenshotUrlList,
    description = this.description,
)

fun AppsItemDto.toDomain(): AppsItem = AppsItem(
    id = this.id,
    name = this.name,
    iconUrl = this.iconUrl,
    description = this.description,
    category = this.category
)

fun List<AppsItemDto>.toDomain(): List<AppsItem> = this.map { it.toDomain() }