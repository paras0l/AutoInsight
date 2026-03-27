package com.autohub.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autohub.app.domain.model.News
import com.autohub.app.domain.usecase.GetNewsListUseCase
import com.autohub.app.domain.usecase.ToggleNewsFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    getNewsListUseCase: GetNewsListUseCase,
    private val toggleNewsFavoriteUseCase: ToggleNewsFavoriteUseCase
) : ViewModel() {

    val newsList: Flow<List<News>> = getNewsListUseCase()

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun toggleFavorite(newsId: String) {
        viewModelScope.launch {
            toggleNewsFavoriteUseCase(newsId)
                .onSuccess { }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        errorMessage = error.message
                    )
                }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
