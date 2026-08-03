package com.wesure.payroll.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.wesure.payroll.data.local.entity.EmployeeEntity
import com.wesure.payroll.data.local.entity.PayrollEntity

@Database(
    entities = [PayrollEntity::class, EmployeeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PayrollDatabase : RoomDatabase() {
    abstract fun payrollDao(): PayrollDao
}
