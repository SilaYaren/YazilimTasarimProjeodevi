package com.ecommerce;

public class FoodProduct extends Product {
    public FoodProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public String getType() {
        return "FOOD";
    }
}
