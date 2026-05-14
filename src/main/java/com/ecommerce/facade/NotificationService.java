package com.ecommerce.facade;

public class NotificationService {
    public void sendNotification(String message) {
        // İleride Observer Pattern uygulanacak (Faz 3)
        System.out.println("Bildirim gönderildi: " + message);
    }
}
