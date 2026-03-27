package com.autohub.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.autohub.app.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE is_current_user = 1 LIMIT 1")
    fun getCurrentUser(): Flow<UserEntity?>
    
    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: String): UserEntity?
    
    @Query("SELECT * FROM users ORDER BY id DESC")
    fun getAllUsers(): Flow<List<UserEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)
    
    @Query("UPDATE users SET is_current_user = 0 WHERE is_current_user = 1")
    suspend fun clearCurrentUser()
    
    @Query("DELETE FROM users WHERE id = :id")
    suspend fun deleteUser(id: String)
    
    @Query("DELETE FROM users")
    suspend fun deleteAllUsers()
}
