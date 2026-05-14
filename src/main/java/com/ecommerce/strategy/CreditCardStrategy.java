package com.ecommerce.strategy;

public class CreditCardStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Kredi kartı ile " + amount + " TL ödendi.");
    }
}
