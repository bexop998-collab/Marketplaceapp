package guzman.alberto.marketplaceapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import guzman.alberto.marketplaceapp.navigation.BottomNavigationBar
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import guzman.alberto.marketplaceapp.data.MarketplaceViewModel
import guzman.alberto.marketplaceapp.navigation.Screen
import guzman.alberto.marketplaceapp.ui.screens.ExploreScreen
import guzman.alberto.marketplaceapp.ui.screens.MyListingsScreen
import guzman.alberto.marketplaceapp.ui.screens.ProductDetailScreen
import guzman.alberto.marketplaceapp.ui.screens.ProfileScreen
import guzman.alberto.marketplaceapp.ui.screens.SellScreen

@Composable
fun MarketplaceApp() {
    val navController = rememberNavController()
    val viewModel: MarketplaceViewModel = viewModel()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            val isDetailScreen =
                currentRoute?.startsWith(Screen.ProductDetail.route.substringBefore('/')) == true
            if (!isDetailScreen) {
                BottomNavigationBar(
                    navController = navController,
                    currentRoute = currentRoute
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Explore.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Explore.route) {
                ExploreScreen(navController, viewModel)
            }
            composable(Screen.Sell.route) {
                SellScreen(navController, viewModel)
            }
            composable(Screen.MyListings.route) {
                MyListingsScreen(navController, viewModel)
            }
            composable(Screen.Profile.route) {
                ProfileScreen(navController, viewModel)
            }
            composable(
                route = Screen.ProductDetail.route,
                arguments = listOf(navArgument("productId") { type = NavType.IntType })
            ) { backStackEntry ->
                val productId = backStackEntry.arguments?.getInt("productId")
                if (productId != null) {
                    ProductDetailScreen(navController, viewModel, productId)
                }
            }
        }
    }
}


@Composable
fun BottomNavigationBar(navController: NavHostController, currentRoute: String?) {
    NavigationBar(
        containerColor = Color.White,
    ) {
        val navItems = listOf(Screen.Explore, Screen.Sell, Screen.MyListings, Screen.Profile)

        navItems.forEach { screen ->
            val selected = currentRoute == screen.route
            val isSellScreen = screen == Screen.Sell

            NavigationBarItem(
                icon = {
                    Icon(
                        screen.icon,
                        contentDescription = screen.title,
                        modifier = if (isSellScreen) Modifier.size(32.dp) else Modifier.size(24.dp)
                    )
                },
                label = { Text(screen.title, fontSize = 10.sp) },
                selected = selected,
                onClick = {
                    navController.navigate(screen.route) {
                        if (!isSellScreen) {
                            popUpTo(Screen.Explore.route) {
                                inclusive = false
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        } else {
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
    }
}