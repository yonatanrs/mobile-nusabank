package com.yonatan.nusabank.domain.usecase.auth

import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.repository.AuthRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val repository: AuthRepository) {
    operator fun invoke(username: String, password: String) = when {
        username.isBlank() -> flow { emit(Resource.Error("Username wajib diisi.")) }
        password.length < 6 -> flow { emit(Resource.Error("Password minimal 6 karakter.")) }
        else -> repository.login(username.trim(), password)
    }
}
