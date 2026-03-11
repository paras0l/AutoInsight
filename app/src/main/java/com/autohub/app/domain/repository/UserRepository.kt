package com.autohub.app.domain.repository

import com.autohub.app.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun getCurrentUser(): Result<User>
    suspend fun updateUserProfile(user: User): Result<Unit>
    suspend fun login(phone: String, code: String): Result<String>
    suspend fun logout(): Result<Unit>
    fun getUserStats(): Flow<Triple<Int, Int, Int>>
}
