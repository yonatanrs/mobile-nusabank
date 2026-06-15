package com.yonatan.nusabank.domain.repository

import com.yonatan.nusabank.core.common.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun login(username: String, password: String): Flow<Resource<Unit>>
    fun logout(): Flow<Resource<Unit>>
}
