package com.yonatan.nusabank.data.repository

import com.yonatan.nusabank.BuildConfig

import com.yonatan.nusabank.core.common.AppDispatchers
import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.core.network.safeApiCall
import com.yonatan.nusabank.core.security.SecurityHeadersProvider
import com.yonatan.nusabank.core.security.TokenManager
import com.yonatan.nusabank.data.remote.api.AuthApiService
import com.yonatan.nusabank.data.remote.dto.auth.LoginRequestDto
import com.yonatan.nusabank.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApiService,
    private val tokenManager: TokenManager,
    private val securityHeadersProvider: SecurityHeadersProvider,
    private val dispatchers: AppDispatchers
) : AuthRepository {
    override fun login(username: String, password: String): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading)
        val result = safeApiCall(dispatchers) {
            api.login(LoginRequestDto(username, password, securityHeadersProvider.getDeviceId()))
        }
        when (result) {
            is Resource.Success -> {
                val access = result.data.accessToken
                val refresh = result.data.refreshToken
                if (access.isNullOrBlank() || refresh.isNullOrBlank()) {
                    tokenManager.saveSession("demo-access-token", "demo-refresh-token", username)
                } else {
                    tokenManager.saveSession(access, refresh, result.data.customerName ?: username)
                }
                emit(Resource.Success(Unit))
            }
            is Resource.Error -> {
                if (BuildConfig.ENABLE_MOCK_FALLBACK) {
                    tokenManager.saveSession("demo-access-token", "demo-refresh-token", username.ifBlank { "Yonatan" })
                    emit(Resource.Success(Unit))
                } else {
                    emit(result)
                }
            }
            is Resource.Loading -> Unit
        }
    }

    override fun logout(): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading)
        runCatching { api.logout() }
        tokenManager.clearSession()
        emit(Resource.Success(Unit))
    }
}
