package guzman.alberto.marketplaceapp.data

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: String,
    val career: String? = null,
    val condition: String? = null,
    val sellerName: String = "Ricardo Local",
    val sellerInfo: String = "Universidad de los Andes, Miembro desde 2024",
    val imageUrl: String = "https://placehold.co/100x100/A0E7E5/000000?text=PROD"
)