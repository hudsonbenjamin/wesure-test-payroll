package com.wesure.payroll.ui.list;

import androidx.lifecycle.ViewModel;
import com.wesure.payroll.data.model.Payroll;
import com.wesure.payroll.data.repository.PayrollRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/wesure/payroll/ui/list/PayrollListViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/wesure/payroll/data/repository/PayrollRepository;", "(Lcom/wesure/payroll/data/repository/PayrollRepository;)V", "payrolls", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/wesure/payroll/data/model/Payroll;", "getPayrolls", "()Lkotlinx/coroutines/flow/StateFlow;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class PayrollListViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.wesure.payroll.data.repository.PayrollRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.wesure.payroll.data.model.Payroll>> payrolls = null;
    
    @javax.inject.Inject()
    public PayrollListViewModel(@org.jetbrains.annotations.NotNull()
    com.wesure.payroll.data.repository.PayrollRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.wesure.payroll.data.model.Payroll>> getPayrolls() {
        return null;
    }
}