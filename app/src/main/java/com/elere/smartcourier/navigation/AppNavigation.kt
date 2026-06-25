package com.elere.smartcourier.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.elere.smartcourier.ui.historial.HistorialScreen
import com.elere.smartcourier.ui.nuevaRuta.NuevaRutaScreen
import com.elere.smartcourier.ui.home.HomeScreen
import androidx.compose.ui.Modifier
import com.elere.smartcourier.ui.detalleEnvio.DetalleEnvioScreen


@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        composable(Screen.NuevaRuta.route) {
            NuevaRutaScreen(navController)
        }

        composable(Screen.Historial.route) {
            HistorialScreen()
        }

        composable(Screen.DetalleEnvio.route) {
            DetalleEnvioScreen()
        }
    }
}