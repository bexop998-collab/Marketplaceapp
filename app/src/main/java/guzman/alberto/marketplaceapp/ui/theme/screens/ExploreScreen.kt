package guzman.alberto.marketplaceapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import guzman.alberto.marketplaceapp.data.MarketplaceViewModel
import guzman.alberto.marketplaceapp.ui.components.FilterTab
import guzman.alberto.marketplaceapp.ui.components.ProductCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(navController: NavHostController, viewModel: MarketplaceViewModel) {

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Materiales") }
    val filteredProducts = remember(searchQuery, selectedCategory) {
        viewModel.filterProducts(searchQuery, selectedCategory)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Buscar materiales y libros") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            shape = RoundedCornerShape(24.dp)
        )

        Spacer(Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier.fillMaxWidth().padding(start = 8.dp)
        ) {
            FilterTab(
                title = "Materiales",
                isSelected = selectedCategory == "Materiales",
                onClick = { selectedCategory = "Materiales" }
            )
            FilterTab(
                title = "Libros",
                isSelected = selectedCategory == "Libros",
                onClick = { selectedCategory = "Libros" }
            )
            FilterTab(
                title = "Todos",
                isSelected = selectedCategory == "Todos",
                onClick = { selectedCategory = "Todos" }
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            "Anuncios Destacados",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
            items(filteredProducts) { product ->
                ProductCard(
                    product = product,
                    onClick = {
                        navController.navigate(guzman.alberto.marketplaceapp.navigation.Screen.ProductDetail.createRoute(product.id))
                    }
                )
            }
        }
    }
}