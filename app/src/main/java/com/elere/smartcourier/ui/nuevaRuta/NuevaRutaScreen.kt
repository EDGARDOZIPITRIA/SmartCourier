package com.elere.smartcourier.ui.nuevaRuta

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.elere.smartcourier.domain.model.Envio
import com.elere.smartcourier.domain.model.EstadoEnvio
import com.elere.smartcourier.ui.components.EnvioCardCompact
import androidx.navigation.NavController
import com.elere.smartcourier.navigation.Screen

@Composable
fun NuevaRutaScreen(
    navController: NavController
) {

    val envioPrueba = Envio(
        cliente = "Juan Pérez",
        telefono = "099 123 456",
        origen = "Tres Cruces",
        destino = "Ciudad Vieja",
        descripcion = "Paquete pequeño",
        precio = 350.0,
        estado = EstadoEnvio.PENDIENTE
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Nueva Ruta")

        Spacer(modifier = Modifier.height(16.dp))

        EnvioCardCompact(
            envio = envioPrueba,
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                navController.navigate(Screen.DetalleEnvio.route)
            }
        )
    }
}