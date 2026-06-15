package com.yonatan.nusabank.core.network

import com.yonatan.nusabank.core.common.Constants
import com.yonatan.nusabank.core.security.SecurityHeadersProvider
import com.yonatan.nusabank.core.security.TokenManager
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager,
    private val securityHeadersProvider: SecurityHeadersProvider
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking { tokenManager.getAccessToken() }
        val request = chain.request().newBuilder()
            .addHeader(Constants.HEADER_DEVICE_ID, securityHeadersProvider.getDeviceId())
            .addHeader(Constants.HEADER_APP_VERSION, securityHeadersProvider.getAppVersion())
            .addHeader(Constants.HEADER_PLATFORM, "Android")
            .addHeader(Constants.HEADER_REQUEST_ID, securityHeadersProvider.newRequestId())
            .addHeader(Constants.HEADER_CLIENT_TIME, securityHeadersProvider.currentClientTime())
            .addHeader(Constants.HEADER_CHANNEL, "MOBILE_BANKING")
            .apply {
                if (!token.isNullOrBlank()) addHeader(Constants.HEADER_AUTHORIZATION, "Bearer $token")
            }
            .build()
        return chain.proceed(request)
    }
}
