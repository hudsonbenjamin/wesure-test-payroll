package com.example.payroll.data.remote

import com.example.payroll.data.model.Employee
import com.example.payroll.data.model.Payroll
import kotlinx.coroutines.delay
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Mock implementation of [PayrollApi]. Simulates latency and seeds the app
 * with the sample payroll from the spec so the list isn't empty on first
 * launch. Real network failures (timeouts, no connectivity, 5xx, etc.)
 * would surface here as a failed [Result]; the repository already treats
 * remote calls as best-effort since Room is the source of truth for the UI.
 */
@Singleton
class MockPayrollApi @Inject constructor() : PayrollApi {

    private val seedPayrolls = listOf(
        Payroll(
            id = UUID.randomUUID().toString(),
            creationDate = System.currentTimeMillis(),
            employees = listOf(
                Employee(UUID.randomUUID().toString(), "Sarah Mitchell", 900.0, exempt = false),
                Employee(UUID.randomUUID().toString(), "James Caldwell", 1900.0, exempt = true),
                Employee(UUID.randomUUID().toString(), "Laura Nguyen", 2000.0, exempt = false)
            )
        )
    )

    override suspend fun fetchPayrolls(): Result<List<Payroll>> {
        simulateNetwork()
        return Result.success(seedPayrolls)
    }

    override suspend fun createPayroll(payroll: Payroll): Result<Payroll> {
        simulateNetwork()
        return Result.success(payroll)
    }

    private suspend fun simulateNetwork() = delay(300)
}
