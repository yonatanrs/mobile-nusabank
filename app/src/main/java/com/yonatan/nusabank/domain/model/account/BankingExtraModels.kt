package com.yonatan.nusabank.domain.model.account

data class CustomerProfile(
    val customerId: String,
    val fullName: String,
    val segment: String,
    val emailMasked: String,
    val phoneMasked: String,
    val kycLevel: String,
    val deviceTrusted: Boolean,
    val lastLoginAt: String,
    val riskProfile: String
)

data class DebitCard(
    val id: String,
    val cardNumberMask: String,
    val cardName: String,
    val type: String,
    val status: String,
    val dailyLimit: Long,
    val monthlySpend: Long,
    val expiry: String,
    val canFreeze: Boolean
)

data class SmartNotification(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val priority: String,
    val createdAt: String,
    val read: Boolean
)

data class ScheduledTransfer(
    val id: String,
    val sourceAccountNumber: String,
    val destinationAccountNumber: String,
    val destinationAccountName: String,
    val bankCode: String,
    val amount: Long,
    val frequency: String,
    val nextRunAt: String,
    val status: String
)

data class SpendingCategory(
    val category: String,
    val amount: Long,
    val percentage: Int,
    val tone: String
)

data class SecurityChecklistItem(
    val title: String,
    val description: String,
    val status: String,
    val scoreImpact: Int
)

data class BankingInsightSummary(
    val currency: String,
    val totalBalance: Long,
    val monthlyIncome: Long,
    val monthlyExpense: Long,
    val availableDailyLimit: Long,
    val financialHealthScore: Int,
    val smartMessage: String
)

data class AuditEvent(
    val id: String,
    val eventType: String,
    val title: String,
    val description: String,
    val riskLevel: String,
    val createdAt: String
)
