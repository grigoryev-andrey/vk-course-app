package com.example.vkcourseapp.presentation.appdetails

sealed interface AppDetailsEvent {
    data class ShowSnackbar(val message: String) : AppDetailsEvent
}