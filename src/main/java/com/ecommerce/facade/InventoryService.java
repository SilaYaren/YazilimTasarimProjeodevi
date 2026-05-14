package com.ecommerce.facade;

import com.ecommerce.CartComponent;

public class InventoryService {
    public boolean checkInventory(CartComponent cart) {
        System.out.println("Stok kontrolü yapılıyor...");
        return true; // Şimdilik hep stok var varsayıyoruz
    }
}
