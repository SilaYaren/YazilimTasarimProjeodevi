package com.ecommerce.facade;

public class PaymentService {
    public void processPayment(String method, double amount) {
        // İleride Strategy Pattern uygulanacak (Faz 3)
        System.out.println(method + " yöntemi ile " + amount + " TL ödeme alındı.");
    }
}
