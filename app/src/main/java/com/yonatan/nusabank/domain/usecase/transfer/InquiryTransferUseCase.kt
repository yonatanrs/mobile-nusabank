package com.yonatan.nusabank.domain.usecase.transfer

import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.repository.TransferRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class InquiryTransferUseCase @Inject constructor(private val repository: TransferRepository) {
    operator fun invoke(sourceAccountNumber: String, destinationAccountNumber: String, bankCode: String, amount: Long, remark: String) = when {
        sourceAccountNumber.isBlank() -> flow { emit(Resource.Error("Rekening sumber wajib dipilih.")) }
        destinationAccountNumber.filter { it.isDigit() }.length < 8 -> flow { emit(Resource.Error("Nomor rekening tujuan tidak valid.")) }
        amount < 10_000 -> flow { emit(Resource.Error("Minimal transfer adalah Rp10.000.")) }
        amount > 100_000_000 -> flow { emit(Resource.Error("Nominal melebihi limit harian transfer.")) }
        else -> repository.inquiryTransfer(sourceAccountNumber, destinationAccountNumber, bankCode, amount, remark)
    }
}
