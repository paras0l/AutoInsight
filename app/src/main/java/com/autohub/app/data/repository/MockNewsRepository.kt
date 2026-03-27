package com.autohub.app.data.repository

import com.autohub.app.data.mock.MockData
import com.autohub.app.domain.model.News
import com.autohub.app.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockNewsRepository @Inject constructor() : NewsRepository {

    override fun getNewsList(): Flow<List<News>> = flow {
        emit(MockData.mockNewsList)
    }

    override suspend fun getNewsDetail(id: String): Result<News> {
        val news = MockData.getNewsById(id)
        return if (news != null) {
            Result.success(news)
        } else {
            Result.failure(Exception("News not found"))
        }
    }

    override fun searchNews(keyword: String): Flow<List<News>> = flow {
        emit(MockData.searchNews(keyword))
    }

    override suspend fun toggleFavorite(id: String): Result<Boolean> {
        val news = MockData.getNewsById(id)
        return if (news != null) {
            Result.success(!news.isFavorite)
        } else {
            Result.failure(Exception("News not found"))
        }
    }

    override fun getFavoriteNews(): Flow<List<News>> = flow {
        emit(MockData.mockNewsList.filter { it.isFavorite })
    }

    override suspend fun refreshNews(): Result<Unit> {
        return Result.success(Unit)
    }

    fun getNewsByCategory(category: String): Flow<List<News>> = flow {
        emit(MockData.getNewsByCategory(category))
    }
}
