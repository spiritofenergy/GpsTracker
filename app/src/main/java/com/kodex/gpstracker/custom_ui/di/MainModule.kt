package com.kodex.gpstracker.custom_ui.di

import android.app.Application
import com.kodex.gpstracker.location.data.LocationDataSharer
import com.kodex.gpstracker.utils.SettingsPreferenceManager
import com.kodex.gpstracker.utils.TimerManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class MainModule {

    @Provides
    @Singleton
    fun provideTimeManager(): TimerManager{
        return TimerManager()
    }

    @Provides
    @Singleton
    fun provideLocationFlow(): LocationDataSharer{
        return LocationDataSharer()

    }
    @Provides
    @Singleton
    fun provideSettingPreferencesManager(application: Application): SettingsPreferenceManager{
        return SettingsPreferenceManager(application)

    }
}