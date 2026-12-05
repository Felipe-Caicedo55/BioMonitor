
package com.biomonitor.model

import kotlin.math.sqrt

data class Aceleracion(

    val x: Float = 0f,
    val y: Float = 0f,
    val z: Float = 0f

) {

    val magnitud: Float
        get() = sqrt(x * x + y * y + z * z)
}

