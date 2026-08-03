package com.wesure.payroll.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import com.wesure.payroll.data.local.entity.EmployeeEntity;
import com.wesure.payroll.data.local.entity.PayrollEntity;
import com.wesure.payroll.data.local.entity.PayrollWithEmployees;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ$\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0097@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\'J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u000fH\'\u00a8\u0006\u0014"}, d2 = {"Lcom/wesure/payroll/data/local/PayrollDao;", "", "insertEmployees", "", "employees", "", "Lcom/wesure/payroll/data/local/entity/EmployeeEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPayroll", "payroll", "Lcom/wesure/payroll/data/local/entity/PayrollEntity;", "(Lcom/wesure/payroll/data/local/entity/PayrollEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPayrollWithEmployees", "(Lcom/wesure/payroll/data/local/entity/PayrollEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observePayroll", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wesure/payroll/data/local/entity/PayrollWithEmployees;", "payrollId", "", "observePayrolls", "app_debug"})
@androidx.room.Dao()
public abstract interface PayrollDao {
    
    @androidx.room.Transaction()
    @androidx.room.Query(value = "SELECT * FROM payrolls ORDER BY creationDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.wesure.payroll.data.local.entity.PayrollWithEmployees>> observePayrolls();
    
    @androidx.room.Transaction()
    @androidx.room.Query(value = "SELECT * FROM payrolls WHERE id = :payrollId")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.wesure.payroll.data.local.entity.PayrollWithEmployees> observePayroll(@org.jetbrains.annotations.NotNull()
    java.lang.String payrollId);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertPayroll(@org.jetbrains.annotations.NotNull()
    com.wesure.payroll.data.local.entity.PayrollEntity payroll, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertEmployees(@org.jetbrains.annotations.NotNull()
    java.util.List<com.wesure.payroll.data.local.entity.EmployeeEntity> employees, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertPayrollWithEmployees(@org.jetbrains.annotations.NotNull()
    com.wesure.payroll.data.local.entity.PayrollEntity payroll, @org.jetbrains.annotations.NotNull()
    java.util.List<com.wesure.payroll.data.local.entity.EmployeeEntity> employees, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object insertPayrollWithEmployees(@org.jetbrains.annotations.NotNull()
        com.wesure.payroll.data.local.PayrollDao $this, @org.jetbrains.annotations.NotNull()
        com.wesure.payroll.data.local.entity.PayrollEntity payroll, @org.jetbrains.annotations.NotNull()
        java.util.List<com.wesure.payroll.data.local.entity.EmployeeEntity> employees, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
    }
}