package com.autohub.app.data.repository

import com.autohub.app.data.local.dao.NewsDao
import com.autohub.app.data.mapper.NewsMapper
import com.autohub.app.data.remote.api.AutoHubApi
import com.autohub.app.domain.model.News
import com.autohub.app.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NewsRepositoryImpl @Inject constructor(
    private val api: AutoHubApi,
    private val newsDao: NewsDao,
    private val mapper: NewsMapper
) : NewsRepository {

    override fun getNewsList(): Flow<List<News>> {
        return newsDao.getAllNews().map { entities ->
            entities.map { mapper.mapFromEntity(it) }
        }
    }

    override suspend fun getNewsDetail(id: String): Result<News> {
        return try {
            val response = api.getNewsDetail(id)
            if (response.isSuccessful) {
                response.body()?.let { dto ->
                    val news = mapper.mapFromDto(dto)
                    Result.success(news)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun searchNews(keyword: String): Flow<List<News>> = flow {
        emit(emptyList())
    }

    override suspend fun toggleFavorite(id: String): Result<Boolean> {
        return try {
            val news = newsDao.getNewsById(id)
            val newStatus = !(news?.isFavorite ?: false)
            newsDao.updateFavoriteStatus(id, newStatus)
            Result.success(newStatus)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFavoriteNews(): Flow<List<News>> {
        return newsDao.getFavoriteNews().map { entities ->
            entities.map { mapper.mapFromEntity(it) }
        }
    }

    override suspend fun refreshNews(): Result<Unit> {
        return try {
            val response = api.getNewsList(1)
            if (response.isSuccessful) {
                response.body()?.data?.list?.let { dtoList ->
                    val entities = dtoList.map { mapper.mapToEntity(it) }
                    newsDao.insertAllNews(entities)
                }
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
