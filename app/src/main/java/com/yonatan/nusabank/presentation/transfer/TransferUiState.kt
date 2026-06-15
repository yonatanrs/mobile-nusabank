package com.yonatan.nusabank.presentation.transfer

import com.yonatan.nusabank.domain.model.transfer.Beneficiary
import com.yonatan.nusabank.domain.model.transfer.TransferInquiry
import com.yonatan.nusabank.domain.model.transfer.TransferReceipt
import com.yonatan.nusabank.domain.model.policy.TransferPolicyDecision
import java.util.UUID

data class TransferUiState(
    val sourceAccountNumber: String = "8899001122",
    val destinationAccountNumber: String = "7001234567",
    val bankCode: String = "NUSA",
    val amount: String = "1500000",
    val remark: String = "Project payment",
    val pin: String = "",
    val idempotencyKey: String = UUID.randomUUID().toString(),
    val transferMode: TransferMode = TransferMode.REAL_TIME,
    val scheduleDate: String = "Today",
    val saveBeneficiary: Boolean = true,
    val inquiry: TransferInquiry? = null,
    val receipt: TransferReceipt? = null,
    val beneficiaries: List<Beneficiary> = defaultBeneficiaries(),
    val selectedBeneficiary: Beneficiary? = defaultBeneficiaries().first(),
    val sourceAvailableBalance: Long = 124_500_000,
    val dailyLimit: Long = 100_000_000,
    val usedLimit: Long = 12_500_000,
    val riskLevel: RiskLevel = RiskLevel.LOW,
    val policyDecision: TransferPolicyDecision? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val step: TransferStep = TransferStep.FORM
)

enum class TransferStep { FORM, CONFIRMATION, PIN, RECEIPT }

enum class TransferMode(val label: String, val caption: String) {
    REAL_TIME("Realtime", "Instant transfer"),
    SCHEDULED("Scheduled", "Send later"),
    RECURRING("Recurring", "Monthly plan")
}

enum class RiskLevel(val label: String) { LOW("Low risk"), MEDIUM("Needs review"), HIGH("Extra verification") }

fun defaultBeneficiaries() = listOf(
    Beneficiary("ben-001", "NUSA", "NusaBank", "7001234567", "Nusa Digital Partner", true),
    Beneficiary("ben-002", "BCA", "Bank Central Asia", "9876543210", "PT Alpha Kreatif Teknologi", true),
    Beneficiary("ben-003", "MANDIRI", "Bank Mandiri", "8111222333", "Dewi Larasati", false)
)
