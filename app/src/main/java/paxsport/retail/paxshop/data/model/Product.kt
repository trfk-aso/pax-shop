package paxsport.retail.paxshop.data.model

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val category: ProductCategory,
    val price: Double,
    val imageUrl: String,
)