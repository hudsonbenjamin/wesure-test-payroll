package com.example.payroll.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class PayrollTest {

    @Test
    fun `wages at or under 1000 have no tax`() {
        val employee = Employee("1", "Sarah Mitchell", 900.0, exempt = false)
        assertEquals(0.0, employee.taxes, 0.0)
        assertEquals(900.0, employee.netTotal, 0.0)
    }

    @Test
    fun `exempt employee has no tax regardless of wages`() {
        val employee = Employee("2", "James Caldwell", 1900.0, exempt = true)
        assertEquals(0.0, employee.taxes, 0.0)
        assertEquals(1900.0, employee.netTotal, 0.0)
    }

    @Test
    fun `non-exempt wages over 1000 are taxed at 5 percent`() {
        val employee = Employee("3", "Laura Nguyen", 2000.0, exempt = false)
        assertEquals(100.0, employee.taxes, 0.0)
        assertEquals(1900.0, employee.netTotal, 0.0)
    }

    @Test
    fun `wages exactly at 1000 are not taxed (strictly greater than rule)`() {
        val employee = Employee("4", "Edge Case", 1000.0, exempt = false)
        assertEquals(0.0, employee.taxes, 0.0)
    }

    @Test
    fun `payroll summary matches the spec example`() {
        val payroll = Payroll(
            id = "p1",
            creationDate = 0L,
            employees = listOf(
                Employee("1", "Sarah Mitchell", 900.0, exempt = false),
                Employee("2", "James Caldwell", 1900.0, exempt = true),
                Employee("3", "Laura Nguyen", 2000.0, exempt = false)
            )
        )

        assertEquals(3, payroll.employeeCount)
        assertEquals(4800.0, payroll.totalWages, 0.0)
        assertEquals(100.0, payroll.totalTaxes, 0.0)
        assertEquals(4700.0, payroll.totalNet, 0.0)
    }
}
