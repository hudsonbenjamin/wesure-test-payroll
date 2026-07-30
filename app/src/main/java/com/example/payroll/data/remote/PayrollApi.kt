package com.example.payroll.data.remote

import com.example.payroll.data.model.Payroll

/**
 * Abstraction over the payroll backend. A production implementation would
 * talk to a REST/GraphQL service (e.g. via Retrofit or Ktor). For this
 * exercise there is no real backend, so [MockPayrollApi] simulates network
 * latency and returns canned/echoed data. Because [PayrollRepository]
 * depends only on this interface, swapping in a real client later requires
 * no changes to the UI or database layers.
 */
interface PayrollApi {
    suspend fun fetchPayrolls(): Result<List<Payroll>>
    suspend fun createPayroll(payroll: Payroll): Result<Payroll>
}
