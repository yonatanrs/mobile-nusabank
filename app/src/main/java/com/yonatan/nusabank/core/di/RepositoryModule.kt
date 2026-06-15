package com.yonatan.nusabank.core.di

import com.yonatan.nusabank.data.repository.AccountRepositoryImpl
import com.yonatan.nusabank.data.repository.AuthRepositoryImpl
import com.yonatan.nusabank.data.repository.TransactionRepositoryImpl
import com.yonatan.nusabank.data.repository.TransferRepositoryImpl
import com.yonatan.nusabank.domain.repository.AccountRepository
import com.yonatan.nusabank.domain.repository.AuthRepository
import com.yonatan.nusabank.domain.repository.TransactionRepository
import com.yonatan.nusabank.domain.repository.TransferRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
    @Binds @Singleton abstract fun bindAccountRepository(impl: AccountRepositoryImpl): AccountRepository
    @Binds @Singleton abstract fun bindTransactionRepository(impl: TransactionRepositoryImpl): TransactionRepository
    @Binds @Singleton abstract fun bindTransferRepository(impl: TransferRepositoryImpl): TransferRepository
}
