package com.yonatan.nusabank.domain.usecase.auth

import com.yonatan.nusabank.domain.repository.AuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(private val repository: AuthRepository) {
    operator fun invoke() = repository.logout()
}
