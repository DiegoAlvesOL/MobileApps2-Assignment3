// Propósito : Tela inicial com os dois botões que levam às funcionalidades.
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.diegoalves.customerbalanceapp.ui.theme.CustomerBalanceAppTheme

/**
 * Menu principal do aplicativo.
 *
 * @param onViewCustomersClick chamado quando o usuário toca em "View customers".
 * @param onLightSensorClick chamado quando o usuário toca em "Light sensor".
 * @param modifier modificador de layout recebido de quem chama a tela.
 */
@Composable
fun MainMenuScreen(
    onViewCustomersClick: () -> Unit,
    onLightSensorClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome to my app", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onViewCustomersClick) {
            Text(text = "View customers")
        }
        Button(onClick = onLightSensorClick) {
            Text(text = "Light sensor")
        }
    }
}

@Preview
@Composable
private fun MainMenuScreenPreview(){
    CustomerBalanceAppTheme() {
        MainMenuScreen(
            onViewCustomersClick = {},
            onLightSensorClick = {}
        )
    }
}
