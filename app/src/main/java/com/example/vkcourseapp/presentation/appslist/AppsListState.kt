package com.example.vkcourseapp.presentation.appslist

import com.example.vkcourseapp.domain.AppsItem

sealed interface AppsListState {
    data object Loading : AppsListState
    data class Content(val apps: List<AppsItem>) : AppsListState
    data class Error(val message: String) : AppsListState
}