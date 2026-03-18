package com.erazero1.shoppinglist.domain.repository

import com.erazero1.shoppinglist.domain.model.ShopItem

interface ShopListRepository {
    fun addShopItem(item: ShopItem)
    fun deleteShopItem(id: Int)
    fun editShopItem(item: ShopItem)
    fun getShopItem(id: Int): ShopItem
    fun getShopList(): List<ShopItem>
}