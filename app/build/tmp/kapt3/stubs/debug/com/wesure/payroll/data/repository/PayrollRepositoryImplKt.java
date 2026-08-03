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

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0000\u001a\u00020\u0003*\u00020\u0004H\u0002\u001a\u0014\u0010\u0005\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u00a8\u0006\b"}, d2 = {"toDomain", "Lcom/wesure/payroll/data/model/Employee;", "Lcom/wesure/payroll/data/local/entity/EmployeeEntity;", "Lcom/wesure/payroll/data/model/Payroll;", "Lcom/wesure/payroll/data/local/entity/PayrollWithEmployees;", "toEntity", "payrollId", "", "app_debug"})
public final class PayrollRepositoryImplKt {
    
    private static final com.wesure.payroll.data.model.Payroll toDomain(com.wesure.payroll.data.local.entity.PayrollWithEmployees $this$toDomain) {
        return null;
    }
    
    private static final com.wesure.payroll.data.model.Employee toDomain(com.wesure.payroll.data.local.entity.EmployeeEntity $this$toDomain) {
        return null;
    }
    
    private static final com.wesure.payroll.data.local.entity.EmployeeEntity toEntity(com.wesure.payroll.data.model.Employee $this$toEntity, java.lang.String payrollId) {
        return null;
    }
}