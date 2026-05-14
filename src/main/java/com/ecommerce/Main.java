package com.ecommerce;

import com.ecommerce.decorator.CartDecorator;
import com.ecommerce.decorator.SeasonalDiscountDecorator;
import com.ecommerce.decorator.StudentDiscountDecorator;
import com.ecommerce.facade.CheckoutFacade;

public class Main {
    public static void main(String[] args) {
        // Faz 1: Factory Method kullanımı
        Product p1 = ProductFactory.createProduct("ELECTRONIC", "Laptop", 15000);
        Product p2 = ProductFactory.createProduct("CLOTHING", "T-Shirt", 300);
        
        Cart cart = new Cart();
        cart.addProduct(p1);
        cart.addProduct(p2);
        
        // Faz 2: Decorator kullanımı (İndirimleri üst üste ekleme)
        // Sadece sepet:
        System.out.println("İndirimsiz Toplam: " + cart.calculateTotal() + " TL");
        
        // Öğrenci + Sezon indirimi birlikte uygulansın
        CartComponent discountedCart = new SeasonalDiscountDecorator(
                                          new StudentDiscountDecorator(cart)
                                       );
        
        System.out.println("İndirimli Toplam: " + discountedCart.calculateTotal() + " TL");
        
        // Faz 2: Facade kullanımı (Karmaşık checkout sürecini basitleştirme)
        CheckoutFacade checkoutFacade = new CheckoutFacade();
        checkoutFacade.checkout(discountedCart, "CREDIT_CARD");
    }
}
