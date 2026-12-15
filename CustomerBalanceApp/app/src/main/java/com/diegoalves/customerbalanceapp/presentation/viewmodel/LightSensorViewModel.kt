// Propósito: Guarda o valor atual do sensor de luz para a tela.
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

    // Verdadeiro quando o aparelho tem sensor de luz.
    val isSensorAvailable: Boolean = lightSensorService.isSensorAvailable()

    //valor lido em lux, ou null enquanto o sensor não enviou nada.
    var currentValue: Float? by mutableStateOf(null)
        private set


    //Começa a ler o sensor. Chamado quando a tela abre.
    fun startReading() {
        lightSensorService.startReading(
            onValueChanged = { newValue ->
                currentValue = newValue
            }
        )
    }


    fun stopReading() {
        lightSensorService.stopReading()
    }


    // Garante que o sensor para de ser lido se o ViewModel não é mais usada.
    override fun onCleared() {
        lightSensorService.stopReading()
        super.onCleared()
    }
}