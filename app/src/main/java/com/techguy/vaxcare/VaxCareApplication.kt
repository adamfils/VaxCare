package com.techguy.vaxcare

import android.app.Application
import com.techguy.vaxcare.BuildConfig
import com.techguy.vaxcare.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class VaxCareApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(if (BuildConfig.DEBUG) Level.ERROR else Level.NONE)
            androidContext(this@VaxCareApplication)
            modules(appModule)
        }
    }
}
