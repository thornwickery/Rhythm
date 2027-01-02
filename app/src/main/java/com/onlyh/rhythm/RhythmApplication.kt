package com.onlyh.rhythm

import android.app.Application
import com.onlyh.rhythm.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RhythmApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@RhythmApplication)
            modules(appModule)
        }
    }
}
