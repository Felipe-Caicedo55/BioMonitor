
package com.biomonitor.data.sensores

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.biomonitor.model.Aceleracion

class AcelerometroManager(
    context: Context,
    private val onLectura: (Aceleracion) -> Unit
) : SensorEventListener {

    private val sensorManager =
        context.applicationContext.getSystemService(
            Context.SENSOR_SERVICE
        ) as SensorManager

    private val acelerometro =
        sensorManager.getDefaultSensor(
            Sensor.TYPE_ACCELEROMETER
        )

    private var activo = false

    val disponible: Boolean
        get() = acelerometro != null

    fun iniciar(): Boolean {

        if (activo) return true

        val sensor = acelerometro ?: return false

        activo = sensorManager.registerListener(
            this,
            sensor,
            SensorManager.SENSOR_DELAY_UI
        )

        return activo
    }

    fun detener() {

        sensorManager.unregisterListener(this)

        activo = false
    }

    override fun onSensorChanged(event: SensorEvent?) {

        if (event?.sensor?.type ==
            Sensor.TYPE_ACCELEROMETER
        ) {

            val lectura = Aceleracion(
                x = event.values[0],
                y = event.values[1],
                z = event.values[2]
            )

            onLectura(lectura)
        }
    }

    override fun onAccuracyChanged(
        sensor: Sensor?,
        accuracy: Int
    ) {
        // No se requiere procesamiento adicional.
    }
}

