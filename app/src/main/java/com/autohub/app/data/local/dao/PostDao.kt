package com.autohub.app.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.autohub.app.data.local.entity.PostEntity
import com.autohub.app.data.local.entity.CommentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {
    @Query("SELECT * FROM posts ORDER BY created_at DESC")
    fun getAllPosts(): Flow<List<PostEntity>>
    
    @Query("SELECT * FROM posts ORDER BY created_at DESC")
    fun getPostsPagingSource(): PagingSource<Int, PostEntity>
    
    @Query("SELECT * FROM posts WHERE id = :id")
    suspend fun getPostById(id: String): PostEntity?
    
    @Query("SELECT * FROM posts WHERE user_id = :userId ORDER BY created_at DESC")
    fun getPostsByUser(userId: String): Flow<List<PostEntity>>
    
    @Query("SELECT * FROM posts WHERE topic_id = :topicId ORDER BY created_at DESC")
    fun getPostsByTopic(topicId: String): Flow<List<PostEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPost(post: PostEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllPosts(posts: List<PostEntity>)
    
    @Query("UPDATE posts SET is_liked = :isLiked, like_count = :likeCount WHERE id = :id")
    suspend fun updateLikeStatus(id: String, isLiked: Boolean, likeCount: Int)
    
    @Query("DELETE FROM posts WHERE cached_at < :timestamp")
    suspend fun deleteOldPosts(timestamp: Long)
    
    @Query("DELETE FROM posts")
    suspend fun deleteAllPosts()
}

@Dao
interface CommentDao {
    @Query("SELECT * FROM comments WHERE post_id = :postId ORDER BY created_at DESC")
    fun getCommentsByPost(postId: String): Flow<List<CommentEntity>>
    
    @Query("SELECT * FROM comments WHERE id = :id")
    suspend fun getCommentById(id: String): CommentEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComment(comment: CommentEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllComments(comments: List<CommentEntity>)
    
    @Query("DELETE FROM comments WHERE post_id = :postId")
    suspend fun deleteCommentsByPost(postId: String)
    
    @Query("DELETE FROM comments WHERE cached_at < :timestamp")
    suspend fun deleteOldComments(timestamp: Long)
}
