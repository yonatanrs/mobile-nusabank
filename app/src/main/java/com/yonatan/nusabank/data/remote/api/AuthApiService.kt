package com.yonatan.nusabank.data.remote.api

import com.yonatan.nusabank.data.remote.dto.auth.LoginRequestDto
import com.yonatan.nusabank.data.remote.dto.auth.LoginResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("v1/auth/login") suspend fun login(@Body request: LoginRequestDto): LoginResponseDto
    @POST("v1/auth/logout") suspend fun logout()
}
