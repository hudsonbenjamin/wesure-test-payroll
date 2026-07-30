package com.example.payroll.data.repository

import com.example.payroll.data.model.Payroll
import kotlinx.coroutines.flow.Flow

interface PayrollRepository {
    /** Reactive stream of all payrolls, backed by the local database. */
    fun observePayrolls(): Flow<List<Payroll>>

    /** Reactive stream of a single payroll by id. */
    fun observePayroll(id: String): Flow<Payroll?>

    /** Persists a new payroll locally (available offline) and syncs it to the remote. */
    suspend fun createPayroll(payroll: Payroll)

    /** Best-effort sync from the remote source, e.g. on app start. Safe to call while offline. */
    suspend fun refreshFromRemote()
}
