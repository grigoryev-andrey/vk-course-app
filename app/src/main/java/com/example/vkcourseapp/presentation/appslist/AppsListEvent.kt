package com.example.vkcourseapp.presentation.appslist

sealed interface AppsListEvent {
    data class ShowSnackbar(val message: String) : AppsListEvent
}