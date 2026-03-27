package com.autohub.app.data.mapper

import com.autohub.app.data.local.entity.UserEntity
import com.autohub.app.data.remote.dto.UserDto
import com.autohub.app.domain.model.User
import javax.inject.Inject

class UserMapper @Inject constructor() {

    fun mapFromDto(dto: UserDto): User {
        return User(
            id = dto.id,
            nickname = dto.nickname,
            avatar = dto.avatar,
            bio = dto.bio,
            phone = dto.phone,
            email = dto.email,
            role = dto.role,
            status = dto.status,
            followersCount = dto.followersCount,
            followingCount = dto.followingCount,
            createdAt = dto.createdAt
        )
    }

    fun mapToEntity(dto: UserDto, isCurrentUser: Boolean = false): UserEntity {
        return UserEntity(
            id = dto.id,
            nickname = dto.nickname,
            avatar = dto.avatar,
            bio = dto.bio,
            phone = dto.phone,
            email = dto.email,
            role = dto.role,
            status = dto.status,
            followersCount = dto.followersCount,
            followingCount = dto.followingCount,
            createdAt = dto.createdAt,
            isCurrentUser = isCurrentUser
        )
    }

    fun mapFromEntity(entity: UserEntity): User {
        return User(
            id = entity.id,
            nickname = entity.nickname,
            avatar = entity.avatar,
            bio = entity.bio,
            phone = entity.phone,
            email = entity.email,
            role = entity.role,
            status = entity.status,
            followersCount = entity.followersCount,
            followingCount = entity.followingCount,
            createdAt = entity.createdAt
        )
    }
}
