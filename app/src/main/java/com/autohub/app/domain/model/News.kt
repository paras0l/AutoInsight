package com.autohub.app.domain.model

data class News(
    val id: String,
    val title: String,
    val summary: String?,
    val coverUrl: String?,
    val authorId: String,
    val category: String,
    val tags: List<String>?,
    val viewCount: Int,
    val commentCount: Int,
    val publishedAt: Long,
    val isFavorite: Boolean
)
