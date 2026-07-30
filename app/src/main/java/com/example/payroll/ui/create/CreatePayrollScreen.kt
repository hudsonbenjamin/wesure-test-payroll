package com.example.payroll.ui.create

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePayrollScreen(
    onDone: () -> Unit,
    viewModel: CreatePayrollViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.saved) {
        if (uiState.saved) onDone()
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("New Payroll") }) },
        bottomBar = {
            Button(
                onClick = viewModel::savePayroll,
                enabled = uiState.canSave && !uiState.isSaving,
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Text(if (uiState.isSaving) "Saving..." else "Save Payroll")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(uiState.employees, key = { it.localId }) { draft ->
                EmployeeForm(
                    draft = draft,
                    canRemove = uiState.employees.size > 1,
                    onNameChange = { viewModel.updateName(draft.localId, it) },
                    onWagesChange = { viewModel.updateWages(draft.localId, it) },
                    onExemptChange = { viewModel.updateExempt(draft.localId, it) },
                    onRemove = { viewModel.removeEmployee(draft.localId) }
                )
            }
            item {
                OutlinedButton(onClick = viewModel::addEmployee, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Add Employee")
                }
            }
        }
    }
}

@Composable
private fun EmployeeForm(
    draft: EmployeeDraft,
    canRemove: Boolean,
    onNameChange: (String) -> Unit,
    onWagesChange: (String) -> Unit,
    onExemptChange: (Boolean) -> Unit,
    onRemove: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Employee", style = MaterialTheme.typography.titleSmall)
                if (canRemove) {
                    IconButton(onClick = onRemove) {
                        Icon(Icons.Default.Delete, contentDescription = "Remove employee")
                    }
                }
            }
            OutlinedTextField(
                value = draft.name,
                onValueChange = onNameChange,
                label = { Text("Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = draft.wages,
                onValueChange = onWagesChange,
                label = { Text("Wages") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Checkbox(checked = draft.exempt, onCheckedChange = onExemptChange)
                Text("Exempt (no taxes)")
            }
        }
    }
}
