package com.debabrata.Products;

public class Product {
    
    // Instance variables (properties) - private for encapsulation
    private String name;
    private double price;
    private int quantity;
    
    // Default constructor
    public Product() {
        this.name = "";
        this.price = 0.0;
        this.quantity = 0;
    }
    
    // Constructor with all parameters
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    // Constructor with name and price (quantity defaults to 0)
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.quantity = 0;
    }
    
    // Getter methods
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    // Setter methods
    public void setName(String name) {
        this.name = name;
    }
    
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
    
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }
    
    // Method to calculate total value (price * quantity)
    public double calculateTotalValue() {
        return price * quantity;
    }
    
    // Override toString for string representation
    @Override
    public String toString() {
        return "Product{name='" + name + "', price=" + price + ", quantity=" + quantity + ", totalValue=" + calculateTotalValue() + "}";
    }
}

