# Java Learning Project

A Java learning project demonstrating fundamental Java concepts including classes, objects, methods, and unit testing.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Setup](#setup)
- [Building the Project](#building-the-project)
- [Running the Application](#running-the-application)
- [Running Tests](#running-tests)
- [Classes](#classes)
- [Usage Examples](#usage-examples)
- [Technologies Used](#technologies-used)

## 🎯 Overview

This project serves as a learning resource for Java programming fundamentals. It includes:

- Basic Java class structure and object-oriented programming concepts
- Simple applications demonstrating Java syntax
- User management class with getters, setters, and utility methods
- Comprehensive unit tests using JUnit 5

## ✨ Features

- **HelloWorld Application**: Simple "Hello World" program demonstrating basic Java syntax
- **User Class**: A complete User model class with:
  - Constructor with initialization
  - Getter and setter methods
  - Instance methods (e.g., `isAdult()`)
  - Static factory method (`createGuest()`)
  - String representation (`toString()`)
- **Product Class**: A Product model class representing products with:
  - Unique UUID identifier (must be provided)
  - Product name
  - Price (must be non-negative)
  - Validation for price values
- **Cart Class**: A Cart model class representing shopping cart items with:
  - Unique cart ID (UUID, automatically generated)
  - User ID and Product ID references (as String)
  - Price per unit (must be non-negative)
  - Quantity (must be non-negative)
  - Methods to calculate total cart value (price * quantity)
- **Coupon Class**: A Coupon model class representing discount coupons with:
  - Unique coupon ID (UUID, automatically generated)
  - Coupon name, description, and condition
  - Minimum cart value required to use the coupon (must be non-negative)
  - Validation for all parameters
- **Comprehensive Test Suite**: Unit tests covering User, Product, Cart, and Coupon classes with extensive test coverage
- **Maven Build System**: Standard Maven project structure for easy build and dependency management

## 📦 Prerequisites

- **Java Development Kit (JDK)**: Version 25 or compatible
- **Apache Maven**: Version 3.6.0 or higher
- **IDE** (Optional): IntelliJ IDEA, Eclipse, or VS Code with Java extensions

## 📁 Project Structure

```
com.expresscom/
├── pom.xml                          # Maven configuration file
├── README.md                        # Project documentation
├── .gitignore                       # Git ignore rules
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── expresscom/
    │               ├── HelloWorld.java    # Simple Hello World example
    │               ├── Main.java          # Main application demonstrating classes
    │               ├── Users/
    │               │   └── User.java      # User model class
    │               ├── Products/
    │               │   └── Product.java    # Product model class
    │               ├── Cart/
    │               │   └── Cart.java      # Cart model class
    │               └── Coupons/
    │                   └── Coupon.java    # Coupon model class
    └── test/
        └── java/
            └── com/
                └── expresscom/
                    ├── Users/
                    │   └── UserTest.java  # Unit tests for User class
                    ├── Products/
                    │   └── ProductTest.java  # Unit tests for Product class
                    ├── Cart/
                    │   └── CartTest.java  # Unit tests for Cart class
                    └── Coupons/
                        └── CouponTest.java  # Unit tests for Coupon class
```

## 🚀 Setup

1. **Clone or download the project**:
   ```bash
   git clone <repository-url>
   cd com.expresscom
   ```

2. **Verify Java installation**:
   ```bash
   java -version
   javac -version
   ```

3. **Verify Maven installation**:
   ```bash
   mvn -version
   ```

## 🔨 Building the Project

To compile the project and run all tests:

```bash
mvn clean compile
```

To build the project (compile and package):

```bash
mvn clean package
```

This will:
- Compile the source code
- Compile and run all tests
- Package the project into a JAR file in the `target/` directory

## ▶️ Running the Application

### Run HelloWorld

```bash
mvn exec:java -Dexec.mainClass="com.expresscom.HelloWorld"
```

Or using Java directly after compilation:

```bash
java -cp target/classes com.expresscom.HelloWorld
```

### Run Main Application

```bash
mvn exec:java -Dexec.mainClass="com.expresscom.Main"
```

Or using Java directly:

```bash
java -cp target/classes com.expresscom.Main
```

## 🧪 Running Tests

To run all tests:

```bash
mvn test
```

To run tests with verbose output:

```bash
mvn test -X
```

To run a specific test class:

```bash
mvn test -Dtest=UserTest
mvn test -Dtest=ProductTest
mvn test -Dtest=CartTest
mvn test -Dtest=CouponTest
```

Test reports will be generated in `target/surefire-reports/`

### Test Coverage

The project includes comprehensive unit tests:

- **UserTest**: Tests for User class including constructors, getters, setters, validation, and utility methods
- **ProductTest**: Tests for Product class including constructors, getters, setters, price validation, and string representation
- **CartTest**: Tests for Cart class including all constructors, getters, setters, validation, total calculation, and string representation
- **CouponTest**: Tests for Coupon class including constructors, getters, setters, validation for all parameters, and string representation

## 📚 Classes

### HelloWorld

A simple class demonstrating basic Java syntax and the entry point of a Java application.

**Key Concepts:**
- `main` method as application entry point
- Variable declarations with type safety
- String concatenation
- Console output using `System.out.println`

### User (com.expresscom.Users.User)

A model class representing a user with unique identifier, name, email, and age properties.

**Properties:**
- `id` (UUID): Unique identifier for the user (must be provided)
- `name` (String): User's name
- `email` (String): User's email address
- `age` (Integer): User's age (nullable)

**Methods:**
- `User(UUID id, String name, String email, Integer age)`: Constructor that requires UUID
- `getId()`, `getName()`, `getEmail()`, `getAge()`: Getter methods
- `setName(String)`, `setEmail(String)`, `setAge(int)`: Setter methods
  - `setAge()` validates age (must be between 1 and 99)
- `isAdult()`: Returns `true` if age is not null and >= 18, `false` otherwise
- `createGuest()`: Static factory method that returns a guest user with auto-generated UUID
- `toString()`: Returns string representation of the user

**Example:**
```java
import java.util.UUID;
import com.expresscom.Users.User;

User user = new User(UUID.randomUUID(), "John Doe", "john@example.com", 30);
System.out.println(user.getName());  // Output: John Doe
System.out.println(user.isAdult());  // Output: true

User guest = User.createGuest();     // Creates guest user with auto-generated UUID
```

### Product (com.expresscom.Products.Product)

A model class representing a product with unique identifier, name, and price.

**Properties:**
- `id` (UUID): Unique identifier for the product (must be provided)
- `productName` (String): Name of the product
- `price` (double): Price of the product (must be non-negative)

**Methods:**
- `Product(UUID id, String productName, double price)`: Constructor that requires UUID
  - Throws `IllegalArgumentException` if price is negative
- `getId()`, `getProductName()`, `getPrice()`: Getter methods
- `setProductName(String)`, `setPrice(double)`: Setter methods
  - `setPrice()` validates that price is non-negative
- `toString()`: Returns string representation of the product

**Example:**
```java
import java.util.UUID;
import com.expresscom.Products.Product;

Product product = new Product(UUID.randomUUID(), "Laptop", 999.99);
System.out.println(product.getId());        // Output: <UUID>
System.out.println(product.getProductName()); // Output: Laptop
System.out.println(product.getPrice());     // Output: 999.99
```

### Cart (com.expresscom.Cart.Cart)

A model class representing a shopping cart item with user and product information, including pricing and quantity.

**Properties:**
- `cartId` (UUID): Unique identifier for the cart item (automatically generated)
- `userId` (String): Unique identifier of the user who owns the cart item
- `productId` (String): Unique identifier of the product in the cart
- `price` (double): Price per unit of the product (must be non-negative)
- `quantity` (int): Quantity of the product in the cart (must be non-negative)

**Methods:**
- `Cart()`: Default constructor that initializes all fields to default values and auto-generates cartId
- `Cart(String userId, String productId, double price, int quantity)`: Constructor with user/product IDs, price, and quantity (auto-generates cartId)
- `Cart(UUID cartId, String userId, String productId, double price, int quantity)`: Constructor with all fields including specific cartId
  - Both constructors throw `IllegalArgumentException` if price or quantity is negative
- `getCartId()`, `getUserId()`, `getProductId()`, `getPrice()`, `getQuantity()`: Getter methods
- `setUserId(String)`, `setProductId(String)`, `setPrice(double)`, `setQuantity(int)`: Setter methods
  - `setPrice()` and `setQuantity()` validate non-negative values
- `calculateCartTotalValue()`: Calculates and returns total value (price * quantity)
- `toString()`: Returns string representation of the cart including calculated total

**Example:**
```java
import java.util.UUID;
import com.expresscom.Cart.Cart;

String userId = UUID.randomUUID().toString();
String productId = UUID.randomUUID().toString();
Cart cart = new Cart(userId, productId, 10.50, 3);
System.out.println(cart.getQuantity());           // Output: 3
System.out.println(cart.calculateCartTotalValue()); // Output: 31.50
```

### Coupon (com.expresscom.Coupons.Coupon)

A model class representing a discount coupon with identifier, name, description, condition, and minimum cart value requirements.

**Properties:**
- `couponId` (UUID): Unique identifier for coupon (automatically generated)
- `name` (String): Display name of the coupon
- `description` (String): Detailed description of the coupon
- `condition` (String): Conditions that must be met to use the coupon
- `minimumCartValue` (double): Minimum cart value required to use the coupon (must be non-negative)

**Methods:**
- `Coupon()`: Default constructor that initializes all fields to default values and auto-generates couponId
- `Coupon(String name, String description, String condition, double minimumCartValue)`: Constructor with coupon details (auto-generates couponId)
- `Coupon(UUID couponId, String name, String description, String condition, double minimumCartValue)`: Constructor with all fields including specific couponId
  - All constructors throw `IllegalArgumentException` if minimumCartValue is negative or any string parameter is null
- `getCouponId()`, `getName()`, `getDescription()`, `getCondition()`, `getMinimumCartValue()`: Getter methods
- `setName(String)`, `setDescription(String)`, `setCondition(String)`, `setMinimumCartValue(double)`: Setter methods
  - String setters validate non-null values
  - `setMinimumCartValue()` validates non-negative values
- `toString()`: Returns string representation of coupon including all fields

**Example:**
```java
import com.expresscom.Coupons.Coupon;

// Create a coupon (couponId is auto-generated)
Coupon coupon = new Coupon(
    "SAVE10", 
    "10% Discount Coupon", 
    "Get 10% off on your total purchase.", 
    50.0
);

System.out.println(coupon.getName());              // Output: SAVE10
System.out.println(coupon.getMinimumCartValue()); // Output: 50.0
```

### Main

Demonstrates usage of User, Product, Cart, and Coupon classes with various operations including coupon application and cart total calculation with discounts.

## 💡 Usage Examples

### Creating a User

```java
import com.expresscom.Users.User;
import java.util.UUID;

// Create a user (UUID is required)
User user = new User(UUID.randomUUID(), "John Doe", "john@example.com", 30);

// Access properties using getters
UUID id = user.getId();
String name = user.getName();
String email = user.getEmail();
Integer age = user.getAge();

// Modify properties using setters
user.setName("Jane Doe");
user.setEmail("jane@example.com");
user.setAge(25);
```

### Checking if User is Adult

```java
if (user.isAdult()) {
    System.out.println("User is an adult");
} else {
    System.out.println("User is a minor");
}
```

### Creating a Guest User

```java
User guest = User.createGuest();
// guest.getName() returns "Guest"
// guest.getEmail() returns "guest@example.com"
// guest.getAge() returns 0
```

### String Representation

```java
import java.util.UUID;
import com.expresscom.Users.User;

User user = new User(UUID.randomUUID(), "John", "john@example.com", 30);
System.out.println(user);
// Output: User{id=<uuid>, name='John', email='john@example.com', age=30}
```

### Creating a Product

```java
import com.expresscom.Products.Product;
import java.util.UUID;

// Create a product (UUID is required)
Product product = new Product(UUID.randomUUID(), "Laptop", 999.99);

// Access properties using getters
UUID id = product.getId();
String productName = product.getProductName();
double price = product.getPrice();

// Modify properties using setters
product.setProductName("Gaming Laptop");
product.setPrice(1299.99);
```

### Creating a Coupon

```java
import com.expresscom.Coupons.Coupon;

// Create a coupon (couponId is auto-generated)
Coupon coupon = new Coupon(
    "SAVE10", 
    "10% Discount Coupon", 
    "Get 10% off on your total purchase.", 
    50.0
);

// Access properties using getters
UUID couponId = coupon.getCouponId();
String name = coupon.getName();
String description = coupon.getDescription();
String condition = coupon.getCondition();
double minimumCartValue = coupon.getMinimumCartValue();

// Modify properties using setters
coupon.setName("SAVE15");
coupon.setDescription("15% Discount Coupon");
coupon.setMinimumCartValue(75.0);
```

### Applying Coupon to Cart

```java
import com.expresscom.Coupons.Coupon;
import com.expresscom.Cart.Cart;

// Create cart and coupon
Cart cart = new Cart(userId, productId, 999.99, 2); // Total: $1999.98
Coupon coupon = new Coupon("SAVE10", "10% Discount", "10% off", 1000.0);

// Check if coupon can be applied
double cartTotal = cart.calculateCartTotalValue();
if (cartTotal >= coupon.getMinimumCartValue()) {
    double discountedTotal = cartTotal * 0.9; // Apply 10% discount
    System.out.println("Original: $" + cartTotal);
    System.out.println("Discounted: $" + discountedTotal);
} else {
    System.out.println("Cart total doesn't meet minimum requirement");
}
```

## 🛠️ Technologies Used

- **Java**: Version 25
- **Maven**: Build automation and dependency management
- **JUnit 5**: Unit testing framework
- **Maven Surefire Plugin**: Test execution

## 📝 Notes

- The project uses Java 25. If you're using a different Java version, update `<maven.compiler.source>` and `<maven.compiler.target>` properties in `pom.xml`
- All source code follows Java naming conventions
- All classes demonstrate encapsulation with private fields and public getter/setter methods
- The User class requires a UUID to be provided when creating instances (no auto-generation)
- The User class `age` field is nullable (`Integer`), and `isAdult()` safely handles null values
- Product and Cart classes validate that price and quantity values are non-negative
- Cart class automatically generates a unique cartId UUID unless explicitly provided
- Coupon class automatically generates a unique couponId UUID unless explicitly provided
- Coupon class validates that minimum cart value is non-negative and all string parameters are non-null
- All validation methods throw `IllegalArgumentException` for invalid values
- The Main application demonstrates a complete e-commerce workflow with coupon application logic

## 🤝 Contributing

This is a learning project. Feel free to experiment, modify, and extend the code to learn more about Java programming.

## 📄 License

This project is for educational purposes.

