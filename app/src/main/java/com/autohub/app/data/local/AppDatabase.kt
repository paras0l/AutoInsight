package com.autohub.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.autohub.app.data.local.dao.CarBrandDao
import com.autohub.app.data.local.dao.CarDao
import com.autohub.app.data.local.dao.CarDetailDao
import com.autohub.app.data.local.dao.CommentDao
import com.autohub.app.data.local.dao.NewsDao
import com.autohub.app.data.local.dao.PostDao
import com.autohub.app.data.local.dao.UserDao
import com.autohub.app.data.local.entity.CarBrandEntity
import com.autohub.app.data.local.entity.CarDetailEntity
import com.autohub.app.data.local.entity.CarEntity
import com.autohub.app.data.local.entity.CommentEntity
import com.autohub.app.data.local.entity.NewsEntity
import com.autohub.app.data.local.entity.PostEntity
import com.autohub.app.data.local.entity.UserEntity

@Database(
    entities = [
        NewsEntity::class,
        UserEntity::class,
        CarEntity::class,
        CarBrandEntity::class,
        CarDetailEntity::class,
        PostEntity::class,
        CommentEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun newsDao(): NewsDao
    abstract fun userDao(): UserDao
    abstract fun carDao(): CarDao
    abstract fun carBrandDao(): CarBrandDao
    abstract fun carDetailDao(): CarDetailDao
    abstract fun postDao(): PostDao
    abstract fun commentDao(): CommentDao
}
