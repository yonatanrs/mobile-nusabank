package com.yonatan.nusabank.presentation.dashboard

import com.yonatan.nusabank.domain.model.account.AuditEvent
import com.yonatan.nusabank.domain.model.account.BankAccount
import com.yonatan.nusabank.domain.model.account.BankingInsightSummary
import com.yonatan.nusabank.domain.model.account.CustomerProfile
import com.yonatan.nusabank.domain.model.account.DebitCard
import com.yonatan.nusabank.domain.model.account.ScheduledTransfer
import com.yonatan.nusabank.domain.model.account.SecurityChecklistItem
import com.yonatan.nusabank.domain.model.account.SmartNotification
import com.yonatan.nusabank.domain.model.account.SpendingCategory
import com.yonatan.nusabank.domain.model.transaction.BankTransaction

data class DashboardUiState(
    val isLoading: Boolean = false,
    val accounts: List<BankAccount> = emptyList(),
    val selectedAccount: BankAccount? = null,
    val transactions: List<BankTransaction> = emptyList(),
    val balanceVisible: Boolean = true,
    val errorMessage: String? = null,
    val securityScore: Int = 92,
    val monthlyIncome: Long = 52_500_000,
    val monthlyExpense: Long = 18_735_000,
    val transferLimitDaily: Long = 100_000_000,
    val transferLimitUsed: Long = 14_500_000,
    val profile: CustomerProfile? = null,
    val insightSummary: BankingInsightSummary? = null,
    val cards: List<DebitCard> = emptyList(),
    val notifications: List<SmartNotification> = emptyList(),
    val scheduledTransfers: List<ScheduledTransfer> = emptyList(),
    val spendingCategories: List<SpendingCategory> = emptyList(),
    val securityChecklist: List<SecurityChecklistItem> = emptyList(),
    val auditEvents: List<AuditEvent> = emptyList(),
    val insights: List<MoneyInsight> = defaultMoneyInsights(),
    val services: List<BankingService> = defaultBankingServices(),
    val smartAlerts: List<SmartAlert> = defaultSmartAlerts()
)

data class MoneyInsight(
    val title: String,
    val value: String,
    val caption: String
)

data class BankingService(
    val name: String,
    val caption: String
)

data class SmartAlert(
    val title: String,
    val description: String,
    val level: AlertLevel
)

enum class AlertLevel { SAFE, INFO, WARNING }

private fun defaultMoneyInsights() = listOf(
    MoneyInsight("Cashflow", "+33.7M", "Healthy this month"),
    MoneyInsight("Top Spend", "Cloud", "AWS and tools"),
    MoneyInsight("Savings", "64%", "Above target")
)

private fun defaultBankingServices() = listOf(
    BankingService("Transfer", "Inquiry and PIN"),
    BankingService("Cards", "Limit and freeze"),
    BankingService("QR Pay", "Scan merchant"),
    BankingService("Bills", "Auto reminder"),
    BankingService("Vault", "Goal saving"),
    BankingService("Invest", "ETF watchlist")
)

private fun defaultSmartAlerts() = listOf(
    SmartAlert("Device trusted", "Android device binding is active", AlertLevel.SAFE),
    SmartAlert("Daily limit healthy", "Rp85.5M transfer limit remaining", AlertLevel.INFO),
    SmartAlert("Large transfer guard", "Extra verification for transfer above Rp25M", AlertLevel.WARNING)
)
