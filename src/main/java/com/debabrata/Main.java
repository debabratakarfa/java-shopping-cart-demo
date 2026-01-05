package com.debabrata;

import com.debabrata.Users.User;
import com.debabrata.Products.Product;
import com.debabrata.Cart.Cart;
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
            System.out.println(user.getName() + " is an Adult user");
        }
        
        // Static method - called on class, not instance
        User guest = User.createGuest();
        System.out.println(guest); // Calls toString() for guest
        
        System.out.println(user); // Calls toString()

        // Create Product with UUID, product name, and price
        Product product = new Product(UUID.randomUUID(), "Laptop", 999.99);
        System.out.println(product); // Calls toString()

        // Create Cart with userId, productId, price, and quantity
        Cart cart = new Cart(
            user.getId().toString(),  // userId from User
            product.getId().toString(), // productId from Product
            product.getPrice(),        // price from Product
            2                          // quantity
        );
        System.out.println(cart); // Calls toString() to display cart
    }
}

