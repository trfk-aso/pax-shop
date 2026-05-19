package paxsport.retail.paxshop.ui.composable.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import paxsport.retail.paxshop.ui.composable.screen.cart.CartScreen
import paxsport.retail.paxshop.ui.composable.screen.checkout.CheckoutScreen
import paxsport.retail.paxshop.ui.composable.screen.home.HomeScreen
import paxsport.retail.paxshop.ui.composable.screen.onboarding.OnboardingScreen
import paxsport.retail.paxshop.ui.composable.screen.order.OrdersScreen
import paxsport.retail.paxshop.ui.composable.screen.productdetails.ProductDetailsScreen
import paxsport.retail.paxshop.ui.composable.screen.settings.SettingsScreen
import paxsport.retail.paxshop.ui.composable.screen.splash.SplashScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = NavRoute.Splash,
        modifier = modifier,
    ) {
        composable<NavRoute.Splash> {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(route = NavRoute.Home) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate(route = NavRoute.Onboarding) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoute.Onboarding> {
            OnboardingScreen(
                onGetStarted = {
                    navController.navigate(route = NavRoute.Home) {
                        popUpTo(NavRoute.Onboarding) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoute.Home> {
            HomeScreen(
                onProductClick = { productId ->
                    navController.navigate(route = NavRoute.ProductDetails(id = productId))
                },
                onCartClick = {
                    navController.navigate(route = NavRoute.Cart)
                }
            )
        }

        composable<NavRoute.ProductDetails> { backStackEntry ->
            val route: NavRoute.ProductDetails = backStackEntry.toRoute()
            ProductDetailsScreen(
                productId = route.id,
                onBack = { navController.popBackStack() },
            )
        }

        composable<NavRoute.Cart> {
            CartScreen(
                onProceedToCheckout = {
                    navController.navigate(route = NavRoute.Checkout)
                }
            )
        }

        composable<NavRoute.Checkout> {
            CheckoutScreen(
                onBack = { navController.popBackStack() },
                onOrderPlaced = {
                    navController.navigate(route = NavRoute.Orders) {
                        popUpTo(NavRoute.Home)
                    }
                }
            )
        }

        composable<NavRoute.Orders> {
            OrdersScreen()
        }

        composable<NavRoute.Settings> {
            SettingsScreen()
        }
    }
}