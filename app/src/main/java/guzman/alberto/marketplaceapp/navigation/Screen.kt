package guzman.alberto.marketplaceapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector


sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Explore : Screen("explore", "Explorar", Icons.Default.Search)
    object Sell : Screen("sell", "Vender", Icons.Default.AddCircle)
    object MyListings : Screen("mylistings", "Mis Anuncios", Icons.Default.List)
    object Profile : Screen("profile", "Perfil", Icons.Default.Person)

    object ProductDetail : Screen("product_detail/{productId}", "Detalles", Icons.Default.Info) {
        fun createRoute(productId: Int) = "product_detail/$productId"
    }
}