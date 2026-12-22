package com.example.vkcourseapp.presentation.appslist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkcourseapp.data.AppRepositoryImpl
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class AppsListViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<AppsListState>(AppsListState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _events = Channel<AppsListEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    private val repository = AppRepositoryImpl()

    init {
        loadApps()
    }

    fun loadApps() {
        viewModelScope.launch {
            _uiState.value = AppsListState.Loading
            try {
                delay(2.seconds)
                val apps = repository.getAppsList()
                _uiState.value = AppsListState.Content(apps)
            } catch (exception: Exception) {
                _uiState.value = AppsListState.Error(
                    exception.message ?: "Не удалось загрузить список приложений"
                )
            }
        }
    }

    fun onToolbarClick() {
        _events.trySend(AppsListEvent.ShowSnackbar("Привет! Это список приложений."))
    }
}