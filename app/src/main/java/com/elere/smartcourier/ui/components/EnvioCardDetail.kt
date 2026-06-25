package com.elere.smartcourier.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.elere.smartcourier.domain.model.Envio
import com.elere.smartcourier.ui.theme.CourierColors

@Composable
fun EnvioCardDetail(
    envio: Envio,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                InfoRow(
                    text = envio.cliente,
                    icon = Icons.Outlined.Person,
                    tint = CourierColors.Cliente,
                    textStyle = MaterialTheme.typography.titleLarge
                )

                StatusChip(envio.estado)
            }

            Spacer(modifier = Modifier.height(12.dp))

            InfoRow(
                text = envio.destino,
                icon = Icons.Outlined.LocationOn,
                tint = CourierColors.Destino,
                subtitle = "Destino",
                textStyle = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            InfoRow(
                text = envio.descripcion,
                icon = Icons.Outlined.Inventory2,
                tint = CourierColors.Paquete,
                subtitle = "Descripción",
                textStyle = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(8.dp))
            InfoRow(
                text = "$${envio.precio.toInt()}",
                icon = Icons.Outlined.AttachMoney,
                tint = CourierColors.Precio,
                subtitle = "Precio",
                textStyle = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(10.dp))
            InfoRow(
                text = envio.telefono,
                icon = Icons.Outlined.Call,
                tint = CourierColors.Telefono,
                subtitle = "Teléfono",
                textStyle = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))
            InfoRow(
                text = envio.origen,
                icon = Icons.Outlined.LocationOn,
                tint = CourierColors.Ubicacion,
                subtitle = "Retirar en",
                textStyle = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))
            InfoRow(
                text = "Google Maps",
                icon = Icons.Outlined.Map,
                tint = CourierColors.Mapa,
                subtitle = envio.destino,
                textStyle = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(8.dp))

        EnvioActions(
            onCallClick = {},
            onWhatsAppClick = {},
            onMapClick = {}
        )
    }
}