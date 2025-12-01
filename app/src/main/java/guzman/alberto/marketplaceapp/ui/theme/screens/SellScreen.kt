package guzman.alberto.marketplaceapp.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import guzman.alberto.marketplaceapp.data.MarketplaceViewModel
import guzman.alberto.marketplaceapp.navigation.Screen
import guzman.alberto.marketplaceapp.ui.components.DropdownSelector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SellScreen(navController: NavHostController, viewModel: MarketplaceViewModel) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Material") }
    var price by remember { mutableStateOf("") }
    var career by remember { mutableStateOf("Ingeniería de Software") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val categories = listOf("Material", "Libros", "Electrónicos", "Otros")
    val careers =
        listOf("Ingeniería de Software", "Ing. Civil", "Matemáticas", "Todas las carreras")

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Vender",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Título (Ej: Apuntes de Cálculo I)") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Describe tu producto...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(vertical = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DropdownSelector(
                label = "Categoría",
                options = categories,
                selectedOption = category,
                onOptionSelected = { category = it },
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            )

            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Precio (\$)") },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp)
            )
        }

        DropdownSelector(
            label = "Carrera (opcional)",
            options = careers,
            selectedOption = career,
            onOptionSelected = { career = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (imageUri != null) Color(0xFFC8E6C9) else Color(0xFFF0F0F0))
                .clickable(
                    onClick = { imagePickerLauncher.launch("image/*") },
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (imageUri == null) {
                    Icon(
                        Icons.Default.AddCircle,
                        contentDescription = "Añadir fotos",
                        tint = Color.Gray,
                        modifier = Modifier.size(32.dp)
                    )
                    Text("Añadir foto", color = Color.Gray, fontSize = 14.sp)
                } else {
                    Icon(
                        Icons.Default.Info,
                        contentDescription = "Foto seleccionada",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(32.dp)
                    )
                    Text("Foto seleccionada", color = MaterialTheme.colorScheme.primary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text(
                        "Lista para publicar",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                if (title.isNotBlank() && description.isNotBlank() && price.isNotBlank()) {
                    viewModel.addProduct(title, description, category, "$$price", career)
                    navController.popBackStack()
                    navController.navigate(Screen.MyListings.route)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            enabled = title.isNotBlank() && description.isNotBlank() && price.isNotBlank() && imageUri != null
        ) {
            Text("Publicar", fontSize = 18.sp)
        }
    }
}