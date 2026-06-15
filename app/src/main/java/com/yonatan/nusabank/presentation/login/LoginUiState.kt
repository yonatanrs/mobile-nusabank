package com.yonatan.nusabank.presentation.login

data class LoginUiState(
    val username: String = "Yonatan",
    val password: String = "password123",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isLoginSuccess: Boolean = false
)
