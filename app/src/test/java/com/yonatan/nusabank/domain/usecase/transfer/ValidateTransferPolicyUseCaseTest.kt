package com.yonatan.nusabank.domain.usecase.transfer

import com.yonatan.nusabank.domain.model.policy.TransferRiskLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidateTransferPolicyUseCaseTest {
    private val useCase = ValidateTransferPolicyUseCase()

    @Test
    fun trustedSmallTransfer_isAllowedLowRisk() {
        val result = useCase(
            sourceAccountNumber = "884011029981",
            sourceAvailableBalance = 50_000_000,
            destinationAccountNumber = "998877112200",
            bankCode = "NUSA",
            amount = 1_500_000,
            remark = "Project payment",
            isTrustedBeneficiary = true,
            transferMode = "REAL_TIME",
            scheduleDate = "Today",
            dailyLimit = 100_000_000,
            usedLimit = 14_500_000
        )

        assertTrue(result.allowInquiry)
        assertEquals(TransferRiskLevel.LOW, result.riskLevel)
    }

    @Test
    fun transferAboveAvailableBalance_isBlocked() {
        val result = useCase(
            sourceAccountNumber = "884011029981",
            sourceAvailableBalance = 1_000_000,
            destinationAccountNumber = "998877112200",
            bankCode = "NUSA",
            amount = 2_000_000,
            remark = "Payment",
            isTrustedBeneficiary = true,
            transferMode = "REAL_TIME",
            scheduleDate = "Today",
            dailyLimit = 100_000_000,
            usedLimit = 0
        )

        assertFalse(result.allowInquiry)
        assertEquals(TransferRiskLevel.BLOCKED, result.riskLevel)
    }

    @Test
    fun newInterbankHighAmount_requiresExtraVerification() {
        val result = useCase(
            sourceAccountNumber = "884011029981",
            sourceAvailableBalance = 90_000_000,
            destinationAccountNumber = "883199221144",
            bankCode = "BCA",
            amount = 30_000_000,
            remark = "Invoice",
            isTrustedBeneficiary = false,
            transferMode = "REAL_TIME",
            scheduleDate = "Today",
            dailyLimit = 100_000_000,
            usedLimit = 0
        )

        assertTrue(result.allowInquiry)
        assertEquals(TransferRiskLevel.HIGH, result.riskLevel)
    }
}
