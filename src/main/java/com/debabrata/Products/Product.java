package com.debabrata.Products;

import java.util.UUID;

/**
 * Product class representing a cart item with user information and product details.
 * 
 * Each product instance is automatically assigned a unique UUID upon creation,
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
    
    /**
     * Default constructor that initializes all fields with default values.
     * A unique UUID is automatically generated for the product.
     */
    public Product() {
        this.id = UUID.randomUUID();
        this.userName = "";
        this.userEmail = "";
        this.productName = "";
    }
    
    /**
     * Constructor that initializes all fields with provided values.
     * A unique UUID is automatically generated for the product.
     * 
     * @param userName The name of the user associated with this product
     * @param userEmail The email of the user associated with this product
     * @param productName The name of the product
     */
    public Product(String userName, String userEmail, String productName) {
        this.id = UUID.randomUUID();
        this.userName = userName;
        this.userEmail = userEmail;
        this.productName = productName;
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
     */
    public Product(UUID id, String userName, String userEmail, String productName) {
        this.id = id;
        this.userName = userName;
        this.userEmail = userEmail;
        this.productName = productName;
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
     * Returns a string representation of the Product object.
     * The format includes all fields: id, userName, userEmail, and productName.
     * 
     * @return A string representation of this Product in the format:
     *         "Product{id=<uuid>, userName='...', userEmail='...', productName='...'}"
     */
    @Override
    public String toString() {
        return "Product{id=" + id + ", userName='" + userName + "', userEmail='" + userEmail + 
               "', productName='" + productName + "'}";
    }
}
