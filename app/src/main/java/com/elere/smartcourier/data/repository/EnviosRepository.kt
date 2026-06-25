package com.elere.smartcourier.data.repository

import com.elere.smartcourier.data.dao.EnvioDao
import com.elere.smartcourier.data.local.EnvioEntity
import kotlinx.coroutines.flow.Flow

class EnviosRepository(
    private val envioDao: EnvioDao
) {

    fun obtenerEnvios(): Flow<List<EnvioEntity>> {
        return envioDao.obtenerEnvios()
    }

    suspend fun insertarEnvio(envio: EnvioEntity) {
        envioDao.insertarEnvio(envio)
    }

    suspend fun obtenerEnvioPorId(id: Long): EnvioEntity? {
        return envioDao.obtenerEnvioPorId(id)
    }
}