package com.elere.smartcourier.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Chat
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


@Composable
fun EnvioActions(
    onCallClick: () -> Unit,
    onWhatsAppClick: () -> Unit,
    onMapClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ActionItem(
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Call,
                    contentDescription = "Llamar"
                )
            },
            text = "Llamar",
            onClick = onCallClick
        )

        ActionItem(
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Chat,
                    contentDescription = "WhatsApp"
                )
            },
            text = "WhatsApp",
            onClick = onWhatsAppClick
        )

        ActionItem(
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Map,
                    contentDescription = "Navegar"
                )
            },
            text = "Navegar",
            onClick = onMapClick
        )
    }
}

@Composable
private fun ActionItem(
    icon: @Composable () -> Unit,
    text: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(onClick = onClick) {
            icon()
        }

        Text(text = text)
    }
}