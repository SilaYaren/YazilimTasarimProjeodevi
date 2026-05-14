package com.ecommerce.observer;

public class EmailNotificationObserver implements OrderObserver {
    @Override
    public void update(String message) {
        System.out.println("E-posta Gönderildi: " + message);
    }
}
