package com.example.vkcourseapp.presentation.appdetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkcourseapp.domain.AppRepository
import com.example.vkcourseapp.domain.AppsItem
import com.example.vkcourseapp.domain.Category
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.seconds

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: AppRepository,
) : ViewModel() {

    private val appId: String? = savedStateHandle["appId"]

    private val _uiState = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _events = Channel<AppDetailsEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    private val _showcaseApps = MutableStateFlow<List<AppsItem>>(emptyList())
    val showcaseApps = _showcaseApps.asStateFlow()

    init {
        loadAppDetails()
        loadShowcaseApps()
    }

    fun loadAppDetails() {
        viewModelScope.launch {
            _uiState.value = AppDetailsState.Loading
            try {
                delay(2.seconds)

                val selectedApp = repository.getAppsList().firstOrNull {
                    it.id == appId
                } ?: throw IllegalStateException("Приложение не найдено")

                val details = repository.getAppDetails().copy(
                    name = selectedApp.name,
                    iconUrl = selectedApp.iconUrl,
                    description = selectedApp.description,
                    category = Category.APP
                )

                _uiState.value = AppDetailsState.Content(details)
            } catch (exception: Exception) {
                _uiState.value = AppDetailsState.Error(
                    exception.message ?: "Не удалось загрузить информацию о приложении"
                )
            }
        }
    }

    fun loadShowcaseApps() {
        viewModelScope.launch {
            try {
                _showcaseApps.value = repository.getAppsList().take(9)
            } catch (exception: Exception) {
                _showcaseApps.value = emptyList()
            }
        }
    }

    fun onActionClick() {
        _events.trySend(
            AppDetailsEvent.ShowSnackbar("Функция пока находится в разработке")
        )
    }
}