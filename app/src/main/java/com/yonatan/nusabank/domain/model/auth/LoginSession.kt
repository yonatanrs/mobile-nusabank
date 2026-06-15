package com.yonatan.nusabank.domain.model.auth

data class LoginSession(
    val accessToken: String,
    val refreshToken: String,
    val customerName: String
)
