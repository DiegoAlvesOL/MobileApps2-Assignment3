// Propósito: Regras do sensor de luz
// Consumido por: LightSensorViewModel
// Camada: business (service)


package com.diegoalves.customerbalanceapp.business.service

import com.diegoalves.customerbalanceapp.data.LightSensorReader


class LightSensorService(
    private val lightSensorReader: LightSensorReader
) {


    //Informa se o aparelho tem sensor de luz
    fun isSensorAvailable(): Boolean {
        return lightSensorReader.isSensorAvailable()
    }


    fun startReading(onValueChanged: (Float) -> Unit) {
        lightSensorReader.start(onValueChanged)
    }


    fun stopReading() {
        lightSensorReader.stop()
    }
}