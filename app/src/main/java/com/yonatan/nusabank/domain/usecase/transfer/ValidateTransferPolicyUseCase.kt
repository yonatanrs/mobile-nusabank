package com.yonatan.nusabank.domain.usecase.transfer

import com.yonatan.nusabank.domain.model.policy.TransferPolicyDecision
import com.yonatan.nusabank.domain.model.policy.TransferRiskFinding
import com.yonatan.nusabank.domain.model.policy.TransferRiskLevel
import javax.inject.Inject

class ValidateTransferPolicyUseCase @Inject constructor() {
    operator fun invoke(
        sourceAccountNumber: String,
        sourceAvailableBalance: Long,
        destinationAccountNumber: String,
        bankCode: String,
        amount: Long,
        remark: String,
        isTrustedBeneficiary: Boolean,
        transferMode: String,
        scheduleDate: String,
        dailyLimit: Long,
        usedLimit: Long
    ): TransferPolicyDecision {
        val findings = mutableListOf<TransferRiskFinding>()
        val remainingToday = dailyLimit - usedLimit
        val estimatedFee = if (bankCode.equals("NUSA", ignoreCase = true)) 0L else 2_500L
        val totalDebit = amount + estimatedFee

        fun add(label: String, description: String, severity: TransferRiskLevel) {
            findings += TransferRiskFinding(label, description, severity)
        }

        when {
            sourceAccountNumber.isBlank() -> add("Source account", "Source account must be selected before transfer inquiry.", TransferRiskLevel.BLOCKED)
            destinationAccountNumber.filter { it.isDigit() }.length < 8 -> add("Destination account", "Destination account number is too short for banking validation.", TransferRiskLevel.BLOCKED)
            amount < 10_000 -> add("Minimum amount", "Minimum transfer is Rp10.000.", TransferRiskLevel.BLOCKED)
            totalDebit > sourceAvailableBalance -> add("Insufficient balance", "Total debit is higher than available balance.", TransferRiskLevel.BLOCKED)
            totalDebit > remainingToday -> add("Daily limit", "Total debit is higher than today's remaining transfer limit.", TransferRiskLevel.BLOCKED)
        }

        if (!isTrustedBeneficiary) {
            add("New beneficiary", "Receiver is not in trusted beneficiary list. Additional attention is recommended.", TransferRiskLevel.MEDIUM)
        }

        if (amount >= 25_000_000) {
            add("High amount", "Transfer amount is above Rp25.000.000 and requires enhanced verification.", TransferRiskLevel.HIGH)
        } else if (amount >= 10_000_000) {
            add("Medium amount", "Transfer amount is above Rp10.000.000 and should be reviewed carefully.", TransferRiskLevel.MEDIUM)
        }

        if (!bankCode.equals("NUSA", ignoreCase = true)) {
            add("Interbank transfer", "Receiver bank is outside NusaBank, so interbank fee and clearing validation apply.", TransferRiskLevel.MEDIUM)
        }

        if (transferMode != "REAL_TIME" && (scheduleDate.isBlank() || scheduleDate.equals("Today", ignoreCase = true))) {
            add("Schedule date", "Scheduled or recurring transfer must have a future execution date.", TransferRiskLevel.BLOCKED)
        }

        val riskyKeywords = listOf("crypto", "urgent", "loan", "investment", "pin", "password")
        if (riskyKeywords.any { remark.contains(it, ignoreCase = true) }) {
            add("Remark review", "Remark contains sensitive or high-risk wording. Verify receiver identity first.", TransferRiskLevel.MEDIUM)
        }

        if (findings.none { it.severity == TransferRiskLevel.BLOCKED || it.severity == TransferRiskLevel.HIGH || it.severity == TransferRiskLevel.MEDIUM }) {
            add("Trusted route", "Receiver, amount, limit, and authorization policy look normal.", TransferRiskLevel.LOW)
        }

        val risk = when {
            findings.any { it.severity == TransferRiskLevel.BLOCKED } -> TransferRiskLevel.BLOCKED
            findings.any { it.severity == TransferRiskLevel.HIGH } -> TransferRiskLevel.HIGH
            findings.any { it.severity == TransferRiskLevel.MEDIUM } -> TransferRiskLevel.MEDIUM
            else -> TransferRiskLevel.LOW
        }

        val trustScore = (100
            - findings.count { it.severity == TransferRiskLevel.MEDIUM } * 14
            - findings.count { it.severity == TransferRiskLevel.HIGH } * 28
            - findings.count { it.severity == TransferRiskLevel.BLOCKED } * 60
        ).coerceIn(0, 100)

        return TransferPolicyDecision(
            riskLevel = risk,
            allowInquiry = risk != TransferRiskLevel.BLOCKED,
            allowExecution = risk != TransferRiskLevel.BLOCKED,
            title = when (risk) {
                TransferRiskLevel.LOW -> "Ready for secure inquiry"
                TransferRiskLevel.MEDIUM -> "Review recommended"
                TransferRiskLevel.HIGH -> "Extra verification required"
                TransferRiskLevel.BLOCKED -> "Transfer cannot continue"
            },
            summary = when (risk) {
                TransferRiskLevel.LOW -> "All core banking checks passed with low operational risk."
                TransferRiskLevel.MEDIUM -> "The transfer is allowed, but receiver, bank, or amount needs careful review."
                TransferRiskLevel.HIGH -> "The transfer is allowed only after strong user verification and final confirmation."
                TransferRiskLevel.BLOCKED -> "A mandatory policy check failed. Fix the transfer details before continuing."
            },
            requiredAuthorization = when (risk) {
                TransferRiskLevel.LOW -> "PIN"
                TransferRiskLevel.MEDIUM -> "PIN + receiver review"
                TransferRiskLevel.HIGH -> "PIN + enhanced confirmation"
                TransferRiskLevel.BLOCKED -> "Not available"
            },
            remainingLimitAfterTransfer = (remainingToday - totalDebit).coerceAtLeast(0L),
            estimatedFee = estimatedFee,
            findings = findings,
            trustScore = trustScore
        )
    }
}
