package com.ecommerce.decorator;

import com.ecommerce.CartComponent;

public class SeasonalDiscountDecorator extends CartDecorator {
    public SeasonalDiscountDecorator(CartComponent wrappee) {
        super(wrappee);
    }
    
    @Override
    public double calculateTotal() {
        System.out.println("Sezon indirimi uygulandı (%15).");
        return super.calculateTotal() * 0.85;
    }
}
