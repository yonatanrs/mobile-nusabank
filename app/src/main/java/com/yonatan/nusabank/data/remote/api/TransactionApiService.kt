package com.yonatan.nusabank.data.remote.api

import com.yonatan.nusabank.data.remote.dto.transaction.TransactionDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TransactionApiService {
    @GET("v1/accounts/{accountNumber}/transactions")
    suspend fun getTransactions(
        @Path("accountNumber") accountNumber: String,
        @Query("from_date") fromDate: String,
        @Query("to_date") toDate: String,
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): List<TransactionDto>
}
