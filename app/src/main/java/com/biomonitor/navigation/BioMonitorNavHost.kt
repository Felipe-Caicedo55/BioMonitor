
package com.biomonitor.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.biomonitor.view.sensores.SensoresScreen
import com.biomonitor.view.pacientes.PacientesScreen
import com.biomonitor.view.reportes.ReportesScreen

@Composable
fun BioMonitorNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    NavHost(
        navController = navController,
        startDestination = Rutas.Sensores.ruta,
        modifier = modifier
    ) {

        composable(Rutas.Sensores.ruta) {
            SensoresScreen()
        }

        composable(Rutas.Pacientes.ruta) {
            PacientesScreen()
        }

        composable(Rutas.Reportes.ruta) {
            ReportesScreen()
        }
    }
}
