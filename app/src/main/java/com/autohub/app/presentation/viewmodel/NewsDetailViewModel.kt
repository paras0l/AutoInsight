package com.autohub.app.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autohub.app.data.repository.MockNewsRepository
import com.autohub.app.domain.model.News
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsDetailViewModel @Inject constructor(
    private val newsRepository: MockNewsRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val newsId: String = savedStateHandle["newsId"] ?: 0

    private val _uiState = MutableStateFlow(NewsDetailUiState())
    val uiState: StateFlow<NewsDetailUiState> = _uiState.asStateFlow()

    init {
        loadNewsDetail()
    }

    private fun loadNewsDetail() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            newsRepository.getNewsDetail(newsId)
                .onSuccess { news ->
                    _uiState.value = _uiState.value.copy(
                        news = news,
                        isLoading = false
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = error.message
                    )
                }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            _uiState.value.news?.let { news ->
                newsRepository.toggleFavorite(news.id)
                    .onSuccess { isFavorite ->
                        _uiState.value = _uiState.value.copy(
                            news = news.copy(isFavorite = isFavorite)
                        )
                    }
            }
        }
    }
}

data class NewsDetailUiState(
    val news: News? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
