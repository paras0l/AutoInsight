package com.autohub.app.di

import android.content.Context
import androidx.room.Room
import com.autohub.app.data.local.AppDatabase
import com.autohub.app.data.local.dao.CarBrandDao
import com.autohub.app.data.local.dao.CarDao
import com.autohub.app.data.local.dao.CarDetailDao
import com.autohub.app.data.local.dao.CommentDao
import com.autohub.app.data.local.dao.NewsDao
import com.autohub.app.data.local.dao.PostDao
import com.autohub.app.data.local.dao.UserDao
import com.autohub.app.data.local.datastore.PreferencesDataStore
import com.autohub.app.data.remote.api.AutoHubApi
import com.autohub.app.data.repository.CarRepositoryImpl
import com.autohub.app.data.repository.NewsRepositoryImpl
import com.autohub.app.data.repository.UserRepositoryImpl
import com.autohub.app.domain.repository.CarRepository
import com.autohub.app.domain.repository.NewsRepository
import com.autohub.app.domain.repository.UserRepository
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideGson(): Gson {
        return Gson()
    }

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.autohub.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideAutoHubApi(retrofit: Retrofit): AutoHubApi {
        return retrofit.create(AutoHubApi::class.java)
    }

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "autohub.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideNewsDao(database: AppDatabase): NewsDao {
        return database.newsDao()
    }

    @Provides
    @Singleton
    fun provideUserDao(database: AppDatabase): UserDao {
        return database.userDao()
    }

    @Provides
    @Singleton
    fun provideCarDao(database: AppDatabase): CarDao {
        return database.carDao()
    }

    @Provides
    @Singleton
    fun provideCarBrandDao(database: AppDatabase): CarBrandDao {
        return database.carBrandDao()
    }

    @Provides
    @Singleton
    fun provideCarDetailDao(database: AppDatabase): CarDetailDao {
        return database.carDetailDao()
    }

    @Provides
    @Singleton
    fun providePostDao(database: AppDatabase): PostDao {
        return database.postDao()
    }

    @Provides
    @Singleton
    fun provideCommentDao(database: AppDatabase): CommentDao {
        return database.commentDao()
    }

    @Provides
    @Singleton
    fun providePreferencesDataStore(@ApplicationContext context: Context): PreferencesDataStore {
        return PreferencesDataStore(context)
    }

    @Provides
    @Singleton
    fun provideNewsRepository(): NewsRepository {
        return com.autohub.app.data.repository.MockNewsRepository()
    }

    @Provides
    @Singleton
    fun provideCarRepository(): CarRepository {
        return com.autohub.app.data.repository.MockCarRepository()
    }

    @Provides
    @Singleton
    fun provideUserRepository(): UserRepository {
        return com.autohub.app.data.repository.MockUserRepository()
    }

    @Provides
    @Singleton
    fun provideMockCommunityRepository(): com.autohub.app.data.repository.MockCommunityRepository {
        return com.autohub.app.data.repository.MockCommunityRepository()
    }
}
