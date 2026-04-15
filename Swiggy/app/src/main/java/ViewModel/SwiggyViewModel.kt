package com.example.swiggy.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.swiggy.data.model.*

class SwiggyViewModel : ViewModel() {
    val userName = "Abhinav Kumar"
    var searchQuery = mutableStateOf("")

    // Cart Items List
    private val _cartItems = mutableStateListOf<CartItem>()
    val cartItems: List<CartItem> = _cartItems

    // Order History for Profile Screen
    private val _orderHistory = mutableStateListOf<List<CartItem>>()
    val orderHistory: List<List<CartItem>> = _orderHistory

    // 11 Restaurants List
    val allRestaurants = listOf(
        Restaurant(1, "Pizza Palace", "Italian • Pizza", 4.3f, "25 mins", "Free", "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=400"),
        Restaurant(2, "Biryani Hub", "North Indian • Biryani", 4.5f, "35 mins", "₹30", "https://images.unsplash.com/photo-1589302168068-964664d93dc0?w=400"),
        Restaurant(3, "Burger Barn", "American • Burgers", 4.1f, "20 mins", "Free", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400"),
        Restaurant(4, "Dosa Corner", "South Indian", 4.6f, "15 mins", "₹20", "https://images.unsplash.com/photo-1589301760014-d929f3979dbc?w=400"),
        Restaurant(5, "Chinese Wok", "Chinese • Noodles", 4.0f, "30 mins", "₹40", "https://images.unsplash.com/photo-1526318896980-cf78c088247c?w=400"),
        Restaurant(6, "Sushi Samurai", "Japanese • Sushi", 4.7f, "45 mins", "Free", "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=400"),
        Restaurant(7, "Sweet Truth", "Desserts • Ice Cream", 4.4f, "15 mins", "Free", "https://images.unsplash.com/photo-1567206563064-6f60f40a2b57?w=400"),
        Restaurant(8, "Kebab King", "Mughlai • Tandoor", 4.2f, "40 mins", "₹50", "https://images.unsplash.com/photo-1599487488170-d11ec9c172f0?w=400"),
        Restaurant(9, "Subway Station", "Healthy • Salads", 3.9f, "20 mins", "₹25", "https://images.unsplash.com/photo-1534353473418-4cfa6c56fd38?w=400"),
        Restaurant(10, "Pasta Primavera", "Italian • Pasta", 4.3f, "25 mins", "Free", "https://images.unsplash.com/photo-1473093226795-af9932fe5856?w=400"),
        Restaurant(11, "Chai Sutta Bar", "Beverages • Snacks", 4.5f, "10 mins", "Free", "https://images.unsplash.com/photo-1544787210-282fe436336e?w=400")
    )

    fun addToCart(restaurant: Restaurant) {
        val food = FoodItem(restaurant.id, restaurant.name, "Signature Dish", 499, restaurant.imageUrl, true, restaurant.id)
        val existing = _cartItems.find { it.foodItem.id == food.id }
        if (existing != null) {
            val index = _cartItems.indexOf(existing)
            _cartItems[index] = existing.copy(quantity = existing.quantity + 1)
        } else {
            _cartItems.add(CartItem(food, 1))
        }
    }

    fun removeFromCart(cartItem: CartItem) {
        _cartItems.remove(cartItem)
    }

    fun completePayment() {
        if (_cartItems.isNotEmpty()) {
            _orderHistory.add(_cartItems.toList())
            _cartItems.clear()
        }
    }

    fun getTotalPrice(): Int = _cartItems.sumOf { it.foodItem.price * it.quantity }
}