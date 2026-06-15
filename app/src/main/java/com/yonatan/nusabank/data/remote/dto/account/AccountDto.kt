package com.yonatan.nusabank.data.remote.dto.account

import com.squareup.moshi.Json

data class AccountDto(
    @Json(name = "account_id") val accountId: String?,
    @Json(name = "account_number") val accountNumber: String?,
    @Json(name = "account_name") val accountName: String?,
    @Json(name = "product_name") val productName: String?,
    @Json(name = "currency") val currency: String?,
    @Json(name = "balance") val balance: Long?,
    @Json(name = "available_balance") val availableBalance: Long?
)


data class CustomerProfileDto(
    @Json(name = "customer_id") val customerId: String?,
    @Json(name = "full_name") val fullName: String?,
    @Json(name = "segment") val segment: String?,
    @Json(name = "email_masked") val emailMasked: String?,
    @Json(name = "phone_masked") val phoneMasked: String?,
    @Json(name = "kyc_level") val kycLevel: String?,
    @Json(name = "device_trusted") val deviceTrusted: Boolean?,
    @Json(name = "last_login_at") val lastLoginAt: String?,
    @Json(name = "risk_profile") val riskProfile: String?
)

data class DebitCardDto(
    @Json(name = "id") val id: String?,
    @Json(name = "card_number_mask") val cardNumberMask: String?,
    @Json(name = "card_name") val cardName: String?,
    @Json(name = "type") val type: String?,
    @Json(name = "status") val status: String?,
    @Json(name = "daily_limit") val dailyLimit: Long?,
    @Json(name = "monthly_spend") val monthlySpend: Long?,
    @Json(name = "expiry") val expiry: String?,
    @Json(name = "can_freeze") val canFreeze: Boolean?
)

data class SmartNotificationDto(
    @Json(name = "id") val id: String?,
    @Json(name = "title") val title: String?,
    @Json(name = "description") val description: String?,
    @Json(name = "category") val category: String?,
    @Json(name = "priority") val priority: String?,
    @Json(name = "created_at") val createdAt: String?,
    @Json(name = "read") val read: Boolean?
)

data class ScheduledTransferDto(
    @Json(name = "id") val id: String?,
    @Json(name = "source_account_number") val sourceAccountNumber: String?,
    @Json(name = "destination_account_number") val destinationAccountNumber: String?,
    @Json(name = "destination_account_name") val destinationAccountName: String?,
    @Json(name = "bank_code") val bankCode: String?,
    @Json(name = "amount") val amount: Long?,
    @Json(name = "frequency") val frequency: String?,
    @Json(name = "next_run_at") val nextRunAt: String?,
    @Json(name = "status") val status: String?
)

data class SpendingCategoryDto(
    @Json(name = "category") val category: String?,
    @Json(name = "amount") val amount: Long?,
    @Json(name = "percentage") val percentage: Int?,
    @Json(name = "tone") val tone: String?
)

data class SecurityChecklistItemDto(
    @Json(name = "title") val title: String?,
    @Json(name = "description") val description: String?,
    @Json(name = "status") val status: String?,
    @Json(name = "score_impact") val scoreImpact: Int?
)

data class BankingInsightDto(
    @Json(name = "currency") val currency: String?,
    @Json(name = "total_balance") val totalBalance: Long?,
    @Json(name = "monthly_income") val monthlyIncome: Long?,
    @Json(name = "monthly_expense") val monthlyExpense: Long?,
    @Json(name = "available_daily_limit") val availableDailyLimit: Long?,
    @Json(name = "financial_health_score") val financialHealthScore: Int?,
    @Json(name = "smart_message") val smartMessage: String?
)

data class AuditEventDto(
    @Json(name = "id") val id: String?,
    @Json(name = "event_type") val eventType: String?,
    @Json(name = "title") val title: String?,
    @Json(name = "description") val description: String?,
    @Json(name = "risk_level") val riskLevel: String?,
    @Json(name = "created_at") val createdAt: String?
)
