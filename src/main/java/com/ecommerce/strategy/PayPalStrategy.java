package com.ecommerce.strategy;

public class PayPalStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("PayPal ile " + amount + " TL ödendi.");
    }
}
