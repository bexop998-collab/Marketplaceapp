package guzman.alberto.marketplaceapp.data

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.snapshots.SnapshotStateList


class MarketplaceViewModel : ViewModel() {
    private val _products = mutableStateListOf(
        Product(1, "Libro de Cálculo", "Libro de texto universitario en excelente estado.", "Libros", "$20.000", career = "Ing. Civil", condition = "Usado"),
        Product(2, "Teclado Mecánico", "Teclado compacto, ideal para programar.", "Electrónicos", "$50.000", condition = "Como nuevo"),
        Product(3, "Apuntes de Cálculo I", "Notas completas a mano, listos para estudiar.", "Material", "$250", career = "Ing. Civil"),
        Product(4, "Calculadora Científica", "Modelo profesional aprobado para exámenes.", "Electrónicos", "$300", career = "Todas"),
        Product(5, "Lápices y Cuadernos", "Pack de útiles básicos para empezar el semestre.", "Material", "$5.000", career = "Todas"),
    )
    val products: SnapshotStateList<Product> = _products
    private var nextId = 6

    fun addProduct(
        title: String,
        description: String,
        category: String,
        price: String,
        career: String
    ) {
        val newProduct = Product(
            id = nextId++,
            title = title,
            description = description,
            category = category,
            price = price,
            career = career,
            condition = "Nuevo",
            sellerName = "Ricardo Local",
            sellerInfo = "Universidad de los Andes, Miembro desde 2024"
        )
        _products.add(0, newProduct)
    }

    fun filterProducts(query: String, filterCategory: String): List<Product> {
        val normalizedQuery = query.trim().lowercase()

        return _products.filter { product ->

            val matchesCategory = when (filterCategory) {
                "Materiales" -> product.category.contains("material", ignoreCase = true) || product.category.contains("electrónicos", ignoreCase = true)
                "Libros" -> product.category.contains("libros", ignoreCase = true)
                "Todos" -> true
                else -> true
            }

            val matchesQuery = if (normalizedQuery.isBlank()) {
                true
            } else {
                product.title.lowercase().contains(normalizedQuery) ||
                        product.description.lowercase().contains(normalizedQuery)
            }

            matchesCategory && matchesQuery
        }
    }

    fun getProductById(id: Int): Product? {
        return _products.find { it.id == id }
    }
}