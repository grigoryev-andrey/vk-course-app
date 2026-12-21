package com.example.vkcourseapp.presentation.appslist

import com.example.vkcourseapp.AppDto

sealed interface AppsListState {
    data object Loading : AppsListState
    data class Content(val apps: List<AppDto>) : AppsListState
    data class Error(val message: String) : AppsListState
}