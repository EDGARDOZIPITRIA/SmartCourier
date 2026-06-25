package com.elere.smartcourier.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.elere.smartcourier.data.local.EnvioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EnvioDao {

    @Query("SELECT * FROM envios ORDER BY id DESC")
    fun obtenerEnvios(): Flow<List<EnvioEntity>>

    @Insert
    suspend fun insertarEnvio(envio: EnvioEntity)

    @Query("SELECT * FROM envios WHERE id = :id LIMIT 1")
    suspend fun obtenerEnvioPorId(id: Long): EnvioEntity?
}