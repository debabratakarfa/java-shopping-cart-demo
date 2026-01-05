package com.debabrata.Products;

import java.util.UUID;

/**
 * Product class representing a cart item with user information and product details.
 * 
 * This class contains:
 * <ul>
 *   <li>Unique identifier (UUID) - automatically generated for each product</li>
 *   <li>User information (name and email)</li>
 *   <li>Product information (product name and quantity)</li>
 *   <li>Total cart value (calculated or provided)</li>
 * </ul>
 * 
 * <p>Each product instance is automatically assigned a unique UUID upon creation,
 * which serves as a unique identifier for the product throughout the application.
 * 
 * @author debabrata
 * @version 1.0
 */
public class Product {
    
    /** Unique identifier for the product (immutable once set) */
    private UUID id;
    
    /** User's name associated with this product/cart item */
    private String userName;
    
    /** User's email associated with this product/cart item */
    private String userEmail;
    
    /** Name of the product */
    private String productName;
    
    /** Quantity of the product */
    private int quantity;
    
    /** Total cart value (price * quantity) */
    private double totalCartValue;
    
    /**
     * Default constructor that initializes all fields with default values.
     * A unique UUID is automatically generated for the product.
     * <ul>
     *   <li>UUID is automatically generated</li>
     *   <li>Strings are initialized to empty strings</li>
     *   <li>Quantity is initialized to 0</li>
     *   <li>Total cart value is initialized to 0.0</li>
     * </ul>
     */
    public Product() {
        this.id = UUID.randomUUID();
        this.userName = "";
        this.userEmail = "";
        this.productName = "";
        this.quantity = 0;
        this.totalCartValue = 0.0;
    }
    
    /**
     * Constructor that initializes all fields with provided values.
     * A unique UUID is automatically generated for the product.
     * 
     * @param userName The name of the user associated with this product
     * @param userEmail The email of the user associated with this product
     * @param productName The name of the product
     * @param quantity The quantity of the product (must be non-negative)
     * @param totalCartValue The total cart value (price * quantity).
     *                       Must be non-negative
     * @throws IllegalArgumentException if quantity or totalCartValue is negative
     */
    public Product(String userName, String userEmail, String productName, int quantity, double totalCartValue) {
        this.id = UUID.randomUUID();
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }
        if (totalCartValue < 0) {
            throw new IllegalArgumentException("Total cart value cannot be negative: " + totalCartValue);
        }
        this.userName = userName;
        this.userEmail = userEmail;
        this.productName = productName;
        this.quantity = quantity;
        this.totalCartValue = totalCartValue;
    }
    
    /**
     * Constructor that initializes all fields including a specific UUID.
     * This constructor is useful when you need to set a specific UUID (e.g., when
     * deserializing from a database or external source).
     * 
     * @param id The unique identifier for the product (must not be null)
     * @param userName The name of the user associated with this product
     * @param userEmail The email of the user associated with this product
     * @param productName The name of the product
     * @param quantity The quantity of the product (must be non-negative)
     * @param totalCartValue The total cart value (price * quantity).
     *                       Must be non-negative
     * @throws IllegalArgumentException if quantity or totalCartValue is negative
     */
    public Product(UUID id, String userName, String userEmail, String productName, int quantity, double totalCartValue) {
        this.id = id;
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }
        if (totalCartValue < 0) {
            throw new IllegalArgumentException("Total cart value cannot be negative: " + totalCartValue);
        }
        this.userName = userName;
        this.userEmail = userEmail;
        this.productName = productName;
        this.quantity = quantity;
        this.totalCartValue = totalCartValue;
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
     * Gets the user's name associated with this product.
     * 
     * @return The user's name, or empty string if not set
     */
    public String getUserName() {
        return userName;
    }
    
    /**
     * Sets the user's name associated with this product.
     * 
     * @param userName The user's name to set (can be null or empty)
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    /**
     * Gets the user's email associated with this product.
     * 
     * @return The user's email, or empty string if not set
     */
    public String getUserEmail() {
        return userEmail;
    }
    
    /**
     * Sets the user's email associated with this product.
     * 
     * @param userEmail The user's email to set (can be null or empty)
     */
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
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
     * Gets the quantity of the product.
     * 
     * @return The quantity of the product (always non-negative)
     */
    public int getQuantity() {
        return quantity;
    }
    
    /**
     * Sets the quantity of the product.
     * This method validates that the quantity is non-negative.
     * 
     * @param quantity The quantity to set (must be non-negative)
     * @throws IllegalArgumentException if quantity is negative
     */
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }
        this.quantity = quantity;
    }
    
    /**
     * Gets the total cart value (price * quantity).
     * 
     * @return The total cart value (always non-negative)
     */
    public double getTotalCartValue() {
        return totalCartValue;
    }
    
    /**
     * Sets the total cart value.
     * This method validates that the total cart value is non-negative.
     * 
     * @param totalCartValue The total cart value to set (must be non-negative)
     * @throws IllegalArgumentException if totalCartValue is negative
     */
    public void setTotalCartValue(double totalCartValue) {
        if (totalCartValue < 0) {
            throw new IllegalArgumentException("Total cart value cannot be negative: " + totalCartValue);
        }
        this.totalCartValue = totalCartValue;
    }
    
    /**
     * Calculates and returns the total value.
     * 
     * Note: Currently returns the stored totalCartValue. In a full implementation,
     * this might calculate based on unit price * quantity if unit price were stored.
     * 
     * @return The total cart value
     */
    public double calculateTotalValue() {
        return totalCartValue;
    }
    
    /**
     * Returns a string representation of the Product object.
     * The format includes all fields: id, userName, userEmail, productName, quantity, and totalCartValue.
     * 
     * @return A string representation of this Product in the format:
     *         "Product{id=<uuid>, userName='...', userEmail='...', productName='...', quantity=..., totalCartValue=...}"
     */
    @Override
    public String toString() {
        return "Product{id=" + id + ", userName='" + userName + "', userEmail='" + userEmail + 
               "', productName='" + productName + "', quantity=" + quantity + 
               ", totalCartValue=" + totalCartValue + "}";
    }
}
