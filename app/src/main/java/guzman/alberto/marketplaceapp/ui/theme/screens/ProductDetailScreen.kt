package guzman.alberto.marketplaceapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import guzman.alberto.marketplaceapp.data.MarketplaceViewModel

@Composable
fun ProductDetailScreen(
    navController: NavHostController,
    viewModel: MarketplaceViewModel,
    productId: Int
) {
    val product = viewModel.getProductById(productId)

    if (product == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Producto no encontrado.")
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(Color(0xFFE5E5E5), RoundedCornerShape(12.dp))
        ) {
            Text(
                "IMAGEN DEL PRODUCTO",
                modifier = Modifier.align(Alignment.Center),
                color = Color.Gray
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            product.title,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            product.price,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            if (product.condition != null) {
                Text(
                    product.condition,
                    modifier = Modifier
                        .background(Color(0xFFFFFDE7), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    fontSize = 12.sp
                )
                Spacer(Modifier.width(8.dp))
            }
            Text(
                "Categoría: ${product.category}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        Text(
            "Descripción",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            product.description,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(top = 4.dp)
        )

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        Text(
            "Vendedor",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Person,
                contentDescription = "Vendedor",
                modifier = Modifier.size(40.dp),
                tint = Color(0xFF4DB6AC)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(product.sellerName, fontWeight = FontWeight.Medium)
                Text(
                    product.sellerInfo,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Contactar al Vendedor", fontSize = 18.sp)
        }
    }
}