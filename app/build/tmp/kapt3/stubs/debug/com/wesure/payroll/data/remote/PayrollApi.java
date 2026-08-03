package com.wesure.payroll.data.remote;

import com.wesure.payroll.data.model.Payroll;

/**
 * Abstraction over the payroll backend. A production implementation would
 * talk to a REST/GraphQL service (e.g. via Retrofit or Ktor). For this
 * exercise there is no real backend, so [MockPayrollApi] simulates network
 * latency and returns canned/echoed data. Because [PayrollRepository]
 * depends only on this interface, swapping in a real client later requires
 * no changes to the UI or database layers.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\f"}, d2 = {"Lcom/wesure/payroll/data/remote/PayrollApi;", "", "createPayroll", "Lkotlin/Result;", "Lcom/wesure/payroll/data/model/Payroll;", "payroll", "createPayroll-gIAlu-s", "(Lcom/wesure/payroll/data/model/Payroll;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPayrolls", "", "fetchPayrolls-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface PayrollApi {
}