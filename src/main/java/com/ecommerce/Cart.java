package com.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> products = new ArrayList<>();
    
    public void addProduct(Product product) {
        products.add(product);
    }
    
    public double calculateTotal(String discountType) {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        
        // Kötü Tasarım: İndirim kuralları if-else ile buraya gömülü
        if (discountType != null) {
            if (discountType.equals("STUDENT")) {
                total = total * 0.90;
            } else if (discountType.equals("SEASONAL")) {
                total = total * 0.85;
            } else if (discountType.equals("BLACK_FRIDAY")) {
                total = total * 0.70;
            }
        }
        
        return total;
    }
    
    public void checkout(String paymentMethod) {
        // Kötü Tasarım: Ödeme işlemi if-else ile burada
        if (paymentMethod.equals("CREDIT_CARD")) {
            System.out.println("Kredi kartı ile ödeme yapıldı.");
        } else if (paymentMethod.equals("PAYPAL")) {
            System.out.println("PayPal ile ödeme yapıldı.");
        }
        
        // Kötü Tasarım: Bildirim işlemleri aynı metodun içinde
        System.out.println("Müşteriye E-posta gönderildi: Siparişiniz alındı.");
        System.out.println("Müşteriye SMS gönderildi: Siparişiniz alındı.");
    }
}
