package com.readychatai.supabaseexam.domain.repository

import com.readychatai.supabaseexam.domain.model.Result
import com.readychatai.supabaseexam.domain.model.User

interface AuthRepository {
    suspend fun signUp(email: String, password: String): Result<User>
    suspend fun signIn(email: String, password: String): Result<User>
    suspend fun signOut(): Result<Unit>
    suspend fun getCurrentUser(): User?
}
