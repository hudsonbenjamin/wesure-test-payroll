package com.wesure.payroll.data.remote;

import com.wesure.payroll.data.model.Employee;
import com.wesure.payroll.data.model.Payroll;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Mock implementation of [PayrollApi]. Simulates latency and seeds the app
 * with the sample payroll from the spec so the list isn't empty on first
 * launch. Real network failures (timeouts, no connectivity, 5xx, etc.)
 * would surface here as a failed [Result]; the repository already treats
 * remote calls as best-effort since Room is the source of truth for the UI.
 */
@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0007H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0010"}, d2 = {"Lcom/wesure/payroll/data/remote/MockPayrollApi;", "Lcom/wesure/payroll/data/remote/PayrollApi;", "()V", "seedPayrolls", "", "Lcom/wesure/payroll/data/model/Payroll;", "createPayroll", "Lkotlin/Result;", "payroll", "createPayroll-gIAlu-s", "(Lcom/wesure/payroll/data/model/Payroll;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPayrolls", "fetchPayrolls-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "simulateNetwork", "", "app_debug"})
public final class MockPayrollApi implements com.wesure.payroll.data.remote.PayrollApi {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.wesure.payroll.data.model.Payroll> seedPayrolls = null;
    
    @javax.inject.Inject()
    public MockPayrollApi() {
        super();
    }
    
    private final java.lang.Object simulateNetwork(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}