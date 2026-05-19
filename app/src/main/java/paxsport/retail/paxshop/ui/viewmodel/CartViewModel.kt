package paxsport.retail.paxshop.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import paxsport.retail.paxshop.data.repository.CartRepository
import paxsport.retail.paxshop.data.repository.ProductRepository
import paxsport.retail.paxshop.ui.state.CartItemUiState
import paxsport.retail.paxshop.ui.state.DataUiState

class CartViewModel(
    private val cartRepository: CartRepository,
    private val productRepository: ProductRepository,
) : ViewModel() {
    private val _cartItemsState =
        MutableStateFlow<DataUiState<List<CartItemUiState>>>(DataUiState.Initial)
    val cartItemsState: StateFlow<DataUiState<List<CartItemUiState>>>
        get() = _cartItemsState.asStateFlow()

    val cartItems = _cartItemsState.map { state ->
        if (state is DataUiState.Populated) state.data else emptyList()
    }

    private val _cartTotal = MutableStateFlow<Double>(0.0)
    val cartTotal: StateFlow<Double>
        get() = _cartTotal.asStateFlow()

    init {
        observeCartItems()
    }

    private fun observeCartItems() {
        viewModelScope.launch {
            combine(
                cartRepository.observeAll(),
                productRepository.observeAll()
            ) { cartItems, products ->

                val productsMap = products.associateBy { it.id }

                val uiItems = cartItems.mapNotNull { cartItem ->
                    productsMap[cartItem.id]?.let { product ->
                        CartItemUiState(
                            productId = product.id,
                            name = product.name,
                            price = product.price,
                            quantity = cartItem.quantity,
                            imageUrl = product.imageUrl,
                        )
                    }
                }

                if (uiItems.isEmpty()) {
                    _cartTotal.value = 0.0
                    DataUiState.Empty
                } else {
                    _cartTotal.value = calculateTotalPrice(uiItems)
                    DataUiState.Populated(uiItems)
                }
            }.collect { state ->
                _cartItemsState.value = state
            }
        }
    }

    fun incrementProductInCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(productId)
        }
    }

    fun deleteFromCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.deleteById(productId)
        }
    }

    fun decrementItemInCart(productId: Int) {
        viewModelScope.launch {
            productRepository.getById(productId)?.let { product ->
                cartRepository.decrementProductQuantityOrRemove(product)
            }
        }
    }

    fun increaseQuantity(item: CartItemUiState) {
        incrementProductInCart(item.productId)
    }

    fun decreaseQuantity(item: CartItemUiState) {
        decrementItemInCart(item.productId)
    }

    fun removeFromCart(item: CartItemUiState) {
        deleteFromCart(item.productId)
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.deleteAll()
        }
    }

    private fun calculateTotalPrice(items: List<CartItemUiState>): Double = items.sumOf { item ->
        item.price * item.quantity
    }
}