// Propósito : Tela de cadastro de cliente. Nesta versão só tem o botão Cancel.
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
 * Tela de cadastro de cliente (provisória).
 *
 * @param onCancelClick chamado quando o usuário toca em "Cancel".
 * @param modifier modificador de layout recebido de quem chama a tela.
 */
@Composable
fun CustomerEntryScreen(
    onCancelClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "New customer", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onCancelClick) {
            Text(text = "Cancel")
        }
    }
}
