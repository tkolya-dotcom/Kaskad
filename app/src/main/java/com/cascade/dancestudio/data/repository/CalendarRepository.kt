package com.cascade.dancestudio.data.repository

import com.cascade.dancestudio.data.remote.DatabaseApi
import com.cascade.dancestudio.data.remote.dto.Class
import com.cascade.dancestudio.data.remote.dto.CalendarEvent
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class CalendarRepository @Inject constructor(
    private val databaseApi: DatabaseApi
) {
    
    suspend fun getClassesForDate(date: String): Result<List<Class>> {
        return try {
            val response = databaseApi.getClassesByDate(date)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Failed to get classes for date: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getCalendarEvents(): Result<List<CalendarEvent>> {
        return try {
            val response = databaseApi.getCalendarEvents()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Failed to get calendar events: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createClass(classData: Class): Result<Class> {
        return try {
            val response = databaseApi.createClass(classData)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to create class: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}