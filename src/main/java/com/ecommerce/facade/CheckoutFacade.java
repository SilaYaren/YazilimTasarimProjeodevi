package com.ecommerce.facade;

import com.ecommerce.CartComponent;
import com.ecommerce.strategy.PaymentStrategy;
import com.ecommerce.observer.OrderSubject;

public class CheckoutFacade {
    private InventoryService inventoryService;
    private PaymentService paymentService;
    private OrderSubject orderSubject;
    
    public CheckoutFacade(OrderSubject orderSubject) {
        this.inventoryService = new InventoryService();
        this.paymentService = new PaymentService();
        this.orderSubject = orderSubject;
    }
    
    public void checkout(CartComponent cart, PaymentStrategy paymentStrategy) {
        System.out.println("--- Checkout Süreci Başlıyor ---");
        if (inventoryService.checkInventory(cart)) {
            double total = cart.calculateTotal();
            paymentService.processPayment(paymentStrategy, total);
            orderSubject.notifyObservers("Siparişiniz başarıyla alındı. Tutar: " + total + " TL");
        } else {
            System.out.println("Sipariş iptal edildi: Stok yetersiz.");
        }
        System.out.println("--- Checkout Süreci Tamamlandı ---");
    }
}
