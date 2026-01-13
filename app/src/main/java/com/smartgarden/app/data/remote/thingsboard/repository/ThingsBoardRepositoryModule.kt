package com.smartgarden.app.data.remote.thingsboard.repository

import com.smartgarden.app.domain.repository.ThingsBoardRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ThingsBoardRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindThingsBoardRepository(
        thingsBoardRepositoryImpl: ThingsBoardRepositoryImpl
    ): com.smartgarden.app.domain.repository.ThingsBoardRepository
}
