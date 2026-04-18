package com.cascade.dancestudio.data.repository

import com.cascade.dancestudio.data.remote.DatabaseApi
import com.cascade.dancestudio.data.remote.dto.User
import com.cascade.dancestudio.data.remote.dto.UserBadge
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

/**
 * Repository for dashboard-related data operations
 */
class DashboardRepository @Inject constructor(
    private val databaseApi: DatabaseApi
) {
    
    suspend fun getUserStats(userId: String): Result<UserStats> {
        return try {
            // Get user data
            val userResponse = databaseApi.getUserById(userId)
            if (userResponse.isSuccessful) {
                val user = userResponse.body()?.first()
                
                // Get user badges
                val badgesResponse = databaseApi.getUserBadges(userId)
                val badgesCount = badgesResponse.body()?.size ?: 0
                
                // Calculate stats
                val stats = UserStats(
                    totalPoints = user?.totalPoints ?: 0,
                    currentLevel = "Level ${user?.skillLevel ?: 1}",
                    attendanceRate = user?.attendanceRate ?: 0.0,
                    badgesCount = badgesCount,
                    streakDays = user?.currentStreak ?: 0
                )
                
                Result.success(stats)
            } else {
                Result.failure(Exception("Failed to get user data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    data class UserStats(
        val totalPoints: Int,
        val currentLevel: String,
        val attendanceRate: Double,
        val badgesCount: Int,
        val streakDays: Int
    )
}