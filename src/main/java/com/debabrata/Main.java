package com.debabrata;

import com.debabrata.Users.User;
import com.debabrata.Products.Product;

// Using the class
public class Main {
    public static void main(String[] args) {
        // Create object (like 'new User()' in PHP)
        User user = new User("John", "john@example.com", 30);
        
        // Access via getters (not direct property access)
        System.out.println(user.getName()); // John
        
        // Modify via setters
        user.setAge(31);
        
        // Call methods
        if (user.isAdult()) {
            System.out.println("Adult user");
        }
        
        // Static method - called on class, not instance
        User guest = User.createGuest();
        
        System.out.println(user); // Calls toString()
        System.out.println(guest); // Calls toString() for guest

        Product product = new Product("Laptop", 999.99, 5);
        double total = product.calculateTotalValue(); // Returns 4999.95
        System.out.println("Total value: " + total);
        System.out.println(product); // Calls toString()
    }
}

