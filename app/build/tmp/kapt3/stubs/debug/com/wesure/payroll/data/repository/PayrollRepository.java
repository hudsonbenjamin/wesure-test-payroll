package com.wesure.payroll.data.repository;

import com.wesure.payroll.data.model.Payroll;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\u0006\u0010\t\u001a\u00020\nH&J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\bH&J\u000e\u0010\r\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f"}, d2 = {"Lcom/wesure/payroll/data/repository/PayrollRepository;", "", "createPayroll", "", "payroll", "Lcom/wesure/payroll/data/model/Payroll;", "(Lcom/wesure/payroll/data/model/Payroll;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observePayroll", "Lkotlinx/coroutines/flow/Flow;", "id", "", "observePayrolls", "", "refreshFromRemote", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface PayrollRepository {
    
    /**
     * Reactive stream of all payrolls, backed by the local database.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.wesure.payroll.data.model.Payroll>> observePayrolls();
    
    /**
     * Reactive stream of a single payroll by id.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.wesure.payroll.data.model.Payroll> observePayroll(@org.jetbrains.annotations.NotNull()
    java.lang.String id);
    
    /**
     * Persists a new payroll locally (available offline) and syncs it to the remote.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createPayroll(@org.jetbrains.annotations.NotNull()
    com.wesure.payroll.data.model.Payroll payroll, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Best-effort sync from the remote source, e.g. on app start. Safe to call while offline.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object refreshFromRemote(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}