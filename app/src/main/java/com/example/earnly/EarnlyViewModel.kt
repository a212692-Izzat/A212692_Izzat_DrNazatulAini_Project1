package com.example.earnly

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update // PENTING: Untuk guna .update

// USER
data class UserProfile(
    val name: String = "",
    val expertise: String = ""
)

// ORDER
data class OrderItem(
    val id: String,
    val title: String,
    val status: String = "Wait for seller..."
)

class EarnlyViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(UserProfile())
    val uiState: StateFlow<UserProfile> = _uiState.asStateFlow()
    private val _orders = MutableStateFlow<List<OrderItem>>(emptyList())
    val orders: StateFlow<List<OrderItem>> = _orders.asStateFlow()

    // Update Profile
    fun updateProfile(newName: String, newExpertise: String) {
        _uiState.value = UserProfile(
            name = newName,
            expertise = newExpertise
        )
    }

    // Add Order
    fun addOrder(serviceTitle: String) {
        val newOrder = OrderItem(
            id = "ER-${(10000..99999).random()}",
            title = serviceTitle
        )
        _orders.update { currentList ->
            currentList + newOrder
        }
    }
}