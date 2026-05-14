package com.ecommerce.facade;

import com.ecommerce.CartComponent;

public class CheckoutFacade {
    private InventoryService inventoryService;
    private PaymentService paymentService;
    private NotificationService notificationService;
    
    public CheckoutFacade() {
        this.inventoryService = new InventoryService();
        this.paymentService = new PaymentService();
        this.notificationService = new NotificationService();
    }
    
    public void checkout(CartComponent cart, String paymentMethod) {
        System.out.println("--- Checkout Süreci Başlıyor ---");
        if (inventoryService.checkInventory(cart)) {
            double total = cart.calculateTotal();
            paymentService.processPayment(paymentMethod, total);
            notificationService.sendNotification("Siparişiniz başarıyla alındı.");
        } else {
            System.out.println("Sipariş iptal edildi: Stok yetersiz.");
        }
        System.out.println("--- Checkout Süreci Tamamlandı ---");
    }
}
