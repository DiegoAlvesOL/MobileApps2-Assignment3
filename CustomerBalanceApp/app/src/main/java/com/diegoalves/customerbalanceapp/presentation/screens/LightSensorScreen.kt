// Propósito : Tela do sensor de luz: valor atual, botão de captura, valores capturados e média.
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.diegoalves.customerbalanceapp.presentation.viewmodel.LightSensorViewModel
import com.diegoalves.customerbalanceapp.ui.theme.CustomerBalanceAppTheme
import java.util.Locale


// Tela do sensor de luz, ligada ao ViewModel.
// Liga e desliga a leitura do sensor junto com a tela e repassa o estado para a LightSensorContent desenhar.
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
        capturedValues = lightSensorViewModel.capturedValues,
        averageValue = lightSensorViewModel.averageValue,
        onCaptureClick = { lightSensorViewModel.captureCurrentValue() },
        onBackToMenuClick = onBackToMenuClick,
        modifier = modifier
    )
}

//Desenho da tela do sensor de luz. Não conhece o ViewModel, só recebe os dados
// por parâmetro, o que permite o @Preview.
@Composable
fun LightSensorContent(
    isSensorAvailable: Boolean,
    currentValue: Float?,
    capturedValues: List<Float>,
    averageValue: Double?,
    onCaptureClick: () -> Unit,
    onBackToMenuClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Light sensor", style = MaterialTheme.typography.headlineMedium)

        if (!isSensorAvailable) {
            Text(text = "This device has no light sensor.")
        } else {
            if (currentValue == null) {
                Text(text = "Current value: waiting for the sensor...")
            } else {
                Text(text = "Current value: ${formatLux(currentValue.toDouble())} lux")
            }

            Button(
                onClick = onCaptureClick,
                enabled = currentValue != null
            ) {
                Text(text = "Capture")
            }

            if (averageValue != null) {
                val capturedText: String = capturedValues.joinToString(separator = ", ") { capturedValue ->
                    formatLux(capturedValue.toDouble())
                }

                Text(text = "Captured: $capturedText")
                Text(text = "Average: ${formatLux(averageValue)}")
            }
        }

        Button(onClick = onBackToMenuClick) {
            Text(text = "Back to menu")
        }
    }
}

//Formata um valor em lux com uma casa decimal, sempre com ponto.
private fun formatLux(value: Double): String {
    return String.format(Locale.US, "%.1f", value)
}


//Preview do estado em que o aparelho não tem sensor.
@Preview(showBackground = true, name = "Sem sensor")
@Composable
private fun LightSensorContentNoSensorPreview() {
    CustomerBalanceAppTheme {
        LightSensorContent(
            isSensorAvailable = false,
            currentValue = null,
            capturedValues = emptyList(),
            averageValue = null,
            onCaptureClick = {},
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
            capturedValues = emptyList(),
            averageValue = null,
            onCaptureClick = {},
            onBackToMenuClick = {}
        )
    }
}


//Preview do estado em que o sensor já enviou um valor, mas nada foi capturado.
@Preview(showBackground = true, name = "Com valor")
@Composable
private fun LightSensorContentWithValuePreview() {
    CustomerBalanceAppTheme {
        LightSensorContent(
            isSensorAvailable = true,
            currentValue = 320.5f,
            capturedValues = emptyList(),
            averageValue = null,
            onCaptureClick = {},
            onBackToMenuClick = {}
        )
    }
}


//Preview do estado com três valores capturados e a média calculada.
@Preview(showBackground = true, name = "Com capturas")
@Composable
private fun LightSensorContentWithCapturesPreview() {
    CustomerBalanceAppTheme {
        LightSensorContent(
            isSensorAvailable = true,
            currentValue = 300.0f,
            capturedValues = listOf(100.0f, 200.0f, 300.0f),
            averageValue = 200.0,
            onCaptureClick = {},
            onBackToMenuClick = {}
        )
    }
}