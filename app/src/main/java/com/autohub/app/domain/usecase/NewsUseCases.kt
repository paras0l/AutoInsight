package com.autohub.app.domain.usecase

import com.autohub.app.domain.model.News
import com.autohub.app.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNewsListUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    operator fun invoke() = newsRepository.getNewsList()
}

class GetNewsDetailUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    suspend operator fun invoke(id: Int) = newsRepository.getNewsDetail(id)
}

class ToggleNewsFavoriteUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    suspend operator fun invoke(id: Int) = newsRepository.toggleFavorite(id)
}

class GetFavoriteNewsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    operator fun invoke(): Flow<List<News>> = newsRepository.getFavoriteNews()
}
