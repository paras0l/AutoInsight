package com.autohub.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("nickname")
    val nickname: String,
    @SerializedName("avatar")
    val avatar: String?,
    @SerializedName("bio")
    val bio: String?,
    @SerializedName("phone")
    val phone: String?,
    @SerializedName("email")
    val email: String?,
    @SerializedName("role")
    val role: Int,
    @SerializedName("status")
    val status: Int,
    @SerializedName("followers_count")
    val followersCount: Int,
    @SerializedName("following_count")
    val followingCount: Int,
    @SerializedName("created_at")
    val createdAt: Long
)

data class UserResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: UserDto
)

data class LoginRequest(
    @SerializedName("phone")
    val phone: String,
    @SerializedName("code")
    val code: String
)

data class LoginResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: LoginData
)

data class LoginData(
    @SerializedName("token")
    val token: String,
    @SerializedName("user")
    val user: UserDto
)

data class UpdateProfileRequest(
    @SerializedName("nickname")
    val nickname: String?,
    @SerializedName("bio")
    val bio: String?,
    @SerializedName("avatar")
    val avatar: String?
)
