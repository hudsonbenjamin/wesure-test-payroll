package com.example.payroll.data.repository

import com.example.payroll.data.local.PayrollDao
import com.example.payroll.data.local.entity.EmployeeEntity
import com.example.payroll.data.local.entity.PayrollEntity
import com.example.payroll.data.local.entity.PayrollWithEmployees
import com.example.payroll.data.model.Employee
import com.example.payroll.data.model.Payroll
import com.example.payroll.data.remote.PayrollApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Offline-first repository: Room is always the source of truth for the UI,
 * so the screen list/detail work with no connectivity. Writes go to the
 * local database first (so they're visible immediately), and the remote
 * mock is called on a best-effort basis to simulate what a real sync would
 * do. Failures from the mock are swallowed since the local write already
 * succeeded; a production version would instead queue a background sync
 * (e.g. WorkManager) and reconcile conflicts when connectivity returns.
 */
@Singleton
class PayrollRepositoryImpl @Inject constructor(
    private val dao: PayrollDao,
    private val api: PayrollApi
) : PayrollRepository {

    override fun observePayrolls(): Flow<List<Payroll>> =
        dao.observePayrolls().map { entities -> entities.map { it.toDomain() } }

    override fun observePayroll(id: String): Flow<Payroll?> =
        dao.observePayroll(id).map { it?.toDomain() }

    override suspend fun createPayroll(payroll: Payroll) {
        dao.insertPayrollWithEmployees(
            payroll = PayrollEntity(id = payroll.id, creationDate = payroll.creationDate),
            employees = payroll.employees.map { it.toEntity(payroll.id) }
        )
        runCatching { api.createPayroll(payroll) }
    }

    override suspend fun refreshFromRemote() {
        val remotePayrolls = api.fetchPayrolls().getOrNull() ?: return
        remotePayrolls.forEach { payroll ->
            dao.insertPayrollWithEmployees(
                payroll = PayrollEntity(id = payroll.id, creationDate = payroll.creationDate),
                employees = payroll.employees.map { it.toEntity(payroll.id) }
            )
        }
    }
}

private fun PayrollWithEmployees.toDomain(): Payroll = Payroll(
    id = payroll.id,
    creationDate = payroll.creationDate,
    employees = employees.map { it.toDomain() }
)

private fun EmployeeEntity.toDomain(): Employee = Employee(
    id = id,
    name = name,
    wages = wages,
    exempt = exempt
)

private fun Employee.toEntity(payrollId: String): EmployeeEntity = EmployeeEntity(
    id = id,
    payrollId = payrollId,
    name = name,
    wages = wages,
    exempt = exempt
)
