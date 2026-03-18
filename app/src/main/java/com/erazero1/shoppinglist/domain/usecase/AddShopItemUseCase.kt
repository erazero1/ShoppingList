package com.erazero1.shoppinglist.domain.usecase

import com.erazero1.shoppinglist.domain.model.ShopItem
import com.erazero1.shoppinglist.domain.repository.ShopListRepository

class AddShopItemUseCase(private val repository: ShopListRepository) {
    fun addShopItem(item: ShopItem) {
        repository.addShopItem(item)
    }
}