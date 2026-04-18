package com.cascade.dancestudio.data.repository

import com.cascade.dancestudio.data.remote.DatabaseApi
import com.cascade.dancestudio.data.remote.dto.User
import com.cascade.dancestudio.ui.viewmodel.ChildProfile
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ProfileRepository @Inject constructor(
    private val databaseApi: DatabaseApi
) {
    
    suspend fun getUserProfile(): Result<User> {
        return try {
            val response = databaseApi.getUserById("current_user_id")
            if (response.isSuccessful && response.body().isNotEmpty()) {
                Result.success(response.body().first())
            } else {
                Result.failure(Exception("Failed to get user profile: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getChildrenProfiles(): Result<List<ChildProfile>> {
        return try {
            // This would be replaced with actual API call
            val mockChildren = listOf(
                ChildProfile(
                    id = "1",
                    firstName = "Anna",
                    lastName = "Smith",
                    avatarUrl = null,
                    skillLevel = 3,
                    currentStreak = 7,
                    longestStreak = 14,
                    totalPoints = 250
                ),
                ChildProfile(
                    id = "2",
                    firstName = "John",
                    lastName = "Doe",
                    avatarUrl = null,
                    skillLevel = 2,
                    currentStreak = 3,
                    longestStreak = 5,
                    totalPoints = 120
                )
            )
            Result.success(mockChildren)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}