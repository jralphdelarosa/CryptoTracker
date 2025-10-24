package com.plcoding.cryptotracker

import android.app.Application
import com.plcoding.cryptotracker.crypto.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

/**
 * Created by John Ralph Dela Rosa on 10/21/2025.
 */
class CryptoTrackerApp: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@CryptoTrackerApp)
            androidLogger()

            modules(appModule)
        }
    }
}