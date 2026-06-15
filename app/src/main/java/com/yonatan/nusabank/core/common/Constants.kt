package com.yonatan.nusabank.core.common

import com.yonatan.nusabank.BuildConfig

object Constants {
    const val CONNECT_TIMEOUT = 30L
    const val READ_TIMEOUT = 30L
    const val WRITE_TIMEOUT = 30L
    const val DATASTORE_NAME = "secure_session_store"
    const val DATABASE_NAME = "nusa_bank.db"
    const val HEADER_AUTHORIZATION = "Authorization"
    const val HEADER_DEVICE_ID = "X-Device-Id"
    const val HEADER_APP_VERSION = "X-App-Version"
    const val HEADER_PLATFORM = "X-Platform"
    const val HEADER_REQUEST_ID = "X-Request-Id"
    const val HEADER_CLIENT_TIME = "X-Client-Time"
    const val HEADER_CHANNEL = "X-Channel"
    val BASE_URL: String = BuildConfig.BASE_URL
}
