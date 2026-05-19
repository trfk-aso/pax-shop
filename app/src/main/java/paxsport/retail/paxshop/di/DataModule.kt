package paxsport.retail.paxshop.di

import org.koin.core.qualifier.named
import org.koin.dsl.module
import paxsport.retail.paxshop.data.repository.CartRepository
import paxsport.retail.paxshop.data.repository.IUHKOnboardingRepo
import paxsport.retail.paxshop.data.repository.OrderRepository

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single { paxsport.retail.paxshop.data.repository.ProductRepository }

    single {
        IUHKOnboardingRepo(
            iuhkOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}