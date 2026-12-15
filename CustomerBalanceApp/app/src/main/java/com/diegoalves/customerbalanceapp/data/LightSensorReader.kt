// Propósito: Único ponto do aplicativo que conversa com o sensor de luz do aparelho.
// Consumido por: LightSensorService (camada business)
// Camada: data

package com.diegoalves.customerbalanceapp.data

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

class LightSensorReader (context: Context) {

    private val sensorManager: SensorManager =
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    private val lightSensor: Sensor? = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

    private var sensorListener: SensorEventListener? = null

    //Valida se o aparelho tem sensor de luz
    fun isSensorAvailable(): Boolean{
        return lightSensor !=null
    }

    fun start(onValueChanged: (Float) -> Unit){
        if (lightSensor ==null){
            return
        }


        if (sensorListener != null){
            return
        }

        val newListener: SensorEventListener = object : SensorEventListener{
            override fun onSensorChanged(event: SensorEvent) {
                onValueChanged(event.values[0])
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int){

            }
        }
        sensorManager.registerListener(newListener, lightSensor, SensorManager.SENSOR_DELAY_NORMAL)
        sensorListener = newListener

    }

    // para o de ler e desliga o senssor.
    fun stop(){
        val currentListener: SensorEventListener? = sensorListener
        if (currentListener != null){
            sensorManager.unregisterListener(currentListener)
            sensorListener = null
        }
    }
}