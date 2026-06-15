package com.yonatan.nusabank.domain.repository

import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.model.transfer.Beneficiary
import com.yonatan.nusabank.domain.model.transfer.DailyLimit
import com.yonatan.nusabank.domain.model.transfer.TransferInquiry
import com.yonatan.nusabank.domain.model.transfer.TransferReceipt
import kotlinx.coroutines.flow.Flow

interface TransferRepository {
    fun getBeneficiaries(): Flow<Resource<List<Beneficiary>>>
    fun getDailyLimit(): Flow<Resource<DailyLimit>>
    fun inquiryTransfer(sourceAccountNumber: String, destinationAccountNumber: String, bankCode: String, amount: Long, remark: String): Flow<Resource<TransferInquiry>>
    fun executeTransfer(inquiryId: String, pin: String, idempotencyKey: String): Flow<Resource<TransferReceipt>>
}
