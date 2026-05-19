package paxsport.retail.paxshop.ui.state

data class CartItemUiState(
    val productId: Int,
    val name: String,
    val price: Double,
    val quantity: Int,
    val imageUrl: String? = null,
)