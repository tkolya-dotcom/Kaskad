package com.cascade.dancestudio.data.repository

import com.cascade.dancestudio.data.remote.AuthApi
import com.cascade.dancestudio.data.remote.dto.SignInRequest
import com.cascade.dancestudio.data.remote.dto.SignUpRequest
import com.cascade.dancestudio.data.remote.dto.UserData
import com.cascade.dancestudio.data.remote.dto.User
import javax.inject.Inject
import retrofit2.Response

/**
 * Repository for authentication operations
 */
class AuthRepository @Inject constructor(
    private val authApi: AuthApi
) {
    
    suspend fun login(email: String, password: String): Result<LoginResult> {
        return try {
            val response = authApi.signIn(SignInRequest(email, password))
            if (response.isSuccessful) {
                val authResponse = response.body()
                val user = authResponse?.user
                if (user != null) {
                    Result.success(LoginResult(
                        token = authResponse.accessToken,
                        userId = user.id
                    ))
                } else {
                    Result.failure(Exception("User data not found"))
                }
            } else {
                Result.failure(Exception("Login failed: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        role: String,
        studioId: String
    ): Result<RegistrationResult> {
        return try {
            val userData = UserData(
                studioId = studioId,
                firstName = firstName,
                lastName = lastName,
                role = role
            )
            
            val response = authApi.signUp(SignUpRequest(email, password, userData))
            if (response.isSuccessful) {
                val authResponse = response.body()
                val user = authResponse?.user
                if (user != null) {
                    Result.success(RegistrationResult(
                        token = authResponse.accessToken,
                        userId = user.id
                    ))
                } else {
                    Result.failure(Exception("User data not found"))
                }
            } else {
                Result.failure(Exception("Registration failed: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun logout() {
        try {
            val token = TODO("Get token from preferences")
            authApi.signOut("Bearer $token")
        } catch (e: Exception) {
            // Ignore logout errors
        }
    }
    
    data class LoginResult(
        val token: String,
        val userId: String
    )
    
    data class RegistrationResult(
        val token: String,
        val userId: String
    )
}