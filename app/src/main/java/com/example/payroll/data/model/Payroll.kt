package com.example.payroll.data.model

/**
 * Domain model for a single employee within a payroll.
 *
 * Tax rule: if wages > 1000 and the employee is not exempt, 5% of wages
 * is withheld as tax. Otherwise no tax applies.
 */
data class Employee(
    val id: String,
    val name: String,
    val wages: Double,
    val exempt: Boolean
) {
    val taxes: Double
        get() = if (!exempt && wages > 1000.0) wages * TAX_RATE else 0.0

    val netTotal: Double
        get() = wages - taxes

    companion object {
        private const val TAX_RATE = 0.05
    }
}

/**
 * Domain model for a payroll: a creation date plus one or more employees.
 */
data class Payroll(
    val id: String,
    val creationDate: Long,
    val employees: List<Employee>
) {
    val employeeCount: Int get() = employees.size
    val totalWages: Double get() = employees.sumOf { it.wages }
    val totalTaxes: Double get() = employees.sumOf { it.taxes }
    val totalNet: Double get() = employees.sumOf { it.netTotal }
}
