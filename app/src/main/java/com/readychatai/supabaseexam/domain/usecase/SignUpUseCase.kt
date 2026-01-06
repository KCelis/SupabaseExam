package com.readychatai.supabaseexam.domain.usecase

import com.readychatai.supabaseexam.domain.model.Result
import com.readychatai.supabaseexam.domain.model.User
import com.readychatai.supabaseexam.domain.repository.AuthRepository
import javax.inject.Inject

class SignUpUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<User> {
        if (email.isBlank()) {
            return Result.Error("Email cannot be empty")
        }
        if (password.length < 6) {
            return Result.Error("Password must be at least 6 characters")
        }
        return authRepository.signUp(email, password)
    }
}
