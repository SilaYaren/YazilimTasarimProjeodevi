package com.ecommerce.observer;

public class SmsNotificationObserver implements OrderObserver {
    @Override
    public void update(String message) {
        System.out.println("SMS Gönderildi: " + message);
    }
}
