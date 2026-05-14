package com.ecommerce.decorator;

import com.ecommerce.CartComponent;

public class StudentDiscountDecorator extends CartDecorator {
    public StudentDiscountDecorator(CartComponent wrappee) {
        super(wrappee);
    }
    
    @Override
    public double calculateTotal() {
        System.out.println("Öğrenci indirimi uygulandı (%10).");
        return super.calculateTotal() * 0.90;
    }
}
