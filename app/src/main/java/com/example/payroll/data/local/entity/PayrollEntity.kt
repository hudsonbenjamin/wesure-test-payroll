package com.example.payroll.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "payrolls")
data class PayrollEntity(
    @PrimaryKey val id: String,
    val creationDate: Long
)
