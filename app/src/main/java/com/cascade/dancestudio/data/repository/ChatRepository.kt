package com.cascade.dancestudio.data.repository

import com.cascade.dancestudio.data.remote.DatabaseApi
import com.cascade.dancestudio.data.remote.dto.ChatMessage
import com.cascade.dancestudio.data.remote.dto.ChatRoom
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ChatRepository @Inject constructor(
    private val databaseApi: DatabaseApi
) {
    
    suspend fun getChatRooms(): Result<List<ChatRoom>> {
        return try {
            val response = databaseApi.getChatRooms()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Failed to get chat rooms: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getMessages(roomId: String): Result<List<ChatMessage>> {
        return try {
            val response = databaseApi.getMessages(roomId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Failed to get messages: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun sendMessage(roomId: String, message: String, senderId: String): Result<ChatMessage> {
        return try {
            val chatMessage = ChatMessage(
                id = "",
                roomId = roomId,
                text = message,
                senderId = senderId,
                senderName = "User",
                timestamp = System.currentTimeMillis()
            )
            
            val response = databaseApi.sendMessage(chatMessage)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to send message: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}