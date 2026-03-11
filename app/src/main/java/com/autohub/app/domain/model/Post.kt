package com.autohub.app.domain.model

data class Post(
    val id: Int,
    val userId: Int,
    val content: String,
    val images: List<String>?,
    val topicId: Int?,
    val likeCount: Int = 0,
    val commentCount: Int = 0,
    val createdAt: Long,
    val isLiked: Boolean = false
)
