package com.autohub.app.domain.model

data class User(
    val id: String,
    val nickname: String,
    val avatar: String?,
    val bio: String?,
    val phone: String? = null,
    val email: String? = null,
    val role: Int = 0,
    val status: Int = 1,
    val followersCount: Int = 0,
    val followingCount: Int = 0,
    val createdAt: Long
)