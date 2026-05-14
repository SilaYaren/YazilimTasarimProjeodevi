package com.ecommerce.decorator;

import com.ecommerce.CartComponent;

public abstract class CartDecorator implements CartComponent {
    protected CartComponent wrappee;
    
    public CartDecorator(CartComponent wrappee) {
        this.wrappee = wrappee;
    }
    
    @Override
    public double calculateTotal() {
        return wrappee.calculateTotal();
    }
}
