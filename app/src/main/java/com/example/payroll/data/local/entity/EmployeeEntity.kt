package com.example.payroll.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "employees",
    foreignKeys = [
        ForeignKey(
            entity = PayrollEntity::class,
            parentColumns = ["id"],
            childColumns = ["payrollId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    primaryKeys = ["id"],
    indices = [Index("payrollId")]
)
data class EmployeeEntity(
    val id: String,
    val payrollId: String,
    val name: String,
    val wages: Double,
    val exempt: Boolean
)
