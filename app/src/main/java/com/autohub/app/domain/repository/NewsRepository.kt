package com.autohub.app.domain.repository

import com.autohub.app.domain.model.News
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getNewsList(): Flow<List<News>>
    suspend fun getNewsDetail(id: Int): Result<News>
    fun searchNews(keyword: String): Flow<List<News>>
    suspend fun toggleFavorite(id: Int): Result<Boolean>
    fun getFavoriteNews(): Flow<List<News>>
    suspend fun refreshNews(): Result<Unit>
}
