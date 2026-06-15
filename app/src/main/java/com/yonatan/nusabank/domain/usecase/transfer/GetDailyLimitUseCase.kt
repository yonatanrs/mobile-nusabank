package com.yonatan.nusabank.domain.usecase.transfer

import com.yonatan.nusabank.domain.repository.TransferRepository
import javax.inject.Inject

class GetDailyLimitUseCase @Inject constructor(
    private val repository: TransferRepository
) {
    operator fun invoke() = repository.getDailyLimit()
}
