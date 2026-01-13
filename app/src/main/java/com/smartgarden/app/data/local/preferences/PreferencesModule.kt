package com.smartgarden.app.data.local.preferences

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PreferencesModule {
    // PreferencesManager đã được inject với @Inject constructor
    // Không cần provide thêm
}
