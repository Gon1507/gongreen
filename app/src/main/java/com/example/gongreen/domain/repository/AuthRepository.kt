package com.example.gongreen.domain.repository

import com.example.gongreen.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository
{
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(email: String, password: String): Result<User>
    suspend fun resetPassword(email: String, password: String): Result<Unit>

    fun logout()
    fun getCurrentUser(): User?
    fun observeAuthState(): Flow<User?>
}