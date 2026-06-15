package com.yonatan.nusabank.core.di

import android.content.Context
import androidx.room.Room
import com.yonatan.nusabank.core.common.Constants
import com.yonatan.nusabank.data.local.database.NusaBankDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NusaBankDatabase = Room.databaseBuilder(
        context,
        NusaBankDatabase::class.java,
        Constants.DATABASE_NAME
    ).fallbackToDestructiveMigration().build()

    @Provides fun provideAccountDao(db: NusaBankDatabase) = db.accountDao()
    @Provides fun provideTransactionDao(db: NusaBankDatabase) = db.transactionDao()
}
