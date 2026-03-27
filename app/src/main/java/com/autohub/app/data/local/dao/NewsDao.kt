package com.autohub.app.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.autohub.app.data.local.entity.NewsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM news ORDER BY published_at DESC")
    fun getAllNews(): Flow<List<NewsEntity>>
    
    @Query("SELECT * FROM news ORDER BY published_at DESC")
    fun getNewsPagingSource(): PagingSource<Int, NewsEntity>
    
    @Query("SELECT * FROM news WHERE id = :id")
    suspend fun getNewsById(id: String): NewsEntity?
    
    @Query("SELECT * FROM news WHERE is_favorite = 1 ORDER BY published_at DESC")
    fun getFavoriteNews(): Flow<List<NewsEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(news: NewsEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllNews(newsList: List<NewsEntity>)
    
    @Query("UPDATE news SET is_favorite = :isFavorite WHERE id = :id")
    suspend fun updateFavoriteStatus(id: String, isFavorite: Boolean)
    
    @Query("DELETE FROM news WHERE cached_at < :timestamp")
    suspend fun deleteOldNews(timestamp: Long)
    
    @Query("DELETE FROM news")
    suspend fun deleteAllNews()
}
