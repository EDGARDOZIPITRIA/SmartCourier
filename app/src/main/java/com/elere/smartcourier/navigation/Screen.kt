package com.elere.smartcourier.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object NuevaRuta : Screen("nuevaRuta")
    object Historial : Screen("historial")
    object DetalleEnvio : Screen("detalleEnvio")
}