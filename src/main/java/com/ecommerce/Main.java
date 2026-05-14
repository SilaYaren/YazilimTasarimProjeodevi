package com.ecommerce;

import com.ecommerce.decorator.CartComponent;
import com.ecommerce.decorator.SeasonalDiscountDecorator;
import com.ecommerce.decorator.StudentDiscountDecorator;
import com.ecommerce.facade.CheckoutFacade;
import com.ecommerce.observer.EmailNotificationObserver;
import com.ecommerce.observer.OrderSubject;
import com.ecommerce.observer.SmsNotificationObserver;
import com.ecommerce.strategy.CreditCardStrategy;
import com.ecommerce.strategy.PaymentStrategy;

public class Main {
    public static void main(String[] args) {
        // Faz 1: Factory Method
        Product p1 = ProductFactory.createProduct("ELECTRONIC", "Laptop", 15000);
        Product p2 = ProductFactory.createProduct("CLOTHING", "T-Shirt", 300);
        
        Cart cart = new Cart();
        cart.addProduct(p1);
        cart.addProduct(p2);
        
        // Faz 2: Decorator
        CartComponent discountedCart = new SeasonalDiscountDecorator(
                                          new StudentDiscountDecorator(cart)
                                       );
        
        System.out.println("İndirimli Toplam: " + discountedCart.calculateTotal() + " TL");
        
        // Faz 3: Observer (Bildirimleri ayarlama)
        OrderSubject orderSubject = new OrderSubject();
        orderSubject.attach(new EmailNotificationObserver());
        orderSubject.attach(new SmsNotificationObserver());
        
        // Faz 3: Strategy (Ödeme yöntemini seçme)
        PaymentStrategy paymentMethod = new CreditCardStrategy();
        
        // Faz 2 + Faz 3: Facade ile checkout
        CheckoutFacade checkoutFacade = new CheckoutFacade(orderSubject);
        checkoutFacade.checkout(discountedCart, paymentMethod);
    }
}
