
package com.biomonitor.view.sensores

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.biomonitor.viewmodel.SensoresViewModel
import kotlin.math.abs

@Composable
fun SensoresScreen(
    viewModel: SensoresViewModel = viewModel()
) {

    val aceleracion by
    viewModel.aceleracion.collectAsStateWithLifecycle()

    val sensorActivo by
    viewModel.sensorActivo.collectAsStateWithLifecycle()

    val lifecycleOwner = LocalLifecycleOwner.current

    // Gestion del ciclo de vida
    DisposableEffect(lifecycleOwner, viewModel) {

        val observer = LifecycleEventObserver { _, event ->

            when (event) {

                Lifecycle.Event.ON_RESUME -> {

                    viewModel.iniciarMonitoreo()

                    Log.d(
                        "BioMonitorSensor",
                        "Monitoreo iniciado. Activo: ${viewModel.sensorActivo.value}"
                    )
                }

                Lifecycle.Event.ON_PAUSE -> {

                    viewModel.detenerMonitoreo()

                    Log.d(
                        "BioMonitorSensor",
                        "Monitoreo detenido"
                    )
                }

                else -> Unit
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {

            lifecycleOwner.lifecycle.removeObserver(observer)

            viewModel.detenerMonitoreo()

            Log.d(
                "BioMonitorSensor",
                "Sensor liberado"
            )
        }
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)

    ) {

        Text(
            text = "Monitoreo físico",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Acelerómetro del dispositivo",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Estado del sensor
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(
                        color = if (sensorActivo)
                            Color(0xFF16A34A)
                        else
                            Color.Gray,
                        shape = CircleShape
                    )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = when {
                    !viewModel.sensorDisponible ->
                        "Acelerómetro no disponible"

                    sensorActivo ->
                        "Sensor activo"

                    else ->
                        "Sensor desactivado"
                },
                color = if (sensorActivo)
                    Color(0xFF15803D)
                else
                    MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Tarjeta de magnitud
        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Magnitud de aceleración",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "%.2f m/s²".format(
                        aceleracion.magnitud
                    ),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Incluye el efecto de la gravedad",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        // Tarjetas de los tres ejes
        TarjetaEje(
            nombre = "Eje X",
            valor = aceleracion.x,
            color = Color(0xFFDC2626)
        )

        TarjetaEje(
            nombre = "Eje Y",
            valor = aceleracion.y,
            color = Color(0xFF16A34A)
        )

        TarjetaEje(
            nombre = "Eje Z",
            valor = aceleracion.z,
            color = Color(0xFF2563EB)
        )

        Text(
            text = "Lecturas actualizadas en tiempo real",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun TarjetaEje(
    nombre: String,
    valor: Float,
    color: Color
) {

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = color
                )

                Text(
                    text = "%.2f m/s²".format(valor),
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Indicador de aceleracion con signo
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(
                            color = color.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.CenterEnd
                ) {

                    if (valor < 0f) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth(
                                    (abs(valor) / 10f)
                                        .coerceIn(0f, 1f)
                                )
                                .fillMaxHeight()
                                .background(
                                    color,
                                    RoundedCornerShape(8.dp)
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.width(3.dp))

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(
                            color = color.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.CenterStart
                ) {

                    if (valor > 0f) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth(
                                    (valor / 10f)
                                        .coerceIn(0f, 1f)
                                )
                                .fillMaxHeight()
                                .background(
                                    color,
                                    RoundedCornerShape(8.dp)
                                )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "-10",
                    style = MaterialTheme.typography.labelSmall
                )

                Text(
                    text = "0",
                    style = MaterialTheme.typography.labelSmall
                )

                Text(
                    text = "+10",
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
