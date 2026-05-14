package com.ecommerce;

public class ProductFactory {
    public static Product createProduct(String type, String name, double price) {
        if (type == null) {
            throw new IllegalArgumentException("Ürün tipi null olamaz");
        }
        
        switch (type.toUpperCase()) {
            case "ELECTRONIC":
                return new ElectronicProduct(name, price);
            case "CLOTHING":
                return new ClothingProduct(name, price);
            case "FOOD":
                return new FoodProduct(name, price);
            default:
                throw new IllegalArgumentException("Geçersiz ürün tipi: " + type);
        }
    }
}
