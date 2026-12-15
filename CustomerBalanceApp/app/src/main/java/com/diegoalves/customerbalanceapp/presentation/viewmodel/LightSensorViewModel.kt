// Propósito: Guarda o estado da tela do sensor de luz: valor atual, capturas e média.
// Consumido por: LightSensorScreen
// Camada: presentation (viewmodel)
package com.diegoalves.customerbalanceapp.presentation.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.diegoalves.customerbalanceapp.business.service.LightSensorService
import com.diegoalves.customerbalanceapp.data.LightSensorReader


class LightSensorViewModel(application: Application) : AndroidViewModel(application) {

    private val lightSensorService: LightSensorService =
        LightSensorService(LightSensorReader(application))

    //Verdadeiro quando o aparelho tem sensor de luz.
    val isSensorAvailable: Boolean = lightSensorService.isSensorAvailable()

    //Último valor lido em lux, ou null enquanto o sensor não enviou nada.
    var currentValue: Float? by mutableStateOf(null)
        private set

    /** Valores capturados, na ordem da captura. */
    var capturedValues: List<Float> by mutableStateOf(emptyList<Float>())
        private set

    var averageValue: Double? by mutableStateOf(null)
        private set


    //Começa a ler o sensor. Chamado quando a tela abre.
    fun startReading() {
        lightSensorService.startReading(
            onValueChanged = { newValue ->
                currentValue = newValue
            }
        )
    }

    // para de ler quando a tela fecha
    fun stopReading() {
        lightSensorService.stopReading()
    }

    //Guarda o valor atual na lista de capturas e atualiza a média.
    // Não faz nada se o sensor ainda não enviou nenhum valor.
    fun captureCurrentValue() {
        val valueToCapture: Float? = currentValue

        if (valueToCapture == null) {
            return
        }

        lightSensorService.captureValue(valueToCapture)
        capturedValues = lightSensorService.getCapturedValues()
        averageValue = lightSensorService.calculateAverage()
    }

    //Garante que o sensor para de ser lido quando a tela é fechada.
    override fun onCleared() {
        lightSensorService.stopReading()
        super.onCleared()
    }
}