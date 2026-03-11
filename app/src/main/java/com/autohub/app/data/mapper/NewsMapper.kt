package com.autohub.app.data.mapper

import com.autohub.app.data.local.entity.NewsEntity
import com.autohub.app.data.remote.dto.NewsDto
import com.autohub.app.domain.model.News
import javax.inject.Inject

class NewsMapper @Inject constructor() {

    fun mapFromDto(dto: NewsDto): News {
        return News(
            id = dto.id,
            title = dto.title,
            summary = dto.summary,
            coverUrl = dto.coverUrl,
            authorId = dto.authorId,
            category = dto.category,
            tags = dto.tags?.split(",")?.map { it.trim() },
            viewCount = dto.viewCount,
            commentCount = dto.commentCount,
            publishedAt = dto.publishedAt,
            isFavorite = dto.isFavorite
        )
    }

    fun mapToEntity(dto: NewsDto): NewsEntity {
        return NewsEntity(
            id = dto.id,
            title = dto.title,
            summary = dto.summary,
            coverUrl = dto.coverUrl,
            authorId = dto.authorId,
            category = dto.category,
            tags = dto.tags,
            viewCount = dto.viewCount,
            commentCount = dto.commentCount,
            publishedAt = dto.publishedAt,
            isFavorite = dto.isFavorite
        )
    }

    fun mapFromEntity(entity: NewsEntity): News {
        return News(
            id = entity.id,
            title = entity.title,
            summary = entity.summary,
            coverUrl = entity.coverUrl,
            authorId = entity.authorId,
            category = entity.category,
            tags = entity.tags?.split(",")?.map { it.trim() },
            viewCount = entity.viewCount,
            commentCount = entity.commentCount,
            publishedAt = entity.publishedAt,
            isFavorite = entity.isFavorite
        )
    }
}
