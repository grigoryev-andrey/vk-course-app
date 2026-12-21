package com.example.vkcourseapp.presentation.appdetails

sealed interface AppDetailsState {
    data object Loading : AppDetailsState
    data class Content(val appDetails: AppDetails) : AppDetailsState
    data class Error(val message: String) : AppDetailsState
}