package com.yonatan.nusabank.data.repository

import com.yonatan.nusabank.BuildConfig
import com.yonatan.nusabank.core.common.AppDispatchers
import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.core.network.safeApiCall
import com.yonatan.nusabank.data.mapper.toDomain
import com.yonatan.nusabank.data.mock.MockBankingData
import com.yonatan.nusabank.data.remote.api.TransferApiService
import com.yonatan.nusabank.data.remote.dto.transfer.TransferExecuteRequestDto
import com.yonatan.nusabank.data.remote.dto.transfer.TransferInquiryRequestDto
import com.yonatan.nusabank.domain.model.transfer.Beneficiary
import com.yonatan.nusabank.domain.model.transfer.DailyLimit
import com.yonatan.nusabank.domain.model.transfer.TransferInquiry
import com.yonatan.nusabank.domain.model.transfer.TransferReceipt
import com.yonatan.nusabank.domain.repository.TransferRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class TransferRepositoryImpl @Inject constructor(
    private val api: TransferApiService,
    private val dispatchers: AppDispatchers
) : TransferRepository {
    override fun getBeneficiaries(): Flow<Resource<List<Beneficiary>>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getBeneficiaries().map { it.toDomain() } }) {
            is Resource.Success -> emit(remote)
            is Resource.Error -> {
                if (BuildConfig.ENABLE_MOCK_FALLBACK) emit(Resource.Success(MockBankingData.beneficiaries()))
                else emit(remote)
            }
            is Resource.Loading -> Unit
        }
    }

    override fun getDailyLimit(): Flow<Resource<DailyLimit>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getDailyLimit().toDomain() }) {
            is Resource.Success -> emit(remote)
            is Resource.Error -> {
                if (BuildConfig.ENABLE_MOCK_FALLBACK) emit(Resource.Success(DailyLimit("IDR", 100_000_000, 14_500_000, 85_500_000)))
                else emit(remote)
            }
            is Resource.Loading -> Unit
        }
    }

    override fun inquiryTransfer(sourceAccountNumber: String, destinationAccountNumber: String, bankCode: String, amount: Long, remark: String): Flow<Resource<TransferInquiry>> = flow {
        emit(Resource.Loading)
        val remote = safeApiCall(dispatchers) {
            api.inquiryTransfer(
                TransferInquiryRequestDto(sourceAccountNumber, destinationAccountNumber, bankCode, amount, remark)
            ).toDomain()
        }
        when (remote) {
            is Resource.Success -> emit(remote)
            is Resource.Error -> {
                if (BuildConfig.ENABLE_MOCK_FALLBACK) emit(Resource.Success(MockBankingData.inquiry(sourceAccountNumber, destinationAccountNumber, bankCode, amount, remark)))
                else emit(remote)
            }
            is Resource.Loading -> Unit
        }
    }

    override fun executeTransfer(inquiryId: String, pin: String, idempotencyKey: String): Flow<Resource<TransferReceipt>> = flow {
        emit(Resource.Loading)
        val remote = safeApiCall(dispatchers) { api.executeTransfer(TransferExecuteRequestDto(inquiryId, pin, idempotencyKey)).toDomain() }
        when (remote) {
            is Resource.Success -> emit(remote)
            is Resource.Error -> {
                if (BuildConfig.ENABLE_MOCK_FALLBACK) emit(Resource.Success(MockBankingData.receipt(inquiryId)))
                else emit(remote)
            }
            is Resource.Loading -> Unit
        }
    }
}
