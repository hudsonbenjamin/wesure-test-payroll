package com.example.payroll.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.payroll.data.model.Payroll
import com.example.payroll.data.repository.PayrollRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PayrollDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    repository: PayrollRepository
) : ViewModel() {

    private val payrollId: String = checkNotNull(savedStateHandle["payrollId"])

    val payroll: StateFlow<Payroll?> = repository.observePayroll(payrollId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
