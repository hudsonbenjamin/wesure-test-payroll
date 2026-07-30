package com.example.payroll.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.payroll.data.model.Payroll
import com.example.payroll.data.repository.PayrollRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PayrollListViewModel @Inject constructor(
    private val repository: PayrollRepository
) : ViewModel() {

    val payrolls: StateFlow<List<Payroll>> = repository.observePayrolls()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        // Best-effort sync; the list above is already driven by local storage
        // so this has no effect on offline usability.
        viewModelScope.launch { repository.refreshFromRemote() }
    }
}
