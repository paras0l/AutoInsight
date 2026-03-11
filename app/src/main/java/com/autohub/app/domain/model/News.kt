package com.autohub.app.domain.model

data class News(
    val id: Int,
    val title: String,
    val summary: String?,
    val coverUrl: String?,
    val authorId: Int,
    val category: String,
    val tags: List<String>?,
    val viewCount: Int,
    val commentCount: Int,
    val publishedAt: Long,
    val isFavorite: Boolean
)
