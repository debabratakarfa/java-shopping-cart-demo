package com.expresscom.Services;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.expresscom.Cart.Cart;
import com.expresscom.Products.Product;
import com.expresscom.Users.User;

/**
 * Service class for handling order-related business logic.
 * Provides methods to create and manage shopping cart orders.
 *
 * <p>This service encapsulates order creation and cart management operations,
 * following the Single Responsibility Principle.
 *
 * @author debabrata
 * @version 1.0
 * @since 1.0
 */
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    /**
     * Creates a new shopping cart for a user with a specific product and quantity.
     *
     * @param user The user creating the cart
     * @param product The product to add to the cart
     * @param quantity The quantity of the product
     * @return A new Cart instance
     * @throws IllegalArgumentException if user or product is null, or quantity is non-positive
     */
    public Cart createCart(User user, Product product, int quantity) {
        validateCartCreation(user, product, quantity);

        Cart cart = new Cart(
                user.getId().toString(),
                product.getId().toString(),
                product.getPrice(),
                quantity
        );

        logger.info("Cart created for user {} with product {} (qty: {})",
                user.getName(), product.getProductName(), quantity);

        return cart;
    }

    /**
     * Validates the parameters for cart creation.
     *
     * @param user The user to validate
     * @param product The product to validate
     * @param quantity The quantity to validate
     * @throws IllegalArgumentException if any parameter is invalid
     */
    private void validateCartCreation(User user, Product product, int quantity) {
        if (user == null) {
            logger.error("Cart creation failed: user is null");
            throw new IllegalArgumentException("User cannot be null");
        }
        if (product == null) {
            logger.error("Cart creation failed: product is null");
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity <= 0) {
            logger.error("Cart creation failed: invalid quantity: {}", quantity);
            throw new IllegalArgumentException("Quantity must be positive: " + quantity);
        }
    }

    /**
     * Calculates the total value of a cart.
     *
     * @param cart The cart to calculate the total for
     * @return The total value of the cart
     * @throws IllegalArgumentException if cart is null
     */
    public double calculateCartTotal(Cart cart) {
        if (cart == null) {
            logger.error("Cart total calculation failed: cart is null");
            throw new IllegalArgumentException("Cart cannot be null");
        }

        double total = cart.calculateCartTotalValue();
        logger.debug("Cart total calculated: ${}", total);

        return total;
    }

    /**
     * Creates a sample user for demonstration purposes.
     *
     * @param name The user's name
     * @param email The user's email
     * @param age The user's age
     * @return A new User instance
     * @throws IllegalArgumentException if name or email is null or empty, or age is invalid
     */
    public User createUser(String name, String email, int age) {
        if (name == null || name.trim().isEmpty()) {
            logger.error("User creation failed: name is null or empty");
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (email == null || email.trim().isEmpty()) {
            logger.error("User creation failed: email is null or empty");
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        User user = new User(UUID.randomUUID(), name, email, age);
        logger.info("User created: {} ({})", name, email);

        return user;
    }

    /**
     * Creates a sample product for demonstration purposes.
     *
     * @param productName The product name
     * @param price The product price
     * @return A new Product instance
     * @throws IllegalArgumentException if productName is null or empty, or price is negative
     */
    public Product createProduct(String productName, double price) {
        if (productName == null || productName.trim().isEmpty()) {
            logger.error("Product creation failed: product name is null or empty");
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (price < 0) {
            logger.error("Product creation failed: price is negative: {}", price);
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }

        Product product = new Product(UUID.randomUUID(), productName, price);
        logger.info("Product created: {} (${}) ", productName, price);

        return product;
    }
}
