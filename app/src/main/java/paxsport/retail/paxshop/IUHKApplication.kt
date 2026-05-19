package paxsport.retail.paxshop

import android.app.Application
import paxsport.retail.paxshop.di.dataModule
import paxsport.retail.paxshop.di.dispatcherModule
import paxsport.retail.paxshop.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class IUHKApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@IUHKApplication)
            modules(appModules)
        }
    }
}