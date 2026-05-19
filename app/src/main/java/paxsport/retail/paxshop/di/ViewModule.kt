package paxsport.retail.paxshop.di

import paxsport.retail.paxshop.ui.viewmodel.AppViewModel
import paxsport.retail.paxshop.ui.viewmodel.CartViewModel
import paxsport.retail.paxshop.ui.viewmodel.CheckoutViewModel
import paxsport.retail.paxshop.ui.viewmodel.IUHKOnboardingVM
import paxsport.retail.paxshop.ui.viewmodel.OrderViewModel
import paxsport.retail.paxshop.ui.viewmodel.ProductDetailsViewModel
import paxsport.retail.paxshop.ui.viewmodel.ProductViewModel
import paxsport.retail.paxshop.ui.viewmodel.IUHKSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        IUHKSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        IUHKOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}