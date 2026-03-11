package com.autohub.app.data.repository

import com.autohub.app.data.local.dao.UserDao
import com.autohub.app.data.local.datastore.PreferencesDataStore
import com.autohub.app.data.mapper.UserMapper
import com.autohub.app.data.remote.api.AutoHubApi
import com.autohub.app.data.remote.dto.LoginRequest
import com.autohub.app.data.remote.dto.UpdateProfileRequest
import com.autohub.app.domain.model.User
import com.autohub.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val api: AutoHubApi,
    private val userDao: UserDao,
    private val dataStore: PreferencesDataStore,
    private val mapper: UserMapper
) : UserRepository {

    override suspend fun getCurrentUser(): Result<User> {
        return try {
            val response = api.getCurrentUser()
            if (response.isSuccessful) {
                response.body()?.data?.let { dto ->
                    val user = mapper.mapFromDto(dto)
                    val entity = mapper.mapToEntity(dto, isCurrentUser = true)
                    userDao.insertUser(entity)
                    Result.success(user)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateUserProfile(user: User): Result<Unit> {
        return try {
            val request = UpdateProfileRequest(
                nickname = user.nickname,
                bio = user.bio,
                avatar = user.avatar
            )
            val response = api.updateProfile(request)
            if (response.isSuccessful) {
                response.body()?.data?.let { dto ->
                    val entity = mapper.mapToEntity(dto, isCurrentUser = true)
                    userDao.insertUser(entity)
                }
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun login(phone: String, code: String): Result<String> {
        return try {
            val request = LoginRequest(phone, code)
            val response = api.login(request)
            if (response.isSuccessful) {
                response.body()?.data?.let { loginData ->
                    dataStore.saveAuthToken(loginData.token)
                    val entity = mapper.mapToEntity(loginData.user, isCurrentUser = true)
                    userDao.clearCurrentUser()
                    userDao.insertUser(entity)
                    Result.success(loginData.token)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout(): Result<Unit> {
        return try {
            dataStore.clearAuthToken()
            userDao.clearCurrentUser()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getUserStats(): Flow<Triple<Int, Int, Int>> {
        return userDao.getCurrentUser().map { entity ->
            if (entity != null) {
                Triple(entity.followersCount, entity.followingCount, 0)
            } else {
                Triple(0, 0, 0)
            }
        }
    }
}
