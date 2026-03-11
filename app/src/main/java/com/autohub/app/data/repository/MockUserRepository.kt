package com.autohub.app.data.repository

import com.autohub.app.data.mock.MockData
import com.autohub.app.domain.model.User
import com.autohub.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockUserRepository @Inject constructor() : UserRepository {

    private var currentUser: User? = MockData.mockUser
    private var authToken: String = "mock_token_12345"

    override suspend fun getCurrentUser(): Result<User> {
        return currentUser?.let {
            Result.success(it)
        } ?: Result.failure(Exception("User not logged in"))
    }

    override suspend fun updateUserProfile(user: User): Result<Unit> {
        currentUser = user
        return Result.success(Unit)
    }

    override suspend fun login(phone: String, code: String): Result<String> {
        currentUser = MockData.mockUser
        return Result.success(authToken)
    }

    override suspend fun logout(): Result<Unit> {
        currentUser = null
        return Result.success(Unit)
    }

    override fun getUserStats(): Flow<Triple<Int, Int, Int>> = flow {
        val user = currentUser
        if (user != null) {
            emit(Triple(user.followersCount, user.followingCount, 0))
        } else {
            emit(Triple(0, 0, 0))
        }
    }

    fun isLoggedIn(): Boolean = currentUser != null
}
