package com.example.vkcourseapp.presentation.appslist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.vkcourseapp.domain.AppsItem
import com.example.vkcourseapp.presentation.theme.AccentColor
import com.example.vkcourseapp.presentation.theme.ScreenColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppsListScreen(
    onAppClick: (AppsItem) -> Unit
) {
    val viewModel = hiltViewModel<AppsListViewModel>()
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is AppsListEvent.ShowSnackbar -> snackbarHostState.showSnackbar(event.message)
            }
        }
    }

    Scaffold(
        containerColor = ScreenColor,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("AppSpace", fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "Похожие приложения",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                },
                navigationIcon = {
                    Box(
                        modifier = Modifier
                            .padding(start = 16.dp, end = 12.dp)
                            .size(42.dp)
                            .clip(RoundedCornerShape(13.dp))
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("A", color = AccentColor, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                    }
                },
                actions = {
                    IconButton(onClick = viewModel::onToolbarClick) {
                        Icon(Icons.Default.Info, contentDescription = "Показать сообщение", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AccentColor,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (val state = uiState) {
                AppsListState.Loading -> AppsListLoading()
                is AppsListState.Content -> AppsListContent(
                    apps = state.apps,
                    onAppClick = onAppClick
                )
                is AppsListState.Error -> AppsListError(
                    message = state.message,
                    onRetryClick = viewModel::loadApps
                )
            }
        }
    }
}