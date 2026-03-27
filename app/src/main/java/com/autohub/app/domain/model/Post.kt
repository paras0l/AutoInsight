package com.autohub.app.domain.model

data class Post(
    val id: String,
    val userId: String,
    val content: String,
    val images: List<String>?,
    val topicId: String?,
    val likeCount: Int = 0,
    val commentCount: Int = 0,
    val createdAt: Long,
    val isLiked: Boolean = false
)
