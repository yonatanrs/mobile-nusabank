package com.yonatan.nusabank.data.mapper

import com.yonatan.nusabank.data.local.entity.AccountEntity
import com.yonatan.nusabank.data.local.entity.TransactionEntity
import com.yonatan.nusabank.data.remote.dto.account.AuditEventDto
import com.yonatan.nusabank.data.remote.dto.account.BankingInsightDto
import com.yonatan.nusabank.data.remote.dto.account.CustomerProfileDto
import com.yonatan.nusabank.data.remote.dto.account.DebitCardDto
import com.yonatan.nusabank.data.remote.dto.account.ScheduledTransferDto
import com.yonatan.nusabank.data.remote.dto.account.SecurityChecklistItemDto
import com.yonatan.nusabank.data.remote.dto.account.SmartNotificationDto
import com.yonatan.nusabank.data.remote.dto.account.SpendingCategoryDto
import com.yonatan.nusabank.domain.model.account.AuditEvent
import com.yonatan.nusabank.domain.model.account.BankingInsightSummary
import com.yonatan.nusabank.domain.model.account.CustomerProfile
import com.yonatan.nusabank.domain.model.account.DebitCard
import com.yonatan.nusabank.domain.model.account.ScheduledTransfer
import com.yonatan.nusabank.domain.model.account.SecurityChecklistItem
import com.yonatan.nusabank.domain.model.account.SmartNotification
import com.yonatan.nusabank.domain.model.account.SpendingCategory
import com.yonatan.nusabank.data.remote.dto.account.AccountDto
import com.yonatan.nusabank.data.remote.dto.transaction.TransactionDto
import com.yonatan.nusabank.data.remote.dto.transfer.BeneficiaryDto
import com.yonatan.nusabank.data.remote.dto.transfer.DailyLimitDto
import com.yonatan.nusabank.data.remote.dto.transfer.TransferInquiryResponseDto
import com.yonatan.nusabank.data.remote.dto.transfer.TransferReceiptDto
import com.yonatan.nusabank.domain.model.account.BankAccount
import com.yonatan.nusabank.domain.model.transaction.BankTransaction
import com.yonatan.nusabank.domain.model.transaction.TransactionType
import com.yonatan.nusabank.domain.model.transfer.Beneficiary
import com.yonatan.nusabank.domain.model.transfer.DailyLimit
import com.yonatan.nusabank.domain.model.transfer.TransferInquiry
import com.yonatan.nusabank.domain.model.transfer.TransferReceipt
import com.yonatan.nusabank.domain.model.transfer.TransferStatus

fun AccountDto.toDomain(): BankAccount = BankAccount(
    accountId = accountId.orEmpty(),
    accountNumber = accountNumber.orEmpty(),
    accountName = accountName.orEmpty(),
    productName = productName.orEmpty(),
    currency = currency ?: "IDR",
    balance = balance ?: 0L,
    availableBalance = availableBalance ?: 0L
)

fun AccountDto.toEntity(lastUpdated: Long): AccountEntity = toDomain().toEntity(lastUpdated)

fun BankAccount.toEntity(lastUpdated: Long): AccountEntity = AccountEntity(
    accountNumber = accountNumber,
    accountId = accountId,
    accountName = accountName,
    productName = productName,
    currency = currency,
    balance = balance,
    availableBalance = availableBalance,
    lastUpdated = lastUpdated
)

fun AccountEntity.toDomain(): BankAccount = BankAccount(
    accountId = accountId,
    accountNumber = accountNumber,
    accountName = accountName,
    productName = productName,
    currency = currency,
    balance = balance,
    availableBalance = availableBalance
)

fun TransactionDto.toDomain(): BankTransaction = BankTransaction(
    transactionId = transactionId.orEmpty(),
    accountNumber = accountNumber.orEmpty(),
    title = title.orEmpty(),
    description = description.orEmpty(),
    amount = amount ?: 0L,
    type = if (type.equals("CREDIT", ignoreCase = true)) TransactionType.CREDIT else TransactionType.DEBIT,
    transactionDate = transactionDate.orEmpty(),
    referenceNumber = referenceNumber.orEmpty()
)

fun BankTransaction.toEntity(): TransactionEntity = TransactionEntity(
    transactionId = transactionId,
    accountNumber = accountNumber,
    title = title,
    description = description,
    amount = amount,
    type = type.name,
    transactionDate = transactionDate,
    referenceNumber = referenceNumber
)

fun TransactionEntity.toDomain(): BankTransaction = BankTransaction(
    transactionId = transactionId,
    accountNumber = accountNumber,
    title = title,
    description = description,
    amount = amount,
    type = TransactionType.valueOf(type),
    transactionDate = transactionDate,
    referenceNumber = referenceNumber
)

fun TransferInquiryResponseDto.toDomain(): TransferInquiry = TransferInquiry(
    inquiryId = inquiryId.orEmpty(),
    sourceAccountNumber = sourceAccountNumber.orEmpty(),
    destinationAccountNumber = destinationAccountNumber.orEmpty(),
    destinationAccountName = destinationAccountName.orEmpty(),
    bankCode = bankCode.orEmpty(),
    amount = amount ?: 0L,
    adminFee = adminFee ?: 0L,
    totalAmount = totalAmount ?: 0L,
    remark = remark.orEmpty(),
    trustScore = trustScore ?: 0,
    riskLevel = riskLevel ?: "LOW",
    authorizationMode = authorizationMode ?: "PIN",
    expiresAt = expiresAt.orEmpty()
)

fun TransferReceiptDto.toDomain(): TransferReceipt = TransferReceipt(
    idempotencyKey = idempotencyKey.orEmpty(),
    referenceNumber = referenceNumber.orEmpty(),
    transactionDate = transactionDate.orEmpty(),
    sourceAccountNumber = sourceAccountNumber.orEmpty(),
    destinationAccountNumber = destinationAccountNumber.orEmpty(),
    destinationAccountName = destinationAccountName.orEmpty(),
    amount = amount ?: 0L,
    adminFee = adminFee ?: 0L,
    totalAmount = totalAmount ?: 0L,
    status = runCatching { TransferStatus.valueOf(status ?: "PENDING") }.getOrDefault(TransferStatus.PENDING)
)


fun BeneficiaryDto.toDomain(): Beneficiary = Beneficiary(
    id = id.orEmpty(),
    bankCode = bankCode.orEmpty(),
    bankName = bankName.orEmpty(),
    accountNumber = accountNumber.orEmpty(),
    accountName = accountName.orEmpty(),
    isFavorite = isTrusted == true
)

fun DailyLimitDto.toDomain(): DailyLimit = DailyLimit(
    currency = currency ?: "IDR",
    limitAmount = limitAmount ?: 0L,
    usedAmount = usedAmount ?: 0L,
    remainingLimit = remainingLimit ?: 0L
)


fun CustomerProfileDto.toDomain(): CustomerProfile = CustomerProfile(
    customerId = customerId.orEmpty(),
    fullName = fullName.orEmpty(),
    segment = segment.orEmpty(),
    emailMasked = emailMasked.orEmpty(),
    phoneMasked = phoneMasked.orEmpty(),
    kycLevel = kycLevel.orEmpty(),
    deviceTrusted = deviceTrusted == true,
    lastLoginAt = lastLoginAt.orEmpty(),
    riskProfile = riskProfile.orEmpty()
)

fun DebitCardDto.toDomain(): DebitCard = DebitCard(
    id = id.orEmpty(),
    cardNumberMask = cardNumberMask.orEmpty(),
    cardName = cardName.orEmpty(),
    type = type.orEmpty(),
    status = status.orEmpty(),
    dailyLimit = dailyLimit ?: 0L,
    monthlySpend = monthlySpend ?: 0L,
    expiry = expiry.orEmpty(),
    canFreeze = canFreeze == true
)

fun SmartNotificationDto.toDomain(): SmartNotification = SmartNotification(
    id = id.orEmpty(),
    title = title.orEmpty(),
    description = description.orEmpty(),
    category = category.orEmpty(),
    priority = priority.orEmpty(),
    createdAt = createdAt.orEmpty(),
    read = read == true
)

fun ScheduledTransferDto.toDomain(): ScheduledTransfer = ScheduledTransfer(
    id = id.orEmpty(),
    sourceAccountNumber = sourceAccountNumber.orEmpty(),
    destinationAccountNumber = destinationAccountNumber.orEmpty(),
    destinationAccountName = destinationAccountName.orEmpty(),
    bankCode = bankCode.orEmpty(),
    amount = amount ?: 0L,
    frequency = frequency.orEmpty(),
    nextRunAt = nextRunAt.orEmpty(),
    status = status.orEmpty()
)

fun SpendingCategoryDto.toDomain(): SpendingCategory = SpendingCategory(
    category = category.orEmpty(),
    amount = amount ?: 0L,
    percentage = percentage ?: 0,
    tone = tone.orEmpty()
)

fun SecurityChecklistItemDto.toDomain(): SecurityChecklistItem = SecurityChecklistItem(
    title = title.orEmpty(),
    description = description.orEmpty(),
    status = status.orEmpty(),
    scoreImpact = scoreImpact ?: 0
)

fun BankingInsightDto.toDomain(): BankingInsightSummary = BankingInsightSummary(
    currency = currency ?: "IDR",
    totalBalance = totalBalance ?: 0L,
    monthlyIncome = monthlyIncome ?: 0L,
    monthlyExpense = monthlyExpense ?: 0L,
    availableDailyLimit = availableDailyLimit ?: 0L,
    financialHealthScore = financialHealthScore ?: 0,
    smartMessage = smartMessage.orEmpty()
)

fun AuditEventDto.toDomain(): AuditEvent = AuditEvent(
    id = id.orEmpty(),
    eventType = eventType.orEmpty(),
    title = title.orEmpty(),
    description = description.orEmpty(),
    riskLevel = riskLevel.orEmpty(),
    createdAt = createdAt.orEmpty()
)
