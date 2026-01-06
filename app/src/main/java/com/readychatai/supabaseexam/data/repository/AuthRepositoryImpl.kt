package com.readychatai.supabaseexam.data.repository

import com.readychatai.supabaseexam.data.remote.AuthRemoteDataSource
import com.readychatai.supabaseexam.domain.model.Result
import com.readychatai.supabaseexam.domain.model.User
import com.readychatai.supabaseexam.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource
) : AuthRepository {

    override suspend fun signUp(email: String, password: String): Result<User> {
        return try {
            val userInfo = authRemoteDataSource.signUp(email, password)
            if (userInfo != null) {
                Result.Success(User(id = userInfo.id, email = userInfo.email ?: email))
            } else {
                Result.Error("Registro exitoso pero requiere confirmación de email. Por favor revisa tu correo.")
            }
        } catch (e: Exception) {
            val errorMessage = when {
                e.message?.contains("already registered", ignoreCase = true) == true ->
                    "Este email ya está registrado"
                e.message?.contains("invalid", ignoreCase = true) == true ->
                    "Email o contraseña inválidos"
                e.message?.contains("weak password", ignoreCase = true) == true ->
                    "La contraseña es muy débil. Debe tener al menos 6 caracteres"
                else -> "Error al registrarse. Por favor intenta de nuevo"
            }
            Result.Error(errorMessage)
        }
    }

    override suspend fun signIn(email: String, password: String): Result<User> {
        return try {
            val userInfo = authRemoteDataSource.signIn(email, password)
            if (userInfo != null) {
                Result.Success(User(id = userInfo.id, email = userInfo.email ?: email))
            } else {
                Result.Error("No se pudo iniciar sesión. Verifica tus credenciales.")
            }
        } catch (e: Exception) {
            val errorMessage = when {
                e.message?.contains("Invalid login credentials", ignoreCase = true) == true ->
                    "Credenciales inválidas. Verifica tu email y contraseña"
                e.message?.contains("Email not confirmed", ignoreCase = true) == true ->
                    "Email no confirmado. Por favor revisa tu correo"
                e.message?.contains("Invalid", ignoreCase = true) == true ->
                    "Email o contraseña incorrectos"
                e.message?.contains("network", ignoreCase = true) == true ->
                    "Error de conexión. Verifica tu internet"
                else -> "Error al iniciar sesión. Verifica tus credenciales"
            }
            Result.Error(errorMessage)
        }
    }

    override suspend fun signOut(): Result<Unit> {
        return try {
            authRemoteDataSource.signOut()
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error occurred")
        }
    }

    override suspend fun getCurrentUser(): User? {
        val userId = authRemoteDataSource.getCurrentUserId()
        val userEmail = authRemoteDataSource.getCurrentUserEmail()
        return if (userId != null && userEmail != null) {
            User(id = userId, email = userEmail)
        } else {
            null
        }
    }
}
