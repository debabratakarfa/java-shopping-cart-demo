package com.expresscom.Products;

import java.util.UUID;

/**
 * Product class representing a product with a unique identifier and name.
 * 
 * @author debabrata
 * @version 1.0
 */
public class Product {
    
    /** Unique identifier for the product (immutable once set) */
    private UUID id;
    
    /** Name of the product */
    private String productName;
    
    /** Price of the product (must be non-negative) */
    private double price;
    
    /**
     * Constructor that initializes all fields including a specific UUID.
     * 
     * @param id The unique identifier for the product (must not be null)
     * @param productName The name of the product
     * @param price The price of the product (must be non-negative)
     * @throws IllegalArgumentException if price is negative
     */
    public Product(UUID id, String productName, double price) {
        this.id = id;
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.productName = productName;
        this.price = price;
    }
    
    /**
     * Gets the unique identifier (UUID) of the product.
     * 
     * @return The UUID of the product (never null)
     */
    public UUID getId() {
        return id;
    }
    
    /**
     * Gets the name of the product.
     * 
     * @return The product name, or empty string if not set
     */
    public String getProductName() {
        return productName;
    }
    
    /**
     * Sets the name of the product.
     * 
     * @param productName The product name to set (can be null or empty)
     */
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    /**
     * Gets the price of the product.
     * 
     * @return The price of the product (always non-negative)
     */
    public double getPrice() {
        return price;
    }
    
    /**
     * Sets the price of the product.
     * This method validates that the price is non-negative.
     * 
     * @param price The price to set (must be non-negative)
     * @throws IllegalArgumentException if price is negative
     */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.price = price;
    }
    
    /**
     * Returns a string representation of the Product object.
     * The format includes all fields: id, productName, and price.
     * 
     * @return A string representation of this Product in the format:
     *         "Product{id=<uuid>, productName='...', price=...}"
     */
    @Override
    public String toString() {
        return "Product{id=" + id + ", productName='" + productName + "', price=" + price + "}";
    }
}
