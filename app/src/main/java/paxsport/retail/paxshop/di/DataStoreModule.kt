package paxsport.retail.paxshop.di

import paxsport.retail.paxshop.data.datastore.IUHKOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { IUHKOnboardingPrefs(androidContext()) }
}