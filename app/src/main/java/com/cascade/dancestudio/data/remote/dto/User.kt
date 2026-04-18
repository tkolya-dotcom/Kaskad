package com.cascade.dancestudio.data.remote.dto

data class User(
    val id: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String?,
    val role: String,
    val studioId: String?,
    val avatarUrl: String?,
    val dateOfBirth: String?,
    val totalPoints: Int = 0,
    val skillLevel: Int = 1,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val attendanceRate: Double = 0.0,
    val parentId: String?,
    val teacherId: String?,
    val isActive: Boolean = true,
    val createdAt: String,
    val updatedAt: String
)