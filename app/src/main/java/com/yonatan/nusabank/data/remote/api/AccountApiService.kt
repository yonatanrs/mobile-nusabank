package com.yonatan.nusabank.data.remote.api

import com.yonatan.nusabank.data.remote.dto.account.AccountDto
import com.yonatan.nusabank.data.remote.dto.account.AuditEventDto
import com.yonatan.nusabank.data.remote.dto.account.BankingInsightDto
import com.yonatan.nusabank.data.remote.dto.account.CustomerProfileDto
import com.yonatan.nusabank.data.remote.dto.account.DebitCardDto
import com.yonatan.nusabank.data.remote.dto.account.ScheduledTransferDto
import com.yonatan.nusabank.data.remote.dto.account.SecurityChecklistItemDto
import com.yonatan.nusabank.data.remote.dto.account.SmartNotificationDto
import com.yonatan.nusabank.data.remote.dto.account.SpendingCategoryDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AccountApiService {
    @GET("v1/profile") suspend fun getProfile(): CustomerProfileDto
    @GET("v1/accounts") suspend fun getAccounts(): List<AccountDto>
    @GET("v1/accounts/{accountNumber}/balance") suspend fun getBalance(@Path("accountNumber") accountNumber: String): AccountDto
    @GET("v1/insights/summary") suspend fun getInsightSummary(): BankingInsightDto
    @GET("v1/insights/spending") suspend fun getSpendingCategories(): List<SpendingCategoryDto>
    @GET("v1/cards") suspend fun getCards(): List<DebitCardDto>
    @GET("v1/notifications") suspend fun getNotifications(): List<SmartNotificationDto>
    @GET("v1/transfers/scheduled") suspend fun getScheduledTransfers(): List<ScheduledTransferDto>
    @GET("v1/security/checklist") suspend fun getSecurityChecklist(): List<SecurityChecklistItemDto>
    @GET("v1/audit/events") suspend fun getAuditEvents(): List<AuditEventDto>
}
