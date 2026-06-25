package com.elere.smartcourier.domain.model

data class Envio(
    val id: String = "",
    val cliente: String = "",
    val telefono: String = "",
    val origen: String = "",
    val destino: String = "",
    val descripcion: String = "",
    val precio: Double = 0.0,
    val estado: EstadoEnvio = EstadoEnvio.PENDIENTE,
    val fechaCreacion: Long = System.currentTimeMillis()
)