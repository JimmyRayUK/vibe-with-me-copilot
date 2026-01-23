package uk.co.androidmcr.vibewithmecopilot

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import uk.co.androidmcr.vibewithmecopilot.di.appModule

class WakrApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@WakrApplication)
            modules(appModule)
        }
    }
}
