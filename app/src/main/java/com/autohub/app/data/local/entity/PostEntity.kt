package com.autohub.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey
    val id: String,
    @ColumnInfo(name = "user_id")
    val userId: String,
    @ColumnInfo(name = "content")
    val content: String,
    @ColumnInfo(name = "images")
    val images: String?, // Stored as JSON string
    @ColumnInfo(name = "topic_id")
    val topicId: String?,
    @ColumnInfo(name = "like_count")
    val likeCount: Int,
    @ColumnInfo(name = "comment_count")
    val commentCount: Int,
    @ColumnInfo(name = "created_at")
    val createdAt: Long,
    @ColumnInfo(name = "is_liked")
    val isLiked: Boolean,
    @ColumnInfo(name = "user_nickname")
    val userNickname: String?,
    @ColumnInfo(name = "user_avatar")
    val userAvatar: String?,
    @ColumnInfo(name = "cached_at")
    val cachedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "comments")
data class CommentEntity(
    @PrimaryKey
    val id: String,
    @ColumnInfo(name = "post_id")
    val postId: String,
    @ColumnInfo(name = "user_id")
    val userId: String,
    @ColumnInfo(name = "content")
    val content: String,
    @ColumnInfo(name = "created_at")
    val createdAt: Long,
    @ColumnInfo(name = "user_nickname")
    val userNickname: String?,
    @ColumnInfo(name = "user_avatar")
    val userAvatar: String?,
    @ColumnInfo(name = "cached_at")
    val cachedAt: Long = System.currentTimeMillis()
)
