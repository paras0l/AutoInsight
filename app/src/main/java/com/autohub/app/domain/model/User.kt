package com.autohub.app.domain.model

data class User(
    val id: Int,
    val nickname: String,
    val avatar: String?,
    val bio: String?,
    val followersCount: Int = 0,
    val followingCount: Int = 0,
    val createdAt: Long
)
