package com.example.payroll.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.payroll.data.local.entity.EmployeeEntity
import com.example.payroll.data.local.entity.PayrollEntity
import com.example.payroll.data.local.entity.PayrollWithEmployees
import kotlinx.coroutines.flow.Flow

@Dao
interface PayrollDao {

    @Transaction
    @Query("SELECT * FROM payrolls ORDER BY creationDate DESC")
    fun observePayrolls(): Flow<List<PayrollWithEmployees>>

    @Transaction
    @Query("SELECT * FROM payrolls WHERE id = :payrollId")
    fun observePayroll(payrollId: String): Flow<PayrollWithEmployees?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPayroll(payroll: PayrollEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmployees(employees: List<EmployeeEntity>)

    @Transaction
    suspend fun insertPayrollWithEmployees(payroll: PayrollEntity, employees: List<EmployeeEntity>) {
        insertPayroll(payroll)
        insertEmployees(employees)
    }
}
