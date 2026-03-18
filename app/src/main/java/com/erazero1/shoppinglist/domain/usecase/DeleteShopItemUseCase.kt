package com.erazero1.shoppinglist.domain.usecase

import com.erazero1.shoppinglist.domain.repository.ShopListRepository

class DeleteShopItemUseCase(private val repository: ShopListRepository) {
    fun deleteShopItem(id: Int) {
        repository.deleteShopItem(id)
    }
}