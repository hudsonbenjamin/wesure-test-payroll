package com.wesure.payroll.data.repository;

import com.wesure.payroll.data.local.PayrollDao;
import com.wesure.payroll.data.local.entity.EmployeeEntity;
import com.wesure.payroll.data.local.entity.PayrollEntity;
import com.wesure.payroll.data.local.entity.PayrollWithEmployees;
import com.wesure.payroll.data.model.Employee;
import com.wesure.payroll.data.model.Payroll;
import com.wesure.payroll.data.remote.PayrollApi;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Offline-first repository: Room is always the source of truth for the UI,
 * so the screen list/detail work with no connectivity. Writes go to the
 * local database first (so they're visible immediately), and the remote
 * mock is called on a best-effort basis to simulate what a real sync would
 * do. Failures from the mock are swallowed since the local write already
 * succeeded; a production version would instead queue a background sync
 * (e.g. WorkManager) and reconcile conflicts when connectivity returns.
 */
@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00110\rH\u0016J\u000e\u0010\u0012\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/wesure/payroll/data/repository/PayrollRepositoryImpl;", "Lcom/wesure/payroll/data/repository/PayrollRepository;", "dao", "Lcom/wesure/payroll/data/local/PayrollDao;", "api", "Lcom/wesure/payroll/data/remote/PayrollApi;", "(Lcom/wesure/payroll/data/local/PayrollDao;Lcom/wesure/payroll/data/remote/PayrollApi;)V", "createPayroll", "", "payroll", "Lcom/wesure/payroll/data/model/Payroll;", "(Lcom/wesure/payroll/data/model/Payroll;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observePayroll", "Lkotlinx/coroutines/flow/Flow;", "id", "", "observePayrolls", "", "refreshFromRemote", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class PayrollRepositoryImpl implements com.wesure.payroll.data.repository.PayrollRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.wesure.payroll.data.local.PayrollDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.wesure.payroll.data.remote.PayrollApi api = null;
    
    @javax.inject.Inject()
    public PayrollRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.wesure.payroll.data.local.PayrollDao dao, @org.jetbrains.annotations.NotNull()
    com.wesure.payroll.data.remote.PayrollApi api) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.wesure.payroll.data.model.Payroll>> observePayrolls() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.wesure.payroll.data.model.Payroll> observePayroll(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object createPayroll(@org.jetbrains.annotations.NotNull()
    com.wesure.payroll.data.model.Payroll payroll, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object refreshFromRemote(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}