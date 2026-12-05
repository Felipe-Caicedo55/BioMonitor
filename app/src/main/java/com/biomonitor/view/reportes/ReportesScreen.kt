
package com.biomonitor.view.reportes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.biomonitor.model.EstadoRed
import com.biomonitor.model.Reporte
import com.biomonitor.viewmodel.ReporteViewModel

@Composable
fun ReportesScreen(
    viewModel: ReporteViewModel = viewModel()
) {

    val estado by
    viewModel.estado.collectAsStateWithLifecycle()

    val titulo by
    viewModel.titulo.collectAsStateWithLifecycle()

    val contenido by
    viewModel.contenido.collectAsStateWithLifecycle()

    val mensaje by
    viewModel.mensaje.collectAsStateWithLifecycle()

    val enviando by
    viewModel.enviando.collectAsStateWithLifecycle()

    val ultimoReporte by
    viewModel.ultimoReporte.collectAsStateWithLifecycle()

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    LaunchedEffect(mensaje) {

        if (mensaje.isNotBlank()) {

            snackbarHostState.showSnackbar(mensaje)

            viewModel.limpiarMensaje()
        }
    }

    Scaffold(

        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },

        contentWindowInsets = WindowInsets(0, 0, 0, 0)

    ) { paddingInterno ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .imePadding(),

            contentPadding = PaddingValues(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp)

        ) {

            // Encabezado
            item {

                Text(
                    text = "Consultas y reportes",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Comunicación con servicios web",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Estado de conexion
            item {

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Estado de conexión",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = when (estado) {

                                EstadoRed.Cargando ->
                                    "Cargando..."

                                is EstadoRed.Exito ->
                                    "Conexión exitosa"

                                is EstadoRed.Error ->
                                    "Error de conexión"
                            },

                            style = MaterialTheme.typography.titleLarge,

                            fontWeight = FontWeight.Bold,

                            color = if (estado is EstadoRed.Error)
                                MaterialTheme.colorScheme.error
                            else
                                MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = "API REST - JSONPlaceholder",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            // Formulario POST
            item {

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    Column(

                        modifier = Modifier.padding(16.dp),

                        verticalArrangement =
                            Arrangement.spacedBy(12.dp)

                    ) {

                        Text(
                            text = "Nuevo reporte",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Utiliza únicamente datos ficticios.",
                            style = MaterialTheme.typography.bodySmall
                        )

                        OutlinedTextField(
                            value = titulo,

                            onValueChange = {
                                viewModel.actualizarTitulo(it)
                            },

                            label = {
                                Text("Título del reporte")
                            },

                            modifier = Modifier.fillMaxWidth(),

                            singleLine = true,

                            enabled = !enviando
                        )

                        OutlinedTextField(
                            value = contenido,

                            onValueChange = {
                                viewModel.actualizarContenido(it)
                            },

                            label = {
                                Text("Descripción")
                            },

                            modifier = Modifier.fillMaxWidth(),

                            minLines = 3,

                            enabled = !enviando
                        )

                        Button(

                            onClick = {
                                viewModel.publicarReporte()
                            },

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),

                            enabled = !enviando

                        ) {

                            if (enviando) {

                                CircularProgressIndicator(
                                    modifier = Modifier.size(22.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )

                            } else {

                                Text("Enviar reporte (POST)")
                            }
                        }
                    }
                }
            }

            // Respuesta del ultimo POST
            ultimoReporte?.let { reporte ->

                item {

                    Text(
                        text = "Último reporte enviado",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    TarjetaReporte(reporte)

                    Text(
                        text = "Envío simulado por la API. " +
                                "No se almacena permanentemente.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            // Consulta GET
            item {

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    verticalAlignment =
                        Alignment.CenterVertically,

                    horizontalArrangement =
                        Arrangement.SpaceBetween

                ) {

                    Text(
                        text = "Reportes remotos",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )

                    TextButton(

                        onClick = {
                            viewModel.cargarReportes()
                        },

                        enabled =
                            estado !is EstadoRed.Cargando &&
                                    !enviando

                    ) {

                        Text("Actualizar")
                    }
                }
            }

            // Estados de red
            when (val resultado = estado) {

                EstadoRed.Cargando -> {

                    item {

                        Column(

                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally

                        ) {

                            CircularProgressIndicator()

                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )

                            Text("Consultando reportes...")
                        }
                    }
                }

                is EstadoRed.Exito -> {

                    item {

                        Text(
                            text = "${resultado.reportes.size} reportes obtenidos",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    items(
                        items = resultado.reportes,
                        key = { reporte -> reporte.id ?: 0 }
                    ) { reporte ->

                        TarjetaReporte(reporte)
                    }
                }

                is EstadoRed.Error -> {

                    item {

                        ElevatedCard(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp)
                        ) {

                            Column(

                                modifier = Modifier.padding(16.dp),

                                verticalArrangement =
                                    Arrangement.spacedBy(12.dp)

                            ) {

                                Text(
                                    text = resultado.mensaje,
                                    color = MaterialTheme.colorScheme.error
                                )

                                Button(
                                    onClick = {
                                        viewModel.cargarReportes()
                                    }
                                ) {

                                    Text("Reintentar")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TarjetaReporte(
    reporte: Reporte
) {

    ElevatedCard(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(16.dp)

    ) {

        Column(

            modifier = Modifier.padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(8.dp)

        ) {

            Text(
                text = "Reporte #${reporte.id ?: 0}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = reporte.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = reporte.body,
                style = MaterialTheme.typography.bodyMedium
            )

            HorizontalDivider()

            Text(
                text = "Usuario: ${reporte.userId}",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}
