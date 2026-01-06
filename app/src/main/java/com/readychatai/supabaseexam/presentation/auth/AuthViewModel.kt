package com.readychatai.supabaseexam.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.readychatai.supabaseexam.domain.model.Result
import com.readychatai.supabaseexam.domain.usecase.GetCurrentUserUseCase
import com.readychatai.supabaseexam.domain.usecase.SignInUseCase
import com.readychatai.supabaseexam.domain.usecase.SignUpUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val signInUseCase: SignInUseCase,
    private val signUpUseCase: SignUpUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    init {
        checkAuthStatus()
    }

    fun onEmailChange(email: String) {
        _state.update { it.copy(email = email, error = null) }
    }

    fun onPasswordChange(password: String) {
        _state.update { it.copy(password = password, error = null) }
    }

    fun signIn() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = signInUseCase(state.value.email, state.value.password)) {
                is Result.Success -> {
                    _state.update { it.copy(isLoading = false, isAuthenticated = true) }
                }
                is Result.Error -> {
                    _state.update { it.copy(isLoading = false, error = result.message) }
                }
                Result.Loading -> {}
            }
        }
    }

    fun signUp() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = signUpUseCase(state.value.email, state.value.password)) {
                is Result.Success -> {
                    _state.update { it.copy(isLoading = false, isAuthenticated = true) }
                }
                is Result.Error -> {
                    _state.update { it.copy(isLoading = false, error = result.message) }
                }
                Result.Loading -> {}
            }
        }
    }

    private fun checkAuthStatus() {
        viewModelScope.launch {
            val user = getCurrentUserUseCase()
            _state.update { it.copy(isAuthenticated = user != null) }
        }
    }
}

data class AuthState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val error: String? = null
)
