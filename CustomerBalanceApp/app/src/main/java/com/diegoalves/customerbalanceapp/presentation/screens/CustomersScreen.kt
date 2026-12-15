// Propósito: Tela de clientes.
// Consumido por: MainActivity
// Camada: presentation
package com.diegoalves.customerbalanceapp.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.diegoalves.customerbalanceapp.business.model.Customer
import com.diegoalves.customerbalanceapp.presentation.viewmodel.CustomersViewModel
import java.math.BigDecimal
import java.math.RoundingMode


@Composable
fun CustomersScreen(
    onAddCustomerClick: () -> Unit,
    onBackToMenuClick: () -> Unit,
    modifier: Modifier = Modifier,
    customersViewModel: CustomersViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        customersViewModel.loadCustomers()
    }

    CustomersContent(
        customers = customersViewModel.customers,
        isLoading = customersViewModel.isLoading,
        errorMessage = customersViewModel.errorMessage,
        customerCount = customersViewModel.customerCount,
        totalBalance = customersViewModel.totalBalance,
        onCalculateTotalClick = { customersViewModel.calculateTotal() },
        onAddCustomerClick = onAddCustomerClick,
        onBackToMenuClick = onBackToMenuClick,
        modifier = modifier
    )
}

// Desenha a tela com os dados recebidos, por isso funciona no Preview.
@Composable
private fun CustomersContent(
    customers: List<Customer>,
    isLoading: Boolean,
    errorMessage: String?,
    customerCount: Int?,
    totalBalance: BigDecimal?,
    onCalculateTotalClick: () -> Unit,
    onAddCustomerClick: () -> Unit,
    onBackToMenuClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Enquanto não houve cálculo, a linha de dados do total fica vazia.
    var customerCountText: String = ""
    if (customerCount != null) {
        customerCountText = customerCount.toString()
    }

    var totalBalanceText: String = ""
    if (totalBalance != null) {
        totalBalanceText = formatBalance(totalBalance)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Customers", style = MaterialTheme.typography.headlineMedium)

        CustomerRow(id = "ID", name = "Name", location = "Location", balance = "Balance", isHeader = true)
        HorizontalDivider()

        if (isLoading) {
            Text(text = "Loading...")
        }

        if (errorMessage != null) {
            Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        }

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(customers) { customer ->
                CustomerRow(
                    id = customer.id.toString(),
                    name = customer.name,
                    location = customer.location,
                    balance = formatBalance(BigDecimal.valueOf(customer.balance)),
                    isHeader = false
                )
            }
        }

        // Quadro do total: cabeçalho fixo, linha de dados e o botão dentro do mesmo quadro.
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TotalSummaryRow(
                    customersText = "Customers",
                    totalBalanceText = "Total balance",
                    isHeader = true
                )
                HorizontalDivider()
                TotalSummaryRow(
                    customersText = customerCountText,
                    totalBalanceText = totalBalanceText,
                    isHeader = false
                )

                Button(onClick = onCalculateTotalClick) {
                    Text(text = "Calculate total")
                }
            }
        }

        Button(onClick = onAddCustomerClick) {
            Text(text = "Add customer")
        }
        Button(onClick = onBackToMenuClick) {
            Text(text = "Back to menu")
        }
    }
}

//Estrutura da tabela com os dados dos clientes já cadastrados
@Composable
private fun CustomerRow(
    id: String,
    name: String,
    location: String,
    balance: String,
    isHeader: Boolean
) {
    var fontWeight: FontWeight = FontWeight.Normal
    if (isHeader) {
        fontWeight = FontWeight.Bold
    }

    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(text = id, modifier = Modifier.weight(0.15f), fontWeight = fontWeight)
        Text(text = name, modifier = Modifier.weight(0.30f), fontWeight = fontWeight)
        Text(text = location, modifier = Modifier.weight(0.30f), fontWeight = fontWeight)
        Text(text = balance, modifier = Modifier.weight(0.25f), fontWeight = fontWeight)
    }
}

// Estrutura da tabela do total: serve para o cabeçalho e para a linha de dados
@Composable
private fun TotalSummaryRow(
    customersText: String,
    totalBalanceText: String,
    isHeader: Boolean
) {
    var fontWeight: FontWeight = FontWeight.Normal
    if (isHeader) {
        fontWeight = FontWeight.Bold
    }

    Row(modifier = Modifier.fillMaxWidth()) {
        Text(text = customersText, modifier = Modifier.weight(0.5f), fontWeight = fontWeight)
        Text(text = totalBalanceText, modifier = Modifier.weight(0.5f), fontWeight = fontWeight)
    }
}

private fun formatBalance(value: BigDecimal): String {
    return value.setScale(2, RoundingMode.HALF_UP).toPlainString()
}

// Me ajuda a visualizar como está ficando a tela durante o código não só na hora que compila
@Preview(showBackground = true)
@Composable
private fun CustomersContentPreview() {
    CustomersContent(
        customers = listOf(
            Customer(id = 1L, name = "ABC", location = "Dublin", balance = 100.00),
            Customer(id = 2L, name = "XYZ", location = "Dublin", balance = 200.00)
        ),
        isLoading = false,
        errorMessage = null,
        customerCount = 2,
        totalBalance = BigDecimal("300.00"),
        onCalculateTotalClick = {},
        onAddCustomerClick = {},
        onBackToMenuClick = {}
    )
}