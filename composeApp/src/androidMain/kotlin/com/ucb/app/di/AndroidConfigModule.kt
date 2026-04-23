package com.ucb.app.di

import com.ucb.app.config.AppConfigRepositoryImpl
import com.ucb.app.config.DatabaseProvider
import com.ucb.app.config.RemoteConfigService
import com.ucb.app.config.data.AppConfigDao
import com.ucb.app.config.data.AppDatabase
import com.ucb.app.config.domain.AppConfigRepository
import com.ucb.app.eventlog.AppEventRepositoryImpl
import com.ucb.app.eventlog.EventRealtimeService
import com.ucb.app.eventlog.data.AppEventDao
import com.ucb.app.eventlog.domain.AppEventRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidConfigModule = module {

    single<AppDatabase> {
        DatabaseProvider.provideDatabase(androidContext())
    }

    single<AppConfigDao> {
        get<AppDatabase>().appConfigDao()
    }

    single<AppEventDao> {
        get<AppDatabase>().appEventDao()
    }

    single {
        RemoteConfigService()
    }

    single {
        EventRealtimeService()
    }

    single<AppConfigRepository> {
        AppConfigRepositoryImpl(
            appConfigDao = get(),
            remoteConfigService = get()
        )
    }

    single<AppEventRepository> {
        AppEventRepositoryImpl(
            appEventDao = get(),
            eventRealtimeService = get()
        )
    }
}