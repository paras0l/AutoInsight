package com.autohub.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    @ColumnInfo(name = "nickname")
    val nickname: String,
    @ColumnInfo(name = "avatar")
    val avatar: String?,
    @ColumnInfo(name = "bio")
    val bio: String?,
    @ColumnInfo(name = "phone")
    val phone: String? = null,
    @ColumnInfo(name = "email")
    val email: String? = null,
    @ColumnInfo(name = "role")
    val role: Int = 0,
    @ColumnInfo(name = "status")
    val status: Int = 1,
    @ColumnInfo(name = "followers_count")
    val followersCount: Int,
    @ColumnInfo(name = "following_count")
    val followingCount: Int,
    @ColumnInfo(name = "created_at")
    val createdAt: Long,
    @ColumnInfo(name = "is_current_user")
    val isCurrentUser: Boolean = false,
    @ColumnInfo(name = "cached_at")
    val cachedAt: Long = System.currentTimeMillis()
)
