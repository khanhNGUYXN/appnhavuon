package com.smartgarden.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.smartgarden.app.data.local.dao.PlantDao
import com.smartgarden.app.data.local.entity.PlantEntity

@Database(
    entities = [PlantEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SmartGardenDatabase : RoomDatabase() {
    abstract fun plantDao(): PlantDao
}
