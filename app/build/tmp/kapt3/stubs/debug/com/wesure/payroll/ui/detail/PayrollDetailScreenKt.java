package com.wesure.payroll.ui.detail;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import com.wesure.payroll.data.model.Employee;
import com.wesure.payroll.data.model.Payroll;
import java.text.NumberFormat;
import java.util.Locale;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0003\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003\u001a \u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007\u001a\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0003\u001a\u0018\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0003\u00a8\u0006\u0015"}, d2 = {"DetailContent", "", "payroll", "Lcom/wesure/payroll/data/model/Payroll;", "modifier", "Landroidx/compose/ui/Modifier;", "EmployeeCard", "employee", "Lcom/wesure/payroll/data/model/Employee;", "currency", "Ljava/text/NumberFormat;", "PayrollDetailScreen", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/wesure/payroll/ui/detail/PayrollDetailViewModel;", "SummaryRow", "label", "", "value", "SummarySection", "app_debug"})
public final class PayrollDetailScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void PayrollDetailScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    com.wesure.payroll.ui.detail.PayrollDetailViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DetailContent(com.wesure.payroll.data.model.Payroll payroll, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void EmployeeCard(com.wesure.payroll.data.model.Employee employee, java.text.NumberFormat currency) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SummarySection(com.wesure.payroll.data.model.Payroll payroll, java.text.NumberFormat currency) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SummaryRow(java.lang.String label, java.lang.String value) {
    }
}