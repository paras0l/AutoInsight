package com.autohub.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PostDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("user_id")
    val userId: String,
    @SerializedName("content")
    val content: String,
    @SerializedName("images")
    val images: List<String>?,
    @SerializedName("topic_id")
    val topicId: String?,
    @SerializedName("like_count")
    val likeCount: Int,
    @SerializedName("comment_count")
    val commentCount: Int,
    @SerializedName("created_at")
    val createdAt: Long,
    @SerializedName("is_liked")
    val isLiked: Boolean,
    @SerializedName("user")
    val user: UserDto?
)

data class PostListResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: PostListData
)

data class PostListData(
    @SerializedName("list")
    val list: List<PostDto>,
    @SerializedName("total")
    val total: Int,
    @SerializedName("page")
    val page: Int,
    @SerializedName("pageSize")
    val pageSize: Int
)

data class CreatePostRequest(
    @SerializedName("content")
    val content: String,
    @SerializedName("images")
    val images: List<String>?,
    @SerializedName("topic_id")
    val topicId: String?
)

data class PostDetailResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: PostDetailDto
)

data class PostDetailDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("user_id")
    val userId: String,
    @SerializedName("content")
    val content: String,
    @SerializedName("images")
    val images: List<String>?,
    @SerializedName("topic_id")
    val topicId: String?,
    @SerializedName("like_count")
    val likeCount: Int,
    @SerializedName("comment_count")
    val commentCount: Int,
    @SerializedName("created_at")
    val createdAt: Long,
    @SerializedName("is_liked")
    val isLiked: Boolean,
    @SerializedName("user")
    val user: UserDto?,
    @SerializedName("comments")
    val comments: List<CommentDto>?
)

data class CommentDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("post_id")
    val postId: String,
    @SerializedName("user_id")
    val userId: String,
    @SerializedName("content")
    val content: String,
    @SerializedName("created_at")
    val createdAt: Long,
    @SerializedName("user")
    val user: UserDto?
)

data class CreateCommentRequest(
    @SerializedName("content")
    val content: String
)
