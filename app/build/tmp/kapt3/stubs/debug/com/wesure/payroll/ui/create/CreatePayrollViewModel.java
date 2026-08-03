package com.wesure.payroll.ui.create;

import androidx.lifecycle.ViewModel;
import com.wesure.payroll.data.model.Employee;
import com.wesure.payroll.data.model.Payroll;
import com.wesure.payroll.data.repository.PayrollRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\rJ$\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\u0016\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010J\u0016\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001d"}, d2 = {"Lcom/wesure/payroll/ui/create/CreatePayrollViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/wesure/payroll/data/repository/PayrollRepository;", "(Lcom/wesure/payroll/data/repository/PayrollRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wesure/payroll/ui/create/CreatePayrollUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addEmployee", "", "removeEmployee", "localId", "", "savePayroll", "updateEmployee", "transform", "Lkotlin/Function1;", "Lcom/wesure/payroll/ui/create/EmployeeDraft;", "updateExempt", "exempt", "", "updateName", "name", "updateWages", "wages", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CreatePayrollViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.wesure.payroll.data.repository.PayrollRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.wesure.payroll.ui.create.CreatePayrollUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.wesure.payroll.ui.create.CreatePayrollUiState> uiState = null;
    
    @javax.inject.Inject()
    public CreatePayrollViewModel(@org.jetbrains.annotations.NotNull()
    com.wesure.payroll.data.repository.PayrollRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.wesure.payroll.ui.create.CreatePayrollUiState> getUiState() {
        return null;
    }
    
    public final void addEmployee() {
    }
    
    public final void removeEmployee(@org.jetbrains.annotations.NotNull()
    java.lang.String localId) {
    }
    
    public final void updateName(@org.jetbrains.annotations.NotNull()
    java.lang.String localId, @org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void updateWages(@org.jetbrains.annotations.NotNull()
    java.lang.String localId, @org.jetbrains.annotations.NotNull()
    java.lang.String wages) {
    }
    
    public final void updateExempt(@org.jetbrains.annotations.NotNull()
    java.lang.String localId, boolean exempt) {
    }
    
    private final void updateEmployee(java.lang.String localId, kotlin.jvm.functions.Function1<? super com.wesure.payroll.ui.create.EmployeeDraft, com.wesure.payroll.ui.create.EmployeeDraft> transform) {
    }
    
    public final void savePayroll() {
    }
}