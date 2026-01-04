package com.debabrata.Users;
import java.util.UUID;

public class User {
    
    // Instance variables (properties) - private by default in good practice
    private UUID id;
    private String name;
    private String email;
    private Integer age;

    // Constructor - called when creating new object
    public User(String name, String email, Integer age) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.email = email;
        this.age = age;
    }
    
    // Constructor with UUID (for cases where you want to set a specific UUID)
    public User(UUID id, String name, String email, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    // Getter methods - public by default
    public UUID getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public int getAge() {
        return age;
    }

    // Setter methods - public by default
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (age > 0 && age < 100) {
            this.age = age;
        }
    }

    // Instance method
    public boolean isAdult() {
        return age >= 18;
    }

    // Static method (belongs to class, not instance)
    public static User createGuest() {
        return new User("Guest", "guest@example.com", 0);
    }
    
    // Override toString for string representation
    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "', age=" + age + "}";
    }
    
}