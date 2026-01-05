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
  - Unique UUID identifier (automatically generated)
  - User information (name and email)
  - Product name
  - Multiple constructors for different use cases
- **Cart Class**: A Cart model class representing shopping cart items with:
  - User ID and Product ID references
  - Price per unit
  - Quantity
  - Total cart value
  - Methods to calculate and manage cart totals
- **Comprehensive Test Suite**: Unit tests covering all User class functionality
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
    │           └── debabrata/
    │               ├── HelloWorld.java    # Simple Hello World example
    │               ├── Main.java          # Main application demonstrating classes
    │               ├── Users/
    │               │   └── User.java      # User model class
    │               ├── Products/
    │               │   └── Product.java    # Product model class
    │               └── Cart/
    │                   └── Cart.java      # Cart model class
    └── test/
        └── java/
            └── com/
                └── debabrata/
                    └── Users/
                        └── UserTest.java  # Unit tests for User class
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

Test reports will be generated in `target/surefire-reports/`

## 📚 Classes

### HelloWorld

A simple class demonstrating basic Java syntax and the entry point of a Java application.

**Key Concepts:**
- `main` method as application entry point
- Variable declarations with type safety
- String concatenation
- Console output using `System.out.println`

### User (com.expresscom.Users.User)

A model class representing a user with name, email, and age properties.

**Properties:**
- `name` (String): User's name
- `email` (String): User's email address
- `age` (int): User's age

**Methods:**
- `User(String name, String email, int age)`: Constructor
- `getName()`, `getEmail()`, `getAge()`: Getter methods
- `setName(String)`, `setEmail(String)`, `setAge(int)`: Setter methods
  - `setAge()` validates age (must be positive and less than 100)
- `isAdult()`: Returns `true` if age >= 18
- `createGuest()`: Static factory method that returns a guest user
- `toString()`: Returns string representation of the user

**Example:**
```java
User user = new User("John Doe", "john@example.com", 30);
System.out.println(user.getName());  // Output: John Doe
System.out.println(user.isAdult());  // Output: true

User guest = User.createGuest();     // Creates guest user
```

### Product (com.expresscom.Products.Product)

A model class representing a product with user information and product details.

**Properties:**
- `id` (UUID): Unique identifier for the product (automatically generated)
- `userName` (String): User's name associated with this product
- `userEmail` (String): User's email associated with this product
- `productName` (String): Name of the product

**Methods:**
- `Product()`: Default constructor that generates a UUID and initializes fields
- `Product(String userName, String userEmail, String productName)`: Constructor with user and product info
- `Product(UUID id, String userName, String userEmail, String productName)`: Constructor with specific UUID
- `getId()`, `getUserName()`, `getUserEmail()`, `getProductName()`: Getter methods
- `setUserName(String)`, `setUserEmail(String)`, `setProductName(String)`: Setter methods
- `toString()`: Returns string representation of the product

**Example:**
```java
Product product = new Product("John", "john@example.com", "Laptop");
System.out.println(product.getId());        // Output: <UUID>
System.out.println(product.getProductName()); // Output: Laptop
```

### Cart (com.expresscom.Cart.Cart)

A model class representing a shopping cart item with user and product information, including pricing and quantity.

**Properties:**
- `userId` (UUID): Unique identifier of the user who owns the cart item
- `productId` (UUID): Unique identifier of the product in the cart
- `price` (double): Price per unit of the product (must be non-negative)
- `quantity` (int): Quantity of the product in the cart (must be non-negative)
- `totalCartValue` (double): Total cart value (price * quantity, must be non-negative)

**Methods:**
- `Cart()`: Default constructor that initializes all fields to default values
- `Cart(UUID userId, UUID productId, double price, int quantity, double totalCartValue)`: Constructor with all fields
- `getUserId()`, `getProductId()`, `getPrice()`, `getQuantity()`, `getTotalCartValue()`: Getter methods
- `setUserId(UUID)`, `setProductId(UUID)`, `setPrice(double)`, `setQuantity(int)`, `setTotalCartValue(double)`: Setter methods
  - `setPrice()`, `setQuantity()`, and `setTotalCartValue()` validate non-negative values
- `calculateCartTotalValue()`: Calculates and returns total value (price * quantity)
- `toString()`: Returns string representation of the cart

**Example:**
```java
UUID userId = UUID.randomUUID();
UUID productId = UUID.randomUUID();
Cart cart = new Cart(userId, productId, 10.50, 3, 31.50);
System.out.println(cart.getQuantity());           // Output: 3
System.out.println(cart.calculateCartTotalValue()); // Output: 31.50
```

### Main

Demonstrates usage of the User and Product classes with various operations.

## 💡 Usage Examples

### Creating a User

```java
import com.expresscom.Users.User;

// Create a user
User user = new User("John Doe", "john@example.com", 30);

// Access properties using getters
String name = user.getName();
String email = user.getEmail();
int age = user.getAge();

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
User user = new User("John", "john@example.com", 30);
System.out.println(user);
// Output: User{name='John', email='john@example.com', age=30}
```

### Creating a Product

```java
import com.expresscom.Products.Product;

// Create a product
Product product = new Product("John Doe", "john@example.com", "Laptop");

// Access properties using getters
UUID id = product.getId();
String userName = product.getUserName();
String productName = product.getProductName();

// Modify properties using setters
product.setProductName("Gaming Laptop");
product.setUserName("Jane Doe");
```

### Creating a Cart Item

```java
import com.expresscom.Cart.Cart;
import java.util.UUID;

UUID userId = UUID.randomUUID();
UUID productId = UUID.randomUUID();

// Create a cart item
Cart cart = new Cart(userId, productId, 10.50, 3, 31.50);

// Access properties
double price = cart.getPrice();
int quantity = cart.getQuantity();
double total = cart.getTotalCartValue();

// Calculate total value
double calculatedTotal = cart.calculateCartTotalValue();

// Modify properties
cart.setQuantity(5);
cart.setPrice(12.00);
cart.setTotalCartValue(60.00);
```

## 🛠️ Technologies Used

- **Java**: Version 25
- **Maven**: Build automation and dependency management
- **JUnit 5**: Unit testing framework
- **Maven Surefire Plugin**: Test execution

## 📝 Notes

- The project uses Java 25. If you're using a different Java version, update the `<maven.compiler.source>` and `<maven.compiler.target>` properties in `pom.xml`
- All source code follows Java naming conventions
- The User class demonstrates encapsulation with private fields and public getter/setter methods
- Age validation in `setAge()` throws `IllegalArgumentException` for negative values

## 🤝 Contributing

This is a learning project. Feel free to experiment, modify, and extend the code to learn more about Java programming.

## 📄 License

This project is for educational purposes.

