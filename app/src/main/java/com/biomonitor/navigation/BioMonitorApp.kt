
package com.biomonitor.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BioMonitorApp() {

    val navController = rememberNavController()

    val pantallas = listOf(
        Rutas.Sensores,
        Rutas.Pacientes,
        Rutas.Reportes
    )

    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val rutaActual =
        navBackStackEntry?.destination?.route

    Scaffold(

        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "BioMonitor",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors =
                    TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor =
                            MaterialTheme.colorScheme.primary,
                        titleContentColor =
                            MaterialTheme.colorScheme.onPrimary
                    )
            )
        },

        bottomBar = {

            NavigationBar {

                pantallas.forEach { pantalla ->

                    NavigationBarItem(

                        selected =
                            rutaActual == pantalla.ruta,

                        onClick = {

                            navController.navigate(pantalla.ruta) {

                                popUpTo(
                                    navController.graph
                                        .findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },

                        icon = {
                            Text(
                                text = when (pantalla) {
                                    Rutas.Sensores -> "📊"
                                    Rutas.Pacientes -> "👤"
                                    Rutas.Reportes -> "📋"
                                },
                                fontSize = 22.sp
                            )
                        },

                        label = {
                            Text(pantalla.titulo)
                        }
                    )
                }
            }
        }

    ) { paddingInterno ->

        BioMonitorNavHost(
            navController = navController,
            modifier = Modifier.padding(paddingInterno)
        )
    }
}
