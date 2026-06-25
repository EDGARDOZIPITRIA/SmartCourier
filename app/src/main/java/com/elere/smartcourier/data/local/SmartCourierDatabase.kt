package com.elere.smartcourier.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.elere.smartcourier.data.dao.EnvioDao

@Database(
    entities = [EnvioEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SmartCourierDatabase : RoomDatabase() {

    abstract fun envioDao(): EnvioDao
}