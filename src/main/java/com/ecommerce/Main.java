package com.ecommerce;

public class Main {
    public static void main(String[] args) {
        // İyileştirme (Faz 1): Nesne yaratımı Factory'e devredildi.
        Product p1 = ProductFactory.createProduct("ELECTRONIC", "Laptop", 15000);
        Product p2 = ProductFactory.createProduct("CLOTHING", "T-Shirt", 300);
        
        Cart cart = new Cart();
        cart.addProduct(p1);
        cart.addProduct(p2);
        
        double total = cart.calculateTotal("STUDENT");
        System.out.println("Toplam tutar: " + total + " TL");
        
        cart.checkout("CREDIT_CARD");
    }
}
