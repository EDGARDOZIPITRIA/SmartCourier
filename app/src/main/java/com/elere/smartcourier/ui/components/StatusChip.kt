package com.elere.smartcourier.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.elere.smartcourier.domain.model.EstadoEnvio

@Composable
fun StatusChip(
    estado: EstadoEnvio
) {

    val (texto, color) = when (estado) {

        EstadoEnvio.PENDIENTE ->
            "Pendiente" to Color(0xFFFF9800)

        EstadoEnvio.EN_CAMINO ->
            "En camino" to Color(0xFF2196F3)

        EstadoEnvio.ENTREGADO ->
            "Entregado" to Color(0xFF4CAF50)
    }

    Text(
        text = texto,
        color = Color.White,
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier
            .background(
                color = color,
                shape = RoundedCornerShape(50)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}