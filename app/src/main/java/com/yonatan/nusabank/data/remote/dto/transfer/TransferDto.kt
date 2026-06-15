package com.yonatan.nusabank.data.remote.dto.transfer

import com.squareup.moshi.Json

data class TransferInquiryRequestDto(
    @Json(name = "source_account_number") val sourceAccountNumber: String,
    @Json(name = "destination_account_number") val destinationAccountNumber: String,
    @Json(name = "bank_code") val bankCode: String,
    @Json(name = "amount") val amount: Long,
    @Json(name = "remark") val remark: String
)

data class TransferInquiryResponseDto(
    @Json(name = "inquiry_id") val inquiryId: String?,
    @Json(name = "source_account_number") val sourceAccountNumber: String?,
    @Json(name = "destination_account_number") val destinationAccountNumber: String?,
    @Json(name = "destination_account_name") val destinationAccountName: String?,
    @Json(name = "bank_code") val bankCode: String?,
    @Json(name = "amount") val amount: Long?,
    @Json(name = "admin_fee") val adminFee: Long?,
    @Json(name = "total_amount") val totalAmount: Long?,
    @Json(name = "remark") val remark: String?,
    @Json(name = "trust_score") val trustScore: Int?,
    @Json(name = "risk_level") val riskLevel: String?,
    @Json(name = "authorization_mode") val authorizationMode: String?,
    @Json(name = "expires_at") val expiresAt: String?
)

data class TransferExecuteRequestDto(
    @Json(name = "inquiry_id") val inquiryId: String,
    @Json(name = "pin") val pin: String,
    @Json(name = "idempotency_key") val idempotencyKey: String
)

data class TransferReceiptDto(
    @Json(name = "idempotency_key") val idempotencyKey: String?,
    @Json(name = "reference_number") val referenceNumber: String?,
    @Json(name = "transaction_date") val transactionDate: String?,
    @Json(name = "source_account_number") val sourceAccountNumber: String?,
    @Json(name = "destination_account_number") val destinationAccountNumber: String?,
    @Json(name = "destination_account_name") val destinationAccountName: String?,
    @Json(name = "amount") val amount: Long?,
    @Json(name = "admin_fee") val adminFee: Long?,
    @Json(name = "total_amount") val totalAmount: Long?,
    @Json(name = "status") val status: String?
)

data class BeneficiaryDto(
    @Json(name = "id") val id: String?,
    @Json(name = "account_number") val accountNumber: String?,
    @Json(name = "account_name") val accountName: String?,
    @Json(name = "bank_code") val bankCode: String?,
    @Json(name = "bank_name") val bankName: String?,
    @Json(name = "is_trusted") val isTrusted: Boolean?
)

data class DailyLimitDto(
    @Json(name = "currency") val currency: String?,
    @Json(name = "limit_amount") val limitAmount: Long?,
    @Json(name = "used_amount") val usedAmount: Long?,
    @Json(name = "remaining_limit") val remainingLimit: Long?
)


data class TransferPolicyDecisionDto(
    @Json(name = "allowed") val allowed: Boolean?,
    @Json(name = "trust_score") val trustScore: Int?,
    @Json(name = "risk_level") val riskLevel: String?,
    @Json(name = "authorization_mode") val authorizationMode: String?,
    @Json(name = "findings") val findings: List<String>?
)
