package com.debabrata;

import com.debabrata.Users.User;
import com.debabrata.Products.Product;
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

        // Create Product with user info and product name
        Product product = new Product("John", "john@example.com", "Laptop");
        System.out.println(product); // Calls toString()
    }
}

