package com.example.payroll.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.payroll.data.model.Employee
import com.example.payroll.data.model.Payroll
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PayrollDetailScreen(
    onBack: () -> Unit,
    viewModel: PayrollDetailViewModel = hiltViewModel()
) {
    val payroll by viewModel.payroll.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Payroll Detail") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        val current = payroll
        if (current == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Loading...")
            }
        } else {
            DetailContent(payroll = current, modifier = Modifier.padding(padding))
        }
    }
}

@Composable
private fun DetailContent(payroll: Payroll, modifier: Modifier = Modifier) {
    val currency = remember { NumberFormat.getCurrencyInstance(Locale.US) }

    Column(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(payroll.employees, key = { it.id }) { employee ->
                EmployeeCard(employee, currency)
            }
        }
        HorizontalDivider()
        SummarySection(payroll, currency)
    }
}

@Composable
private fun EmployeeCard(employee: Employee, currency: NumberFormat) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(employee.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            SummaryRow("Total Wages", currency.format(employee.wages))
            if (employee.taxes > 0) {
                SummaryRow("Taxes", currency.format(employee.taxes))
            }
            SummaryRow("Net", currency.format(employee.netTotal))
        }
    }
}

@Composable
private fun SummarySection(payroll: Payroll, currency: NumberFormat) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Payroll Summary", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        SummaryRow("Total", currency.format(payroll.totalWages))
        if (payroll.totalTaxes > 0) {
            SummaryRow("Total Taxes", currency.format(payroll.totalTaxes))
        }
        SummaryRow("Total Net", currency.format(payroll.totalNet))
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label)
        Text(value, fontWeight = FontWeight.SemiBold)
    }
}
