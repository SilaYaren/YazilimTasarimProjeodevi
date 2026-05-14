package com.ecommerce.facade;

import com.ecommerce.strategy.PaymentStrategy;

public class PaymentService {
    public void processPayment(PaymentStrategy strategy, double amount) {
        strategy.pay(amount);
    }
}
