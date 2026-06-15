package com.yonatan.nusabank.data.mock

import com.yonatan.nusabank.domain.model.account.BankAccount
import com.yonatan.nusabank.domain.model.transaction.BankTransaction
import com.yonatan.nusabank.domain.model.transaction.TransactionType
import com.yonatan.nusabank.domain.model.transfer.Beneficiary
import com.yonatan.nusabank.domain.model.transfer.TransferInquiry
import com.yonatan.nusabank.domain.model.transfer.TransferReceipt
import com.yonatan.nusabank.domain.model.transfer.TransferStatus
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object MockBankingData {
    fun beneficiaries() = listOf(
        Beneficiary("B1", "NUSA", "NusaBank", "998877112200", "Shakil Sarwar", true),
        Beneficiary("B2", "BCA", "BCA", "883199221144", "Catherine Cheah", true),
        Beneficiary("B3", "MDR", "Mandiri", "123008877660", "Prambanan Kencana", false),
        Beneficiary("B4", "DBS", "DBS", "773120089001", "Xenren Technology", false)
    )

    fun accounts() = listOf(
        BankAccount("A1", "8840 1102 9981", "Yonatan Ripandra Sinaga", "Nusa Priority Account", "IDR", 128_450_000, 126_900_000),
        BankAccount("A2", "7780 2201 4509", "Yonatan Ripandra Sinaga", "Business Growth Account", "IDR", 52_875_500, 52_000_000),
        BankAccount("A3", "3311 8820 7655", "Yonatan Ripandra Sinaga", "Investment Settlement", "IDR", 219_300_000, 219_300_000)
    )

    fun transactions(accountNumber: String) = listOf(
        BankTransaction("T1", accountNumber, "Incoming Transfer", "PT Mandiri Sekuritas", 18_500_000, TransactionType.CREDIT, "2026-06-14 09:20", "NB2606140920"),
        BankTransaction("T2", accountNumber, "Cloud Subscription", "AWS Singapore", 1_240_000, TransactionType.DEBIT, "2026-06-13 21:10", "NB2606132110"),
        BankTransaction("T3", accountNumber, "Salary Payment", "Silentmode Sdn Bhd", 34_000_000, TransactionType.CREDIT, "2026-06-10 10:05", "NB2606101005"),
        BankTransaction("T4", accountNumber, "QR Payment", "Bluebird Jakarta", 185_000, TransactionType.DEBIT, "2026-06-09 19:42", "NB2606091942"),
        BankTransaction("T5", accountNumber, "Scheduled Transfer", "Family allowance", 2_750_000, TransactionType.DEBIT, "2026-06-08 07:00", "NB2606080700"),
        BankTransaction("T6", accountNumber, "Dividend Credit", "ETF settlement", 4_125_000, TransactionType.CREDIT, "2026-06-07 15:18", "NB2606071518"),
        BankTransaction("T7", accountNumber, "Card Purchase", "Apple Developer Program", 1_650_000, TransactionType.DEBIT, "2026-06-06 12:40", "NB2606061240")
    )

    fun inquiry(source: String, destination: String, bankCode: String, amount: Long, remark: String): TransferInquiry {
        val fee = when (bankCode) {
            "NUSA" -> 0
            "BCA", "MDR" -> 2_500
            else -> 6_500
        }
        val name = when (destination.takeLast(4)) {
            "2200" -> "Shakil Sarwar"
            "1144" -> "Catherine Cheah"
            "7660" -> "Prambanan Kencana"
            else -> "Verified Recipient"
        }
        return TransferInquiry(
            inquiryId = "INQ-${System.currentTimeMillis()}",
            sourceAccountNumber = source,
            destinationAccountNumber = destination,
            destinationAccountName = name,
            bankCode = bankCode,
            amount = amount,
            adminFee = fee,
            totalAmount = amount + fee,
            remark = remark.ifBlank { "Transfer" }
        )
    }

    fun receipt(inquiryId: String): TransferReceipt {
        val now = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date())
        return TransferReceipt(
            idempotencyKey = inquiryId,
            referenceNumber = "NB-${inquiryId.takeLast(8)}",
            transactionDate = now,
            sourceAccountNumber = "8840 1102 9981",
            destinationAccountNumber = "9988 7711 2200",
            destinationAccountName = "Shakil Sarwar",
            amount = 1_500_000,
            adminFee = 0,
            totalAmount = 1_500_000,
            status = TransferStatus.SUCCESS
        )
    }
}
