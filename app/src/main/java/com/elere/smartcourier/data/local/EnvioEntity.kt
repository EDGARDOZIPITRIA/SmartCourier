package com.elere.smartcourier.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "envios")
data class EnvioEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val cliente: String,
    val telefono: String,

    val origen: String,
    val destino: String,

    val descripcion: String,

    val precio: Double,

    val estado: String
)