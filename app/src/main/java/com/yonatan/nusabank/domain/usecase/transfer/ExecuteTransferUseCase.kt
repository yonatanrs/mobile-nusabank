package com.yonatan.nusabank.domain.usecase.transfer

import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.repository.TransferRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ExecuteTransferUseCase @Inject constructor(private val repository: TransferRepository) {
    operator fun invoke(inquiryId: String, pin: String, idempotencyKey: String) = when {
        inquiryId.isBlank() -> flow { emit(Resource.Error("Inquiry transfer tidak valid.")) }
        pin.length != 6 || pin.any { !it.isDigit() } -> flow { emit(Resource.Error("PIN harus 6 digit angka.")) }
        pin == "000000" -> flow { emit(Resource.Error("PIN terlalu lemah untuk simulasi transaksi.")) }
        idempotencyKey.isBlank() -> flow { emit(Resource.Error("Kunci idempotensi transaksi tidak valid.")) }
        else -> repository.executeTransfer(inquiryId, pin, idempotencyKey)
    }
}
