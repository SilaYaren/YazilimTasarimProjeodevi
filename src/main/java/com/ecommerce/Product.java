package com.ecommerce;

public class Product {
    private String name;
    private double price;
    private String type; // "ELECTRONIC", "CLOTHING", "FOOD"

    public Product(String name, double price, String type) {
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getType() { return type; }
}
