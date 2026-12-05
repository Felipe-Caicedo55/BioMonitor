
package com.biomonitor.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.biomonitor.data.sensores.AcelerometroManager
import com.biomonitor.model.Aceleracion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SensoresViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val _aceleracion =
        MutableStateFlow(Aceleracion())

    val aceleracion =
        _aceleracion.asStateFlow()

    private val _sensorActivo =
        MutableStateFlow(false)

    val sensorActivo =
        _sensorActivo.asStateFlow()

    private val acelerometroManager =
        AcelerometroManager(application) { lectura ->

            _aceleracion.value = lectura
        }

    val sensorDisponible: Boolean
        get() = acelerometroManager.disponible

    fun iniciarMonitoreo() {

        _sensorActivo.value =
            acelerometroManager.iniciar()
    }

    fun detenerMonitoreo() {

        acelerometroManager.detener()

        _sensorActivo.value = false
    }

    override fun onCleared() {

        detenerMonitoreo()

        super.onCleared()
    }
}
