package com.autohub.app.data.remote.api

import com.autohub.app.data.remote.dto.CarBrandListResponse
import com.autohub.app.data.remote.dto.CarDetailResponse
import com.autohub.app.data.remote.dto.CarListResponse
import com.autohub.app.data.remote.dto.CommentDto
import com.autohub.app.data.remote.dto.CreateCommentRequest
import com.autohub.app.data.remote.dto.CreatePostRequest
import com.autohub.app.data.remote.dto.LoginRequest
import com.autohub.app.data.remote.dto.LoginResponse
import com.autohub.app.data.remote.dto.NewsDto
import com.autohub.app.data.remote.dto.NewsListResponse
import com.autohub.app.data.remote.dto.PostDetailResponse
import com.autohub.app.data.remote.dto.PostListResponse
import com.autohub.app.data.remote.dto.UpdateProfileRequest
import com.autohub.app.data.remote.dto.UserResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface AutoHubApi {

    // News APIs
    @GET("news/list")
    suspend fun getNewsList(
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int = 20
    ): Response<NewsListResponse>

    @GET("news/{id}")
    suspend fun getNewsDetail(
        @Path("id") id: String
    ): Response<NewsDto>

    @GET("news/search")
    suspend fun searchNews(
        @Query("keyword") keyword: String,
        @Query("page") page: Int
    ): Response<NewsListResponse>

    // Car APIs
    @GET("cars/list")
    suspend fun getCarList(
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int = 20,
        @Query("level") level: String? = null,
        @Query("energyType") energyType: String? = null,
        @Query("minPrice") minPrice: Double? = null,
        @Query("maxPrice") maxPrice: Double? = null
    ): Response<CarListResponse>

    @GET("cars/{id}")
    suspend fun getCarDetail(
        @Path("id") id: String
    ): Response<CarDetailResponse>

    @GET("cars/brands")
    suspend fun getCarBrands(): Response<CarBrandListResponse>

    @GET("cars/brand/{brandId}")
    suspend fun getCarsByBrand(
        @Path("brandId") brandId: String,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int = 20
    ): Response<CarListResponse>

    // User APIs
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @GET("user/profile")
    suspend fun getCurrentUser(): Response<UserResponse>

    @GET("user/{id}")
    suspend fun getUserById(
        @Path("id") id: String
    ): Response<UserResponse>

    @PUT("user/profile")
    suspend fun updateProfile(
        @Body request: UpdateProfileRequest
    ): Response<UserResponse>

    // Post APIs
    @GET("posts/list")
    suspend fun getPostList(
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int = 20,
        @Query("type") type: String = "recommend"
    ): Response<PostListResponse>

    @GET("posts/{id}")
    suspend fun getPostDetail(
        @Path("id") id: String
    ): Response<PostDetailResponse>

    @POST("posts/create")
    suspend fun createPost(
        @Body request: CreatePostRequest
    ): Response<PostDetailResponse>

    @GET("posts/user/{userId}")
    suspend fun getPostsByUser(
        @Path("userId") userId: String,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int = 20
    ): Response<PostListResponse>

    @POST("posts/{id}/like")
    suspend fun likePost(
        @Path("id") id: String
    ): Response<PostDetailResponse>

    @POST("posts/{id}/comment")
    suspend fun createComment(
        @Path("id") postId: String,
        @Body request: CreateCommentRequest
    ): Response<CommentDto>
}
