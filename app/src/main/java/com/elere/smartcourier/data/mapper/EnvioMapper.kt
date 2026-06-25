package com.elere.smartcourier.data.mapper

import com.elere.smartcourier.data.local.EnvioEntity
import com.elere.smartcourier.domain.model.Envio
import com.elere.smartcourier.domain.model.EstadoEnvio

fun EnvioEntity.toDomain(): Envio {
    return Envio(
        id = id.toString(),
        cliente = cliente,
        telefono = telefono,
        origen = origen,
        destino = destino,
        descripcion = descripcion,
        precio = precio,
        estado = EstadoEnvio.valueOf(estado)
    )
}

fun Envio.toEntity(): EnvioEntity {
    return EnvioEntity(
        id = id.toLongOrNull() ?: 0,
        cliente = cliente,
        telefono = telefono,
        origen = origen,
        destino = destino,
        descripcion = descripcion,
        precio = precio,
        estado = estado.name
    )
}