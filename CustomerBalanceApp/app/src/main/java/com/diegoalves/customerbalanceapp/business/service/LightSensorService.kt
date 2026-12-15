// Propósito: Regras do sensor de luz
// Consumido por: LightSensorViewModel
// Camada: business (service)


package com.diegoalves.customerbalanceapp.business.service

import com.diegoalves.customerbalanceapp.data.LightSensorReader


class LightSensorService(
    private val lightSensorReader: LightSensorReader
) {


    //Cria a lista para receber os valores
    private val capturedValues: MutableList<Float> = mutableListOf()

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

    //guardo valor na lista de valores capturados
    fun captureValue(value: Float){
        capturedValues.add(value)
    }

    //Pega a lista de valores capturados
    fun getCapturedValues(): List<Float>{
        return capturedValues.toList()
    }

    fun calculateAverage(): Double{
        if(capturedValues.isEmpty()){
            return 0.0
        }

        var total: Double =0.0

        for(value in capturedValues){
            total = total + value.toDouble()
        }

        return total /capturedValues.size
    }




}