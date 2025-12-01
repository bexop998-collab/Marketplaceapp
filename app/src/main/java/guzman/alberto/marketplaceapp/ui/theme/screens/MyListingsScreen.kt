package guzman.alberto.marketplaceapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import guzman.alberto.marketplaceapp.data.MarketplaceViewModel
import guzman.alberto.marketplaceapp.navigation.Screen
import guzman.alberto.marketplaceapp.ui.components.ListingItem

@Composable
fun MyListingsScreen(navController: NavHostController, viewModel: MarketplaceViewModel) {
    val listings = viewModel.products

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            "Mis Anuncios Publicados",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
        )

        LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
            items(listings) { product ->
                ListingItem(
                    product = product,
                    onClick = {
                        navController.navigate(Screen.ProductDetail.createRoute(product.id))
                    }
                )
            }
        }
    }
}