package com.autohub.app.data.mapper

import com.autohub.app.data.local.entity.CommentEntity
import com.autohub.app.data.local.entity.PostEntity
import com.autohub.app.data.remote.dto.CommentDto
import com.autohub.app.data.remote.dto.PostDetailDto
import com.autohub.app.data.remote.dto.PostDto
import com.autohub.app.domain.model.Post
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import javax.inject.Inject

class PostMapper @Inject constructor() {

    private val gson = Gson()

    fun mapFromDto(dto: PostDto): Post {
        return Post(
            id = dto.id,
            userId = dto.userId,
            content = dto.content,
            images = dto.images,
            topicId = dto.topicId,
            likeCount = dto.likeCount,
            commentCount = dto.commentCount,
            createdAt = dto.createdAt,
            isLiked = dto.isLiked
        )
    }

    fun mapToEntity(dto: PostDto): PostEntity {
        return PostEntity(
            id = dto.id,
            userId = dto.userId,
            content = dto.content,
            images = dto.images?.let { gson.toJson(it) },
            topicId = dto.topicId,
            likeCount = dto.likeCount,
            commentCount = dto.commentCount,
            createdAt = dto.createdAt,
            isLiked = dto.isLiked,
            userNickname = dto.user?.nickname,
            userAvatar = dto.user?.avatar
        )
    }

    fun mapFromEntity(entity: PostEntity): Post {
        val imagesList = entity.images?.let {
            val type = object : TypeToken<List<String>>() {}.type
            gson.fromJson<List<String>>(it, type)
        }
        return Post(
            id = entity.id,
            userId = entity.userId,
            content = entity.content,
            images = imagesList,
            topicId = entity.topicId,
            likeCount = entity.likeCount,
            commentCount = entity.commentCount,
            createdAt = entity.createdAt,
            isLiked = entity.isLiked
        )
    }

    fun mapCommentToEntity(dto: CommentDto): CommentEntity {
        return CommentEntity(
            id = dto.id,
            postId = dto.postId,
            userId = dto.userId,
            content = dto.content,
            createdAt = dto.createdAt,
            userNickname = dto.user?.nickname,
            userAvatar = dto.user?.avatar
        )
    }
}
