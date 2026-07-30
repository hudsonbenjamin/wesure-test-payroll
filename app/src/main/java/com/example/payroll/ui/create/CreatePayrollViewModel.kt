package com.example.payroll.ui.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.payroll.data.model.Employee
import com.example.payroll.data.model.Payroll
import com.example.payroll.data.repository.PayrollRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class EmployeeDraft(
    val localId: String = UUID.randomUUID().toString(),
    val name: String = "",
    val wages: String = "",
    val exempt: Boolean = false
)

data class CreatePayrollUiState(
    val employees: List<EmployeeDraft> = listOf(EmployeeDraft()),
    val isSaving: Boolean = false,
    val saved: Boolean = false
) {
    val canSave: Boolean
        get() = employees.isNotEmpty() && employees.all {
            it.name.isNotBlank() && it.wages.toDoubleOrNull() != null && it.wages.toDouble() >= 0
        }
}

@HiltViewModel
class CreatePayrollViewModel @Inject constructor(
    private val repository: PayrollRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreatePayrollUiState())
    val uiState: StateFlow<CreatePayrollUiState> = _uiState.asStateFlow()

    fun addEmployee() {
        _uiState.update { it.copy(employees = it.employees + EmployeeDraft()) }
    }

    fun removeEmployee(localId: String) {
        _uiState.update { state ->
            val updated = state.employees.filterNot { it.localId == localId }
            state.copy(employees = updated.ifEmpty { listOf(EmployeeDraft()) })
        }
    }

    fun updateName(localId: String, name: String) =
        updateEmployee(localId) { it.copy(name = name) }

    fun updateWages(localId: String, wages: String) =
        updateEmployee(localId) { it.copy(wages = wages) }

    fun updateExempt(localId: String, exempt: Boolean) =
        updateEmployee(localId) { it.copy(exempt = exempt) }

    private fun updateEmployee(localId: String, transform: (EmployeeDraft) -> EmployeeDraft) {
        _uiState.update { state ->
            state.copy(employees = state.employees.map { if (it.localId == localId) transform(it) else it })
        }
    }

    fun savePayroll() {
        val state = _uiState.value
        if (!state.canSave || state.isSaving) return

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            val payroll = Payroll(
                id = UUID.randomUUID().toString(),
                creationDate = System.currentTimeMillis(),
                employees = state.employees.map { draft ->
                    Employee(
                        id = UUID.randomUUID().toString(),
                        name = draft.name.trim(),
                        wages = draft.wages.toDouble(),
                        exempt = draft.exempt
                    )
                }
            )
            repository.createPayroll(payroll)
            _uiState.update { it.copy(isSaving = false, saved = true) }
        }
    }
}
