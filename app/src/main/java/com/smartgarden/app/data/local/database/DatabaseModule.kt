package com.smartgarden.app.data.local.database

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SmartGardenDatabase {
        return Room.databaseBuilder(
            context,
            SmartGardenDatabase::class.java,
            "smart_garden_database"
        ).build()
    }

    @Provides
    fun providePlantDao(database: SmartGardenDatabase) = database.plantDao()
}
