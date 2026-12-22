package com.example.vkcourseapp.presentation.appdetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.vkcourseapp.domain.AppsItem

@Composable
fun AppDetailsScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    onShowcaseAppClick: (AppsItem) -> Unit
) {
    val viewModel = hiltViewModel<AppDetailsViewModel>()
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val showcaseApps by viewModel.showcaseApps.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is AppDetailsEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(event.message)
                }
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (val state = uiState) {
                AppDetailsState.Loading -> AppDetailsLoading()
                is AppDetailsState.Content -> AppDetailsContent(
                    appDetails = state.appDetails,
                    showcaseApps = showcaseApps,
                    onBackClick = onBackClick,
                    onActionClick = viewModel::onActionClick,
                    onShowcaseAppClick = onShowcaseAppClick
                )
                is AppDetailsState.Error -> AppDetailsError(
                    message = state.message,
                    onRetryClick = viewModel::loadAppDetails
                )
            }
        }
    }
}