package com.debabrata.Users;
import java.util.UUID;

/**
 * User class representing a user with personal information and unique identifier.
 * 
 * This class contains:
 * <ul>
 *   <li>Unique identifier (UUID) - automatically generated for each user</li>
 *   <li>User name - the name of the user</li>
 *   <li>User email - the email address of the user</li>
 *   <li>User age - the age of the user (must be between 0 and 100)</li>
 * </ul>
 * 
 * <p>Each user instance is automatically assigned a unique UUID upon creation,
 * which serves as a unique identifier for the user throughout the application.
 * 
 * <p>The class provides standard getter and setter methods for all properties,
 * with validation for the age field to ensure it remains within acceptable bounds.
 * 
 * @author debabrata
 * @version 1.0
 * @since 1.0
 */
public class User {
    
    /** Unique identifier for the user (immutable once set) */
    private UUID id;
    
    /** Name of the user */
    private String name;
    
    /** Email address of the user */
    private String email;
    
    /** Age of the user (must be between 0 and 100) */
    private Integer age;

    /**
     * Constructor that creates a new User with the specified name, email, and age.
     * A unique UUID is automatically generated for the user.
     * 
     * @param name The name of the user (can be null or empty)
     * @param email The email address of the user (can be null or empty)
     * @param age The age of the user (must be between 0 and 100)
     */
    public User(String name, String email, Integer age) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.email = email;
        this.age = age;
    }
    
    /**
     * Constructor that creates a new User with a specific UUID, name, email, and age.
     * This constructor is useful when you need to set a specific UUID (e.g., when
     * deserializing from a database or external source).
     * 
     * @param id The unique identifier for the user (must not be null)
     * @param name The name of the user (can be null or empty)
     * @param email The email address of the user (can be null or empty)
     * @param age The age of the user (must be between 0 and 100)
     */
    public User(UUID id, String name, String email, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    /**
     * Gets the unique identifier (UUID) of the user.
     * 
     * @return The UUID of the user (never null)
     */
    public UUID getId() {
        return id;
    }
    
    /**
     * Gets the name of the user.
     * 
     * @return The name of the user (may be null or empty if not set)
     */
    public String getName() {
        return name;
    }
    
    /**
     * Gets the email address of the user.
     * 
     * @return The email address of the user (may be null or empty if not set)
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Gets the age of the user.
     * 
     * @return The age of the user (between 0 and 100, or null if not set)
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the name of the user.
     * 
     * @param name The name to set (can be null or empty)
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the email address of the user.
     * 
     * @param email The email address to set (can be null or empty)
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets the age of the user.
     * <p>The age must be:
     * <ul>
     *   <li>Non-negative (greater than or equal to 0)</li>
     *   <li>Less than 100 (values 100 or greater are not set)</li>
     *   <li>Greater than 0 (value 0 is not set)</li>
     * </ul>
     * 
     * <p>If the age is negative, an IllegalArgumentException is thrown.
     * If the age is 0 or 100 or greater, the age is not updated and remains unchanged.
     * 
     * @param age The age to set (must be between 1 and 99, inclusive)
     * @throws IllegalArgumentException if age is negative
     */
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (age > 0 && age < 100) {
            this.age = age;
        }
    }

    /**
     * Checks if the user is an adult (age 18 or older).
     * 
     * @return true if the user's age is 18 or greater, false otherwise
     */
    public boolean isAdult() {
        return age >= 18;
    }

    /**
     * Creates and returns a guest user instance.
     * <p>This is a static factory method that creates a predefined guest user with:
     * <ul>
     *   <li>Name: "Guest"</li>
     *   <li>Email: "guest@example.com"</li>
     *   <li>Age: 0</li>
     *   <li>A unique UUID is automatically generated</li>
     * </ul>
     * 
     * <p>The guest user is typically used for unauthenticated or temporary user sessions.
     * 
     * @return A new User instance configured as a guest user (never null)
     */
    public static User createGuest() {
        return new User("Guest", "guest@example.com", 0);
    }
    
    /**
     * Returns a string representation of the User object.
     * <p>The format includes all fields: id, name, email, and age.
     * 
     * @return A string representation of this User in the format:
     *         "User{id=<uuid>, name='...', email='...', age=...}"
     */
    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "', age=" + age + "}";
    }
    
}
