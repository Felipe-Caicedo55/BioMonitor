
package com.biomonitor.view.pacientes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.biomonitor.data.local.PacienteEntity
import com.biomonitor.viewmodel.PacienteViewModel

@Composable
fun PacientesScreen(
    viewModel: PacienteViewModel = viewModel()
) {

    val pacientes by
    viewModel.pacientes.collectAsStateWithLifecycle()

    val nombre by
    viewModel.nombre.collectAsStateWithLifecycle()

    val documento by
    viewModel.documento.collectAsStateWithLifecycle()

    val edad by
    viewModel.edad.collectAsStateWithLifecycle()

    val mensaje by
    viewModel.mensaje.collectAsStateWithLifecycle()

    val guardando by
    viewModel.guardando.collectAsStateWithLifecycle()

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    var pacienteSeleccionado by remember {
        mutableStateOf<PacienteEntity?>(null)
    }

    // Mensajes de confirmacion y error
    LaunchedEffect(mensaje) {

        if (mensaje.isNotBlank()) {

            snackbarHostState.showSnackbar(mensaje)

            viewModel.limpiarMensaje()
        }
    }

    // Confirmacion de eliminacion
    pacienteSeleccionado?.let { paciente ->

        AlertDialog(

            onDismissRequest = {
                pacienteSeleccionado = null
            },

            title = {
                Text("Eliminar paciente")
            },

            text = {
                Text(
                    "¿Deseas eliminar a ${paciente.nombre}? " +
                            "Esta acción no se puede deshacer."
                )
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        viewModel.eliminarPaciente(paciente)

                        pacienteSeleccionado = null
                    }
                ) {

                    Text(
                        text = "Eliminar",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        pacienteSeleccionado = null
                    }
                ) {

                    Text("Cancelar")
                }
            }
        )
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
                    text = "Gestión de pacientes",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Registro y almacenamiento local",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Contador de pacientes
            item {

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Pacientes registrados",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = pacientes.size.toString(),
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = "Almacenados en la base de datos local",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            // Formulario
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
                            text = "Nuevo paciente",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        OutlinedTextField(
                            value = nombre,
                            onValueChange = {
                                viewModel.actualizarNombre(it)
                            },
                            label = {
                                Text("Nombre completo")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            enabled = !guardando
                        )

                        OutlinedTextField(
                            value = documento,
                            onValueChange = {
                                viewModel.actualizarDocumento(it)
                            },
                            label = {
                                Text("Documento")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            enabled = !guardando
                        )

                        OutlinedTextField(
                            value = edad,
                            onValueChange = {
                                viewModel.actualizarEdad(it)
                            },
                            label = {
                                Text("Edad")
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            enabled = !guardando
                        )

                        Button(

                            onClick = {
                                viewModel.registrarPaciente()
                            },

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),

                            enabled = !guardando

                        ) {

                            if (guardando) {

                                CircularProgressIndicator(
                                    modifier = Modifier.size(22.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.dp
                                )

                            } else {

                                Text("Registrar paciente")
                            }
                        }
                    }
                }
            }

            // Encabezado de la lista
            item {

                Text(
                    text = "Pacientes registrados",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            // Mensaje cuando la lista esta vacia
            if (pacientes.isEmpty()) {

                item {

                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    ) {

                        Column(

                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally

                        ) {

                            Text(
                                text = "No hay pacientes registrados",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text = "Utiliza el formulario para agregar un paciente",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            // Lista reactiva de pacientes
            items(
                items = pacientes,
                key = { paciente -> paciente.id }
            ) { paciente ->

                TarjetaPaciente(

                    paciente = paciente,

                    onEliminar = {
                        pacienteSeleccionado = paciente
                    }
                )
            }

            // Informacion inferior
            item {

                Text(
                    text = "Datos almacenados localmente mediante Room",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun TarjetaPaciente(
    paciente: PacienteEntity,
    onEliminar: () -> Unit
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
                text = paciente.nombre,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Documento: ${paciente.documento}",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Edad: ${paciente.edad} años",
                style = MaterialTheme.typography.bodyMedium
            )

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {

                TextButton(
                    onClick = onEliminar
                ) {

                    Text(
                        text = "Eliminar",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
