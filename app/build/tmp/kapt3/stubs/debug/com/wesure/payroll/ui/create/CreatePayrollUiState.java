package com.wesure.payroll.ui.create;

import androidx.lifecycle.ViewModel;
import com.wesure.payroll.data.model.Employee;
import com.wesure.payroll.data.model.Payroll;
import com.wesure.payroll.data.repository.PayrollRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b\u00a8\u0006\u0019"}, d2 = {"Lcom/wesure/payroll/ui/create/CreatePayrollUiState;", "", "employees", "", "Lcom/wesure/payroll/ui/create/EmployeeDraft;", "isSaving", "", "saved", "(Ljava/util/List;ZZ)V", "canSave", "getCanSave", "()Z", "getEmployees", "()Ljava/util/List;", "getSaved", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"})
public final class CreatePayrollUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.wesure.payroll.ui.create.EmployeeDraft> employees = null;
    private final boolean isSaving = false;
    private final boolean saved = false;
    
    public CreatePayrollUiState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.wesure.payroll.ui.create.EmployeeDraft> employees, boolean isSaving, boolean saved) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.wesure.payroll.ui.create.EmployeeDraft> getEmployees() {
        return null;
    }
    
    public final boolean isSaving() {
        return false;
    }
    
    public final boolean getSaved() {
        return false;
    }
    
    public final boolean getCanSave() {
        return false;
    }
    
    public CreatePayrollUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.wesure.payroll.ui.create.EmployeeDraft> component1() {
        return null;
    }
    
    public final boolean component2() {
        return false;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.wesure.payroll.ui.create.CreatePayrollUiState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.wesure.payroll.ui.create.EmployeeDraft> employees, boolean isSaving, boolean saved) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}