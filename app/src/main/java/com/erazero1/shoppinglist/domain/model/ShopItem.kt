package com.erazero1.shoppinglist.domain.model

data class ShopItem(
    val id: Int,
    val name: String,
    val count: Int,
    val isEnabled: Boolean,
)