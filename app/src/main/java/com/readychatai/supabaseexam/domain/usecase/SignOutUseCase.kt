package com.readychatai.supabaseexam.domain.usecase

import com.readychatai.supabaseexam.domain.repository.AuthRepository
import javax.inject.Inject

class SignOutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke() = authRepository.signOut()
}
