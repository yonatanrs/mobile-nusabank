package com.yonatan.nusabank.data.remote.dto.auth

import com.squareup.moshi.Json

data class LoginRequestDto(
    @Json(name = "username") val username: String,
    @Json(name = "password") val password: String,
    @Json(name = "device_id") val deviceId: String
)

data class LoginResponseDto(
    @Json(name = "access_token") val accessToken: String?,
    @Json(name = "refresh_token") val refreshToken: String?,
    @Json(name = "customer_name") val customerName: String?,
    @Json(name = "expires_in") val expiresIn: Long?
)
