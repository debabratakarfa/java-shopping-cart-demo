package com.expresscom;

import com.expresscom.Users.User;
import com.expresscom.Products.Product;
import com.expresscom.Cart.Cart;
import com.expresscom.Coupons.Coupon;
import java.util.UUID;

// Using the class
public class Main {
    public static void main(String[] args) {
        // Create object (like 'new User()' in PHP)
        User user = new User(UUID.randomUUID(), "John", "john@example.com", 30);
        
        // Access via getters (not direct property access)
        System.out.println("Hi " + user.getName()); // Hi John
        
        // Modify via setters
        user.setAge(31);
        
        // Call methods
        if (user.isAdult()) {
            System.out.println(user.getName() + " is an Adult");
        }
        
        // Static method - called on class, not instance
        User guest = User.createGuest();

        // Create Product with UUID, product name, and price
        Product product = new Product(UUID.randomUUID(), "Laptop", 999.99);

        // Create Cart with userId, productId, price, and quantity
        Cart cart = new Cart(
            user.getId().toString(),  // userId from User
            product.getId().toString(), // productId from Product
            product.getPrice(),        // price from Product
            2                          // quantity
        );

        System.out.println(user.getName() + " (" + user.getId() + ")" + ", your Cart details here.");
        System.out.println("Product Name: " + product.getProductName() + " (" + product.getId() + ")");
        System.out.println("Product Price: " + product.getPrice() + " per unit");
        System.out.println("Product Quantity: " + cart.getQuantity());
        System.out.println("Cart total value: " + cart.calculateCartTotalValue());

        // Create Coupon with 10% discount
        Coupon discountCoupon = new Coupon(
            "SAVE10", 
            "Large Purchase Discount Coupon", 
            "Get 10% off on your total purchase.",
            1000.0
        );

        System.out.println("\nCoupon Details:");
        System.out.println("Coupon ID: " + discountCoupon.getCouponId());
        System.out.println("Coupon Name: " + discountCoupon.getName());
        System.out.println("Coupon Description: " + discountCoupon.getDescription());
        System.out.println("Coupon Condition: " + discountCoupon.getCondition());
        System.out.println("Minimum Cart Value: $" + discountCoupon.getMinimumCartValue());

    }
}

