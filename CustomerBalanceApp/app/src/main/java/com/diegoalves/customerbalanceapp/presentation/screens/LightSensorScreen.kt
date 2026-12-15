// Propósito : Tela do sensor de luz.
// Consumido por: MainActivity
// Camada    : presentation
package com.diegoalves.customerbalanceapp.presentation.screens

import android.icu.text.FormattedValue
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.diegoalves.customerbalanceapp.presentation.viewmodel.LightSensorViewModel
import com.diegoalves.customerbalanceapp.ui.theme.CustomerBalanceAppTheme
import java.util.Locale

/**
 * Tela do sensor de luz (provisória).
 *
 * @param onBackToMenuClick chamado quando o usuário toca em "Back to menu".
 * @param modifier modificador de layout recebido de quem chama a tela.
 */
@Composable
fun LightSensorScreen(
    onBackToMenuClick: () -> Unit,
    modifier: Modifier = Modifier,
    lightSensorViewModel: LightSensorViewModel = viewModel()
) {
    DisposableEffect(Unit) {
        lightSensorViewModel.startReading()

        onDispose {
            lightSensorViewModel.stopReading()
        }
    }

    LightSensorContent(
        isSensorAvailable = lightSensorViewModel.isSensorAvailable,
        currentValue = lightSensorViewModel.currentValue,
        onBackToMenuClick = onBackToMenuClick,
        modifier = modifier
    )
}

@Composable
fun LightSensorContent(
    isSensorAvailable: Boolean,
    currentValue: Float?,
    onBackToMenuClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Column(
        modifier= modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Light sensor", style = MaterialTheme.typography.headlineMedium)

        if (!isSensorAvailable) {
            Text(text = "This device has no light sensor.")
        } else if (currentValue == null) {
            Text(text = "Current value: waiting for the sensor...")
        } else {
            Text(text = "Current value: ${formatLux(currentValue.toDouble())} lux")
        }

        Button(onClick = onBackToMenuClick) {
            Text(text = "Back to menu")
        }
    }
}

private fun formatLux(value: Double): String{
    return String.format(Locale.US, "%.1f", value)
}



//preview do estado em que o aparelho não tem sensor o sensor.
@Preview(showBackground = true, name = "Sem sensor")
@Composable
private fun LightSensorContentNoSensorPreview() {
    CustomerBalanceAppTheme {
        LightSensorContent(
            isSensorAvailable = false,
            currentValue = null,
            onBackToMenuClick = {}
        )
    }
}


//Preview do estado em que o sensor existe, mas ainda não enviou nenhum valor.
@Preview(showBackground = true, name = "Aguardando")
@Composable
private fun LightSensorContentWaitingPreview() {
    CustomerBalanceAppTheme {
        LightSensorContent(
            isSensorAvailable = true,
            currentValue = null,
            onBackToMenuClick = {}
        )
    }
}


// Preview do estado em que o sensor já enviou um valor.
@Preview(showBackground = true, name = "Com valor")
@Composable
private fun LightSensorContentWithValuePreview() {
    CustomerBalanceAppTheme {
        LightSensorContent(
            isSensorAvailable = true,
            currentValue = 320.5f,
            onBackToMenuClick = {}
        )
    }
}

