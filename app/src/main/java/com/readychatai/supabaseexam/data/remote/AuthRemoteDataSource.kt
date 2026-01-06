package com.readychatai.supabaseexam.data.remote

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import io.github.jan.supabase.gotrue.user.UserInfo
import javax.inject.Inject

class AuthRemoteDataSource @Inject constructor(
    private val supabaseClient: SupabaseClient
) {
    suspend fun signUp(email: String, password: String): UserInfo? {
        return try {
            supabaseClient.auth.signUpWith(Email) {
                this.email = email
                this.password = password
            }
            supabaseClient.auth.currentUserOrNull()
        } catch (e: Exception) {
            throw e
        }
    }

    suspend fun signIn(email: String, password: String): UserInfo? {
        return try {
            supabaseClient.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            supabaseClient.auth.currentUserOrNull()
        } catch (e: Exception) {
            throw e
        }
    }

    suspend fun signOut() {
        supabaseClient.auth.signOut()
    }

    fun getCurrentUserId(): String? {
        return supabaseClient.auth.currentUserOrNull()?.id
    }

    fun getCurrentUserEmail(): String? {
        return supabaseClient.auth.currentUserOrNull()?.email
    }
}
