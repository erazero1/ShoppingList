package com.erazero1.shoppinglist.domain.usecase

import com.erazero1.shoppinglist.domain.model.ShopItem
import com.erazero1.shoppinglist.domain.repository.ShopListRepository

class GetShopListUseCase(private val repository: ShopListRepository) {
    fun getShopList(): List<ShopItem> {
        return repository.getShopList()
    }
}