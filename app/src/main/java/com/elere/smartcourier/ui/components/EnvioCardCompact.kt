package com.elere.smartcourier.ui.components

import android.text.Layout
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.elere.smartcourier.domain.model.Envio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Card
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Person

import androidx.compose.material3.MaterialTheme
import com.elere.smartcourier.ui.theme.CourierColors
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.foundation.clickable


@Composable
fun EnvioCardCompact(
    envio: Envio,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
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
                    textStyle = MaterialTheme.typography.titleMedium
                )

                StatusChip(envio.estado)
            }

            Spacer(modifier = Modifier.height(12.dp))

            InfoRow(
                text = envio.destino,
                icon = Icons.Outlined.LocationOn,
                tint = CourierColors.Destino,
                textStyle = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(10.dp))

            InfoRow(
                text = "$${envio.precio.toInt()}",
                icon = Icons.Outlined.AttachMoney,
                tint = CourierColors.Precio,
                textStyle = MaterialTheme.typography.titleMedium
            )
        }

    }
}