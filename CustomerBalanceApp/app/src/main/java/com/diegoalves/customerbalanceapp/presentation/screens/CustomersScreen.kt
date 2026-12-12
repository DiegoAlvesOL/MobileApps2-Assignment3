// Propósito : Tela de clientes. Nesta versão só tem os botões de navegação.
// Consumido por: MainActivity
// Camada    : presentation
package com.diegoalves.customerbalanceapp.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Tela de clientes (provisória).
 *
 * @param onAddCustomerClick chamado quando o usuário toca em "Add customer".
 * @param onBackToMenuClick chamado quando o usuário toca em "Back to menu".
 * @param modifier modificador de layout recebido de quem chama a tela.
 */
@Composable
fun CustomersScreen(
    onAddCustomerClick: () -> Unit,
    onBackToMenuClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Customers", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onAddCustomerClick) {
            Text(text = "Add customer")
        }
        Button(onClick = onBackToMenuClick) {
            Text(text = "Back to menu")
        }
    }
}
