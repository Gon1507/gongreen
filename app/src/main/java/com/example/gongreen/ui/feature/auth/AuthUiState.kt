package com.example.gongreen.ui.feature.auth

data class AuthUiState(
    val email: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isPasswordResetEmailSent: Boolean = false
)