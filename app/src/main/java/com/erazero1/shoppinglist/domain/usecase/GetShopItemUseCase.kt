package com.erazero1.shoppinglist.domain.usecase

import com.erazero1.shoppinglist.domain.model.ShopItem
import com.erazero1.shoppinglist.domain.repository.ShopListRepository

class GetShopItemUseCase(private val repository: ShopListRepository) {
    fun getShopItem(id: Int): ShopItem {
        return repository.getShopItem(id)
    }
}