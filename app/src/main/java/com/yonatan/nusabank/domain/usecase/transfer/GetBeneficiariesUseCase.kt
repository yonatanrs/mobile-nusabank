package com.yonatan.nusabank.domain.usecase.transfer

import com.yonatan.nusabank.domain.repository.TransferRepository
import javax.inject.Inject

class GetBeneficiariesUseCase @Inject constructor(
    private val repository: TransferRepository
) {
    operator fun invoke() = repository.getBeneficiaries()
}
