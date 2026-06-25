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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.elere.smartcourier.data.local.EnvioEntity
import com.elere.smartcourier.data.local.SmartCourierDatabase
import com.elere.smartcourier.data.repository.EnviosRepository
import com.elere.smartcourier.ui.viewmodel.EnviosViewModel
import com.elere.smartcourier.ui.viewmodel.EnviosViewModelFactory
import androidx.compose.material3.Button

@Composable
fun NuevaRutaScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val database = Room.databaseBuilder(
        context,
        SmartCourierDatabase::class.java,
        "smartcourier_db"
    ).build()

    val repository = EnviosRepository(database.envioDao())

    val viewModel: EnviosViewModel = viewModel(
        factory = EnviosViewModelFactory(repository)
    )

    val envios by viewModel.envios.collectAsState()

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

        Button(
            onClick = {
                viewModel.agregarEnvio(
                    EnvioEntity(
                        cliente = "Cliente Room",
                        telefono = "099 000 000",
                        origen = "Tres Cruces",
                        destino = "Pocitos",
                        descripcion = "Paquete guardado en Room",
                        precio = 500.0,
                        estado = "PENDIENTE"
                    )
                )
            }
        ) {
            Text(text = "Guardar envío de prueba")
        }

        Text(text = "Envíos guardados: ${envios.size}")
    }
}