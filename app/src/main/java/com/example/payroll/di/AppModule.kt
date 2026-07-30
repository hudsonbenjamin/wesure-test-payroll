package com.example.payroll.di

import android.content.Context
import androidx.room.Room
import com.example.payroll.data.local.PayrollDao
import com.example.payroll.data.local.PayrollDatabase
import com.example.payroll.data.remote.MockPayrollApi
import com.example.payroll.data.remote.PayrollApi
import com.example.payroll.data.repository.PayrollRepository
import com.example.payroll.data.repository.PayrollRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PayrollDatabase =
        Room.databaseBuilder(context, PayrollDatabase::class.java, "payroll.db").build()

    @Provides
    fun provideDao(database: PayrollDatabase): PayrollDao = database.payrollDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class BindingsModule {

    @Binds
    @Singleton
    abstract fun bindPayrollApi(impl: MockPayrollApi): PayrollApi

    @Binds
    @Singleton
    abstract fun bindPayrollRepository(impl: PayrollRepositoryImpl): PayrollRepository
}
