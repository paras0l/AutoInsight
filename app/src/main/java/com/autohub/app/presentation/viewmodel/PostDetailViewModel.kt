package com.autohub.app.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autohub.app.data.repository.MockCommunityRepository
import com.autohub.app.domain.model.Post
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostDetailViewModel @Inject constructor(
    private val communityRepository: MockCommunityRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val postId: String = savedStateHandle["postId"] ?: 0

    private val _uiState = MutableStateFlow(PostDetailUiState())
    val uiState: StateFlow<PostDetailUiState> = _uiState.asStateFlow()

    init {
        loadPostDetail()
    }

    private fun loadPostDetail() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            communityRepository.getPostById(postId)
                .collect { post ->
                    _uiState.value = _uiState.value.copy(
                        post = post,
                        isLoading = false
                    )
                }
        }
    }

    fun toggleLike() {
        viewModelScope.launch {
            _uiState.value.post?.let { post ->
                communityRepository.toggleLike(post.id)
                    .onSuccess { isLiked ->
                        _uiState.value = _uiState.value.copy(
                            post = post.copy(
                                isLiked = isLiked,
                                likeCount = if (isLiked) post.likeCount + 1 else post.likeCount - 1
                            )
                        )
                    }
            }
        }
    }
}

data class PostDetailUiState(
    val post: Post? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
