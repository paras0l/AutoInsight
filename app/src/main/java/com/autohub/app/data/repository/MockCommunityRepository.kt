package com.autohub.app.data.repository

import com.autohub.app.data.mock.MockData
import com.autohub.app.domain.model.Post
import com.autohub.app.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockCommunityRepository @Inject constructor() {

    fun getPostList(): Flow<List<Post>> = flow {
        emit(MockData.mockPostList)
    }

    fun getPostById(id: String): Flow<Post?> = flow {
        emit(MockData.getPostById(id))
    }

    fun getPostsByUser(userId: String): Flow<List<Post>> = flow {
        emit(MockData.mockPostList.filter { it.userId == userId })
    }

    suspend fun createPost(content: String, images: List<String>?): Result<Post> {
        val newPost = Post(
            id = MockData.mockPostList.size + 1,
            userId = MockData.mockUser.id,
            content = content,
            images = images,
            topicId = null,
            likeCount = 0,
            commentCount = 0,
            createdAt = System.currentTimeMillis(),
            isLiked = false
        )
        return Result.success(newPost)
    }

    suspend fun toggleLike(postId: String): Result<Boolean> {
        val post = MockData.getPostById(postId)
        return if (post != null) {
            Result.success(!post.isLiked)
        } else {
            Result.failure(Exception("Post not found"))
        }
    }

    fun getCurrentUser(): Flow<User> = flow {
        emit(MockData.mockUser)
    }
}
