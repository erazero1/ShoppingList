package com.erazero1.shoppinglist.domain.usecase

import com.erazero1.shoppinglist.domain.model.ShopItem
import com.erazero1.shoppinglist.domain.repository.ShopListRepository

class EditShopItemUseCase(private val repository: ShopListRepository) {
    fun editShopItem(item: ShopItem) {
        repository.editShopItem(item)
    }
}