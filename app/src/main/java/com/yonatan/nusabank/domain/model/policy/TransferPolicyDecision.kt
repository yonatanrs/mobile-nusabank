package com.yonatan.nusabank.domain.model.policy

data class TransferPolicyDecision(
    val riskLevel: TransferRiskLevel,
    val allowInquiry: Boolean,
    val allowExecution: Boolean,
    val title: String,
    val summary: String,
    val requiredAuthorization: String,
    val remainingLimitAfterTransfer: Long,
    val estimatedFee: Long,
    val findings: List<TransferRiskFinding>,
    val trustScore: Int
)

data class TransferRiskFinding(
    val label: String,
    val description: String,
    val severity: TransferRiskLevel
)

enum class TransferRiskLevel(val label: String) {
    LOW("Low risk"),
    MEDIUM("Needs review"),
    HIGH("Extra verification"),
    BLOCKED("Blocked")
}
