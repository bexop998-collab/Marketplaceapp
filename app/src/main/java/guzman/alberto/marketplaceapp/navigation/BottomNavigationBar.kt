package guzman.alberto.marketplaceapp.navigation

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import guzman.alberto.marketplaceapp.navigation.Screen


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