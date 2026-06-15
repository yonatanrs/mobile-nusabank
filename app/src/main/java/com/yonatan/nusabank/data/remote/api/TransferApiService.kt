package com.yonatan.nusabank.data.remote.api

import com.yonatan.nusabank.data.remote.dto.transfer.BeneficiaryDto
import com.yonatan.nusabank.data.remote.dto.transfer.DailyLimitDto
import com.yonatan.nusabank.data.remote.dto.transfer.TransferExecuteRequestDto
import com.yonatan.nusabank.data.remote.dto.transfer.TransferInquiryRequestDto
import com.yonatan.nusabank.data.remote.dto.transfer.TransferPolicyDecisionDto
import com.yonatan.nusabank.data.remote.dto.transfer.TransferInquiryResponseDto
import com.yonatan.nusabank.data.remote.dto.transfer.TransferReceiptDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface TransferApiService {
    @GET("v1/beneficiaries")
    suspend fun getBeneficiaries(): List<BeneficiaryDto>

    @GET("v1/limits/daily")
    suspend fun getDailyLimit(): DailyLimitDto

    @POST("v1/transfers/validate")
    suspend fun validateTransfer(@Body request: TransferInquiryRequestDto): TransferPolicyDecisionDto

    @POST("v1/transfers/inquiry")
    suspend fun inquiryTransfer(@Body request: TransferInquiryRequestDto): TransferInquiryResponseDto

    @POST("v1/transfers/execute")
    suspend fun executeTransfer(@Body request: TransferExecuteRequestDto): TransferReceiptDto
}
