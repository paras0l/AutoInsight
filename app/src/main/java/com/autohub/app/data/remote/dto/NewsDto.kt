package com.autohub.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class NewsDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("summary")
    val summary: String?,
    @SerializedName("cover_url")
    val coverUrl: String?,
    @SerializedName("author_id")
    val authorId: String,
    @SerializedName("category")
    val category: String,
    @SerializedName("tags")
    val tags: String?,
    @SerializedName("view_count")
    val viewCount: Int,
    @SerializedName("comment_count")
    val commentCount: Int,
    @SerializedName("published_at")
    val publishedAt: Long,
    @SerializedName("is_favorite")
    val isFavorite: Boolean
)

data class NewsListResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: NewsListData
)

data class NewsListData(
    @SerializedName("list")
    val list: List<NewsDto>,
    @SerializedName("total")
    val total: Int,
    @SerializedName("page")
    val page: Int,
    @SerializedName("pageSize")
    val pageSize: Int
)
