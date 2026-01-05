package com.debabrata.Cart;

import java.util.UUID;

/**
 * Cart class representing a shopping cart item with user and product information.
 * 
 * This class contains:
 * <ul>
 *   <li>Cart ID - the unique identifier of the cart item</li>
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
    
    /** Unique identifier for the cart item (immutable once set) */
    private UUID cartId;
    
    /** Unique identifier of the user who owns this cart item */
    private String userId;
    
    /** Unique identifier of the product in the cart */
    private String productId;
    
    /** Price per unit of the product (must be non-negative) */
    private double price;
    
    /** Quantity of the product in the cart (must be non-negative) */
    private int quantity;
    
    /**
     * Default constructor that initializes all fields with default values.
     */
    public Cart() {
        this.cartId = UUID.randomUUID();
        this.userId = "";
        this.productId = "";
        this.price = 0.0;
        this.quantity = 0;
    }
    
    /**
     * Constructor that initializes all fields with provided values.
     * A unique cart ID is automatically generated.
     * 
     * @param userId The unique identifier of the user
     * @param productId The unique identifier of the product
     * @param price The price per unit of the product (must be non-negative)
     * @param quantity The quantity of the product (must be non-negative)
     * @throws IllegalArgumentException if price or quantity is negative
     */
    public Cart(String userId, String productId, double price, int quantity) {
        this.cartId = UUID.randomUUID();
        validatePriceAndQuantity(price, quantity);
        this.userId = userId;
        this.productId = productId;
        this.price = price;
        this.quantity = quantity;
    }
    
    /**
     * Constructor that initializes all fields including a specific cart ID.
     * This constructor is useful when you need to set a specific cart ID (e.g., when
     * deserializing from a database or external source).
     * 
     * @param cartId The unique identifier for the cart item (must not be null)
     * @param userId The unique identifier of the user
     * @param productId The unique identifier of the product
     * @param price The price per unit of the product (must be non-negative)
     * @param quantity The quantity of the product (must be non-negative)
     * @throws IllegalArgumentException if price or quantity is negative
     */
    public Cart(UUID cartId, String userId, String productId, double price, int quantity) {
        this.cartId = cartId;
        validatePriceAndQuantity(price, quantity);
        this.userId = userId;
        this.productId = productId;
        this.price = price;
        this.quantity = quantity;
    }
    
    /**
     * Validates that price and quantity are non-negative.
     * 
     * @param price The price to validate
     * @param quantity The quantity to validate
     * @throws IllegalArgumentException if price or quantity is negative
     */
    private void validatePriceAndQuantity(double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }
    }
    
    /**
     * Gets the unique identifier (UUID) of the cart item.
     * 
     * @return The UUID of the cart item (never null)
     */
    public UUID getCartId() {
        return cartId;
    }
    
    /**
     * Gets the user ID associated with this cart item.
     * 
     * @return The user ID who owns this cart item
     */
    public String getUserId() {
        return userId;
    }
    
    /**
     * Sets the user ID associated with this cart item.
     * 
     * @param userId The user ID to set
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    /**
     * Gets the product ID associated with this cart item.
     * 
     * @return The product ID in the cart
     */
    public String getProductId() {
        return productId;
    }
    
    /**
     * Sets the product ID associated with this cart item.
     * 
     * @param productId The product ID to set
     */
    public void setProductId(String productId) {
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
     * <p>The format includes all fields: cartId, userId, productId, price, quantity, and totalCartValue.
     * 
     * @return A string representation of this Cart in the format:
     *         "Cart{cartId=<uuid>, userId=..., productId=..., price=..., quantity=..., totalCartValue=...}"
     */
    @Override
    public String toString() {
        return "Cart{cartId=" + cartId + ", userId='" + userId + "', productId='" + productId + 
               "', price=" + price + ", quantity=" + quantity + 
               ", totalCartValue=" + calculateCartTotalValue() + "}";
    }
}

