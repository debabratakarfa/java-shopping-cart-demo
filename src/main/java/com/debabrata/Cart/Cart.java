package com.debabrata.Cart;

import java.util.UUID;

/**
 * Cart class representing a shopping cart item with user and product information.
 * 
 * This class contains:
 * <ul>
 *   <li>User ID - the unique identifier of the user who owns the cart item</li>
 *   <li>Product ID - the unique identifier of the product in the cart</li>
 *   <li>Price - the price per unit of the product</li>
 *   <li>Quantity - the quantity of the product in the cart</li>
 * </ul>
 * 
 * <p>The class provides methods to calculate the total cart value based on
 * the price and quantity of items in the cart.
 * 
 * @author debabrata
 * @version 1.0
 * @since 1.0
 */
public class Cart {
    
    /** Unique identifier of the user who owns this cart item */
    private UUID userId;
    
    /** Unique identifier of the product in the cart */
    private UUID productId;
    
    /** Price per unit of the product (must be non-negative) */
    private double price;
    
    /** Quantity of the product in the cart (must be non-negative) */
    private int quantity;
    
    /** Total cart value (price * quantity) */
    private double totalCartValue;
    
    /**
     * Default constructor that initializes all fields with default values.
     * <ul>
     *   <li>UUIDs are initialized to null</li>
     *   <li>Price is initialized to 0.0</li>
     *   <li>Quantity is initialized to 0</li>
     * </ul>
     */
    public Cart() {
        this.userId = null;
        this.productId = null;
        this.price = 0.0;
        this.quantity = 0;
        this.totalCartValue = 0.0;
    }
    
    /**
     * Constructor that initializes all fields with provided values.
     * 
     * @param userId The unique identifier of the user (can be null)
     * @param productId The unique identifier of the product (can be null)
     * @param price The price per unit of the product (must be non-negative)
     * @param quantity The quantity of the product (must be non-negative)
     * @param totalCartValue The total cart value (price * quantity).
     *                       Must be non-negative
     * @throws IllegalArgumentException if price, quantity, or totalCartValue is negative
     */
    public Cart(UUID userId, UUID productId, double price, int quantity, double totalCartValue) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }
        if (totalCartValue < 0) {
            throw new IllegalArgumentException("Total cart value cannot be negative: " + totalCartValue);
        }
        this.userId = userId;
        this.productId = productId;
        this.price = price;
        this.quantity = quantity;
        this.totalCartValue = totalCartValue;
    }
    
    /**
     * Gets the user ID associated with this cart item.
     * 
     * @return The UUID of the user who owns this cart item (may be null)
     */
    public UUID getUserId() {
        return userId;
    }
    
    /**
     * Sets the user ID associated with this cart item.
     * 
     * @param userId The UUID of the user to set (can be null)
     */
    public void setUserId(UUID userId) {
        this.userId = userId;
    }
    
    /**
     * Gets the product ID associated with this cart item.
     * 
     * @return The UUID of the product in the cart (may be null)
     */
    public UUID getProductId() {
        return productId;
    }
    
    /**
     * Sets the product ID associated with this cart item.
     * 
     * @param productId The UUID of the product to set (can be null)
     */
    public void setProductId(UUID productId) {
        this.productId = productId;
    }
    
    /**
     * Gets the price per unit of the product.
     * 
     * @return The price per unit (always non-negative)
     */
    public double getPrice() {
        return price;
    }
    
    /**
     * Sets the price per unit of the product.
     * This method validates that the price is non-negative.
     * 
     * @param price The price per unit to set (must be non-negative)
     * @throws IllegalArgumentException if price is negative
     */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.price = price;
    }
    
    /**
     * Gets the quantity of the product in the cart.
     * 
     * @return The quantity of the product (always non-negative)
     */
    public int getQuantity() {
        return quantity;
    }
    
    /**
     * Sets the quantity of the product in the cart.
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
     * Calculates and returns the total cart value.
     * <p>The total is calculated as: price * quantity
     * 
     * <p>Example:
     * <pre>
     * Cart cart = new Cart(userId, productId, 10.50, 3);
     * double total = cart.calculateCartTotalValue(); // Returns 31.50
     * </pre>
     * 
     * @return The total cart value (price * quantity), always non-negative
     */
    public double calculateCartTotalValue() {
        return price * quantity;
    }
    
    /**
     * Returns a string representation of the Cart object.
     * <p>The format includes all fields: userId, productId, price, quantity, and totalCartValue.
     * 
     * @return A string representation of this Cart in the format:
     *         "Cart{userId=<uuid>, productId=<uuid>, price=..., quantity=..., totalCartValue=...}"
     */
    @Override
    public String toString() {
        return "Cart{userId=" + userId + ", productId=" + productId + 
               ", price=" + price + ", quantity=" + quantity + 
               ", totalCartValue=" + totalCartValue + "}";
    }
}

