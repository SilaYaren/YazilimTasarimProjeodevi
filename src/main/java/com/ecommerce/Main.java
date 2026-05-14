package com.ecommerce;

public class Main {
    public static void main(String[] args) {
        // Kötü Tasarım: Nesne yaratımı doğrudan Main içinde ve esnek değil
        Product p1 = new Product("Laptop", 15000, "ELECTRONIC");
        Product p2 = new Product("T-Shirt", 300, "CLOTHING");
        
        Cart cart = new Cart();
        cart.addProduct(p1);
        cart.addProduct(p2);
        
        double total = cart.calculateTotal("STUDENT");
        System.out.println("Toplam tutar: " + total + " TL");
        
        cart.checkout("CREDIT_CARD");
    }
}
