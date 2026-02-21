# Java Learning Project

A Java learning project demonstrating object-oriented programming, enterprise architecture patterns, service-layer design, centralized configuration, structured logging, and comprehensive unit testing.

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
- [Notes](#notes)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Overview

This project serves as a learning resource for Java programming, covering both fundamentals and enterprise-grade design patterns. It simulates a basic e-commerce workflow — creating users, products, carts, and applying discount coupons — while demonstrating:

- Object-oriented programming with encapsulation and validation
- **Service-layer architecture** separating business logic from domain models
- **Centralized constants management** via `ApplicationConstants`
- **Presentation layer separation** via `OutputFormatter`
- **Structured logging** using SLF4J with Logback
- **Dependency injection** principles (services injected rather than hardcoded)
- **Single Responsibility Principle** applied throughout
- Comprehensive unit tests using JUnit 5

## ✨ Features

- **HelloWorld Application**: Simple "Hello World" program demonstrating basic Java syntax
- **User Class**: A complete User model class with:
  - Constructor requiring a UUID
  - Getter and setter methods with age validation (1–99)
  - `isAdult()` instance method (handles nullable age safely)
  - `createGuest()` static factory method
  - `toString()` string representation
- **Product Class**: A Product model class with:
  - Unique UUID identifier (must be provided)
  - Product name and price (must be non-negative)
  - Price validation on construction and via setter
- **Cart Class**: A shopping cart item model class with:
  - Auto-generated unique UUID cart ID
  - User ID and Product ID references (as `String`)
  - Price per unit and quantity (both must be non-negative)
  - `calculateCartTotalValue()` method (price × quantity)
  - Multiple constructors including one accepting a specific UUID
- **Coupon Class**: A discount coupon model class with:
  - Auto-generated unique UUID coupon ID
  - Name, description, and condition fields
  - Minimum cart value requirement (must be non-negative)
  - Discount percentage (0–100, validated)
  - Full validation on all constructors and setters
- **ApplicationConstants** (`Config` package): Centralized repository for all magic numbers, strings, and configuration values organized into nested static classes (`Defaults`, `SampleData`, `Display`, `BusinessRules`)
- **CouponService** (`Services` package): Business-logic service for coupon operations:
  - `canApplyCoupon()` — validates whether a coupon meets cart conditions
  - `applyCoupon()` — returns a `CouponApplicationResult` with full breakdown
  - `calculateDiscount()` — returns the raw discount amount
- **OrderService** (`Services` package): Business-logic service for order and entity creation:
  - `createCart()` — creates a validated `Cart`
  - `createUser()` — creates a validated `User`
  - `createProduct()` — creates a validated `Product`
  - `calculateCartTotal()` — delegates total calculation to the `Cart`
- **OutputFormatter** (`UI` package): Utility class centralizing all console output:
  - `displayWelcomeMessage()`, `displayUserQualification()`
  - `displayCartInformation()`, `displayCouponDetails()`
  - `displayCouponApplicationResult()`, `displaySectionHeader()`
  - `displayError()`, `displayInfo()`, `formatCurrency()`
- **Main Application**: Orchestrates the full e-commerce demo workflow using injected services and the output formatter, following enterprise architecture patterns
- **Comprehensive Test Suite**: Unit tests for `User`, `Product`, `Cart`, and `Coupon` with extensive coverage of constructors, getters, setters, edge cases, and validation
- **Maven Build System**: Standard Maven project structure for easy build and dependency management

## 📦 Prerequisites

- **Java Development Kit (JDK)**: Version 25 or compatible
- **Apache Maven**: Version 3.6.0 or higher
- **IDE** (Optional): IntelliJ IDEA, Eclipse, or VS Code with Java extensions

## 📁 Project Structure

```
com.expresscom/
├── pom.xml                                   # Maven configuration file
├── README.md                                 # Project documentation
├── .gitignore                                # Git ignore rules
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── expresscom/
    │               ├── HelloWorld.java            # Simple Hello World example
    │               ├── Main.java                  # Main application entry point
    │               ├── Config/
    │               │   └── ApplicationConstants.java  # Centralized constants
    │               ├── Users/
    │               │   └── User.java              # User model class
    │               ├── Products/
    │               │   └── Product.java           # Product model class
    │               ├── Cart/
    │               │   └── Cart.java              # Cart model class
    │               ├── Coupons/
    │               │   └── Coupon.java            # Coupon model class
    │               ├── Services/
    │               │   ├── CouponService.java     # Coupon business logic service
    │               │   └── OrderService.java      # Order/entity creation service
    │               └── UI/
    │                   └── OutputFormatter.java   # Console output formatting utility
    └── test/
        └── java/
            └── com/
                └── expresscom/
                    ├── Users/
                    │   └── UserTest.java          # Unit tests for User
                    ├── Products/
                    │   └── ProductTest.java       # Unit tests for Product
                    ├── Cart/
                    │   └── CartTest.java          # Unit tests for Cart
                    └── Coupons/
                        └── CouponTest.java        # Unit tests for Coupon
```

## 🚀 Setup

1. **Clone or download the project**:
   ```
   git clone <repository-url>
   cd com.debabrata
   ```

2. **Verify Java installation**:
   ```
   java -version
   ```

3. **Verify Maven installation**:
   ```
   mvn -version
   ```

## 🔨 Building the Project

**Compile the project:**
```
mvn compile
```

**Package the project (creates a JAR file):**
```
mvn package
```

**Clean and rebuild:**
```
mvn clean install
```

## ▶️ Running the Application

### Run HelloWorld

```
mvn exec:java -Dexec.mainClass="com.expresscom.HelloWorld"
```

### Run Main Application

```
mvn exec:java -Dexec.mainClass="com.expresscom.Main"
```

The Main application will:
1. Create a user via `OrderService` and display a welcome message
2. Create a product via `OrderService`
3. Create a shopping cart via `OrderService`
4. Display full cart information via `OutputFormatter`
5. Create a discount coupon and display its details
6. Apply the coupon via `CouponService` and display the result

## 🧪 Running Tests

**Run all tests:**
```
mvn test
```

**Run tests for a specific class:**
```
mvn test -Dtest=UserTest
mvn test -Dtest=ProductTest
mvn test -Dtest=CartTest
mvn test -Dtest=CouponTest
```

**Run tests with verbose output:**
```
mvn test -Dsurefire.useFile=false
```

### Test Coverage

| Test Class    | Class Under Test | Key Scenarios Covered |
|---------------|------------------|-----------------------|
| `UserTest`    | `User`           | Constructors, getters, setters, age validation, `isAdult()`, `createGuest()`, `toString()`, null age |
| `ProductTest` | `Product`        | Constructor, price validation, getters, setters, `toString()` |
| `CartTest`    | `Cart`           | All 3 constructors, price/quantity validation, `calculateCartTotalValue()`, setters, `toString()` |
| `CouponTest`  | `Coupon`         | All 3 constructors, null/negative validation, discount percentage, setters, `toString()`, special/long strings |

## 📚 Classes

### HelloWorld

A simple class demonstrating basic Java syntax and the entry point of a Java application.

**Key Concepts:**
- `main` method as application entry point
- Variable declarations with type safety
- String concatenation
- Console output using `System.out.println`

---

### User (`com.expresscom.Users.User`)

A model class representing a user with a unique identifier, name, email, and age.

**Properties:**

| Field   | Type      | Description                          |
|---------|-----------|--------------------------------------|
| `id`    | `UUID`    | Unique identifier (must be provided) |
| `name`  | `String`  | User's name                          |
| `email` | `String`  | User's email address                 |
| `age`   | `Integer` | User's age (nullable)                |

**Methods:**
- `User(UUID id, String name, String email, Integer age)` — Constructor
- `getId()`, `getName()`, `getEmail()`, `getAge()` — Getters
- `setName(String)`, `setEmail(String)` — Setters
- `setAge(int)` — Setter; only accepts values between 1 and 99 (inclusive); throws `IllegalArgumentException` for negative values
- `isAdult()` — Returns `true` if age is not null and >= 18
- `createGuest()` — Static factory method returning a guest user with an auto-generated UUID
- `toString()` — Returns `"User{id=..., name='...', email='...', age=...}"`

---

### Product (`com.expresscom.Products.Product`)

A model class representing a product with a unique identifier, name, and price.

**Properties:**

| Field         | Type     | Description                          |
|---------------|----------|--------------------------------------|
| `id`          | `UUID`   | Unique identifier (must be provided) |
| `productName` | `String` | Name of the product                  |
| `price`       | `double` | Price per unit (must be non-negative)|

**Methods:**
- `Product(UUID id, String productName, double price)` — Constructor; throws `IllegalArgumentException` if price is negative
- `getId()`, `getProductName()`, `getPrice()` — Getters
- `setProductName(String)`, `setPrice(double)` — Setters; `setPrice()` validates non-negative value
- `toString()` — Returns `"Product{id=..., productName='...', price=...}"`

---

### Cart (`com.expresscom.Cart.Cart`)

A model class representing a shopping cart item with user/product references, price, and quantity.

**Properties:**

| Field       | Type     | Description                                  |
|-------------|----------|----------------------------------------------|
| `cartId`    | `UUID`   | Unique identifier (auto-generated)           |
| `userId`    | `String` | ID of the user who owns the cart             |
| `productId` | `String` | ID of the product in the cart                |
| `price`     | `double` | Price per unit (must be non-negative)        |
| `quantity`  | `int`    | Quantity of the product (must be non-negative)|

**Constructors:**
- `Cart()` — Default; initializes with empty strings and zero values; auto-generates `cartId`
- `Cart(String userId, String productId, double price, int quantity)` — Auto-generates `cartId`
- `Cart(UUID cartId, String userId, String productId, double price, int quantity)` — Uses provided `cartId`
- All constructors throw `IllegalArgumentException` if price or quantity is negative

**Methods:**
- `getCartId()`, `getUserId()`, `getProductId()`, `getPrice()`, `getQuantity()` — Getters
- `setUserId(String)`, `setProductId(String)`, `setPrice(double)`, `setQuantity(int)` — Setters; `setPrice()` and `setQuantity()` validate non-negative values
- `calculateCartTotalValue()` — Returns `price * quantity`
- `toString()` — Returns full representation including calculated total

---

### Coupon (`com.expresscom.Coupons.Coupon`)

A model class representing a discount coupon with validation on all fields.

**Properties:**

| Field              | Type     | Description                                       |
|--------------------|----------|---------------------------------------------------|
| `couponId`         | `UUID`   | Unique identifier (auto-generated)                |
| `name`             | `String` | Display name of the coupon (must not be null)     |
| `description`      | `String` | Detailed description (must not be null)           |
| `condition`        | `String` | Conditions for use (must not be null)             |
| `minimumCartValue` | `double` | Minimum cart total required (must be non-negative)|
| `discountPercentage`| `double`| Discount to apply in % (must be between 0–100)   |

**Constructors:**
- `Coupon()` — Default; initializes all fields to defaults; auto-generates `couponId`
- `Coupon(String name, String description, String condition, double minimumCartValue, double discountPercentage)` — Auto-generates `couponId`
- `Coupon(UUID couponId, String name, String description, String condition, double minimumCartValue, double discountPercentage)` — Uses provided `couponId`
- All constructors throw `IllegalArgumentException` if any string parameter is null, `minimumCartValue` is negative, or `discountPercentage` is outside 0–100

**Methods:**
- `getCouponId()`, `getName()`, `getDescription()`, `getCondition()`, `getMinimumCartValue()`, `getDiscountPercentage()` — Getters
- `setName(String)`, `setDescription(String)`, `setCondition(String)` — Setters; all validate non-null
- `setMinimumCartValue(double)` — Validates non-negative
- `setDiscountPercentage(double)` — Validates 0–100 range
- `toString()` — Returns full representation of all fields

---

### ApplicationConstants (`com.expresscom.Config.ApplicationConstants`)

A non-instantiable utility class acting as a central repository for all application-wide constants, organized into nested static classes.

**Nested Classes:**

| Nested Class    | Constants                                                          |
|-----------------|--------------------------------------------------------------------|
| `Defaults`      | `DEFAULT_CART_QUANTITY`, `ADULT_AGE_THRESHOLD`                     |
| `SampleData`    | `SAMPLE_USER_NAME/EMAIL/AGE`, `SAMPLE_PRODUCT_NAME/PRICE`, `SAMPLE_COUPON_CODE/NAME/DESCRIPTION/MIN_CART_VALUE/DISCOUNT_PERCENTAGE` |
| `Display`       | `CURRENCY_SYMBOL`, `CURRENCY_FORMAT`, `SECTION_SEPARATOR`, `HEADER_PREFIX` |
| `BusinessRules` | `MIN_DISCOUNT_PERCENTAGE`, `MAX_DISCOUNT_PERCENTAGE`, `MIN_CART_VALUE` |

---

### CouponService (`com.expresscom.Services.CouponService`)

A service class encapsulating all coupon-related business logic. Uses SLF4J for structured logging.

**Inner Class — `CouponApplicationResult`:**

| Field            | Type      | Description                          |
|------------------|-----------|--------------------------------------|
| `applied`        | `boolean` | Whether the coupon was applied       |
| `originalTotal`  | `double`  | Cart total before discount           |
| `discountAmount` | `double`  | Amount discounted                    |
| `finalTotal`     | `double`  | Cart total after discount            |
| `message`        | `String`  | Human-readable result message        |

**Methods:**
- `canApplyCoupon(Coupon coupon, double cartTotal)` — Returns `true` if `cartTotal >= coupon.getMinimumCartValue()`; throws `IllegalArgumentException` for null coupon or negative total
- `applyCoupon(Coupon coupon, double cartTotal)` — Returns a `CouponApplicationResult` with full discount breakdown; includes shortfall message on failure
- `calculateDiscount(Coupon coupon, double cartTotal)` — Returns the raw discount amount, or `0.0` if the coupon cannot be applied

---

### OrderService (`com.expresscom.Services.OrderService`)

A service class encapsulating order creation and cart management operations. Uses SLF4J for structured logging.

**Methods:**
- `createCart(User user, Product product, int quantity)` — Validates inputs and returns a new `Cart`; throws `IllegalArgumentException` for null user/product or non-positive quantity
- `createUser(String name, String email, int age)` — Validates inputs and returns a new `User` with an auto-generated UUID; throws `IllegalArgumentException` for null/empty name or email
- `createProduct(String productName, double price)` — Validates inputs and returns a new `Product` with an auto-generated UUID; throws `IllegalArgumentException` for null/empty name or negative price
- `calculateCartTotal(Cart cart)` — Delegates to `cart.calculateCartTotalValue()`; throws `IllegalArgumentException` for null cart

---

### OutputFormatter (`com.expresscom.UI.OutputFormatter`)

A non-instantiable utility class centralizing all console output formatting. Keeps presentation logic completely separate from business logic. Uses constants from `ApplicationConstants` and SLF4J for logging.

**Methods:**
- `displayWelcomeMessage(User user)` — Prints a welcome message for the user
- `displayUserQualification(User user)` — Prints whether the user qualifies for purchase (adult check)
- `displayCartInformation(User user, Product product, Cart cart)` — Prints full cart details (user, product, price, quantity, total)
- `displayCouponDetails(Coupon coupon)` — Prints all coupon fields
- `displayCouponApplicationResult(CouponApplicationResult result)` — Prints success/failure breakdown with original total, discount, and final total
- `displaySectionHeader(String title)` — Prints a formatted section header
- `formatCurrency(double value)` — Returns a `String` formatted to 2 decimal places
- `displayError(String message)` — Prints to `System.err` with an `ERROR:` prefix
- `displayInfo(String message)` — Prints a plain informational message

---

### Main (`com.expresscom.Main`)

The application entry point, demonstrating a full e-commerce workflow using an enterprise architecture approach.

**Design Patterns Applied:**
- **Separation of Concerns** — Business logic in services, presentation in `OutputFormatter`, constants in `ApplicationConstants`
- **Single Responsibility Principle** — Each class has one clear purpose
- **Dependency Injection** — `OrderService` and `CouponService` are injected via constructor
- **Structured Logging** — All significant events logged via SLF4J

**Workflow (`run()` method):**
1. `createAndWelcomeUser()` — Creates a user via `OrderService`, displays welcome via `OutputFormatter`
2. `createProduct()` — Creates a product via `OrderService`
3. `createShoppingCart()` — Creates a cart via `OrderService`
4. `displayCartDetails()` — Displays cart info via `OutputFormatter`
5. `createCoupon()` — Instantiates a `Coupon`, displays details via `OutputFormatter`
6. `applyCouponToCart()` — Applies coupon via `CouponService`, displays result via `OutputFormatter`

## 💡 Usage Examples

### Creating a User

```java
import com.expresscom.Users.User;
import java.util.UUID;

// Create a user directly
User user = new User(UUID.randomUUID(), "John Doe", "john@example.com", 30);

// Or use OrderService (recommended)
OrderService orderService = new OrderService();
User user = orderService.createUser("John Doe", "john@example.com", 30);

// Access properties
UUID id = user.getId();
String name = user.getName();       // "John Doe"
String email = user.getEmail();     // "john@example.com"
int age = user.getAge();            // 30

// Modify properties
user.setName("Jane Doe");
user.setEmail("jane@example.com");
user.setAge(25);                    // only accepts 1–99
```

### Checking if User is Adult

```java
if (user.isAdult()) {
    System.out.println(user.getName() + " qualifies for the purchase.");
} else {
    System.out.println(user.getName() + " is a minor.");
}
```

### Creating a Guest User

```java
User guest = User.createGuest();
// guest.getName()  → "Guest"
// guest.getEmail() → "guest@example.com"
// guest.getAge()   → 0
// guest.isAdult()  → false
```

### String Representation

```java
User user = new User(UUID.randomUUID(), "John", "john@example.com", 30);
System.out.println(user);
// Output: User{id=<uuid>, name='John', email='john@example.com', age=30}
```

### Creating a Product

```java
import com.expresscom.Products.Product;
import java.util.UUID;

// Create directly
Product product = new Product(UUID.randomUUID(), "Laptop", 999.99);

// Or use OrderService (recommended)
OrderService orderService = new OrderService();
Product product = orderService.createProduct("Laptop", 999.99);

// Access properties
UUID id = product.getId();
String name = product.getProductName();  // "Laptop"
double price = product.getPrice();       // 999.99

// Modify
product.setProductName("Gaming Laptop");
product.setPrice(1299.99);
```

### Creating a Cart

```java
import com.expresscom.Cart.Cart;

// Create directly
Cart cart = new Cart(user.getId().toString(), product.getId().toString(), 999.99, 2);

// Or use OrderService (recommended — validates inputs)
OrderService orderService = new OrderService();
Cart cart = orderService.createCart(user, product, 2);

// Access properties
System.out.println(cart.getQuantity());             // 2
System.out.println(cart.calculateCartTotalValue()); // 1999.98
```

### Creating a Coupon

```java
import com.expresscom.Coupons.Coupon;

// Create a coupon (couponId is auto-generated)
Coupon coupon = new Coupon(
    "SAVE10",
    "Large purchase discount coupon.",
    "Get 10% off on your total purchase.",
    1000.0,   // minimumCartValue
    10.0      // discountPercentage
);

// Access properties
UUID couponId = coupon.getCouponId();
String name = coupon.getName();                    // "SAVE10"
String description = coupon.getDescription();
String condition = coupon.getCondition();
double minValue = coupon.getMinimumCartValue();    // 1000.0
double discount = coupon.getDiscountPercentage();  // 10.0

// Modify properties
coupon.setName("SAVE15");
coupon.setDiscountPercentage(15.0);
coupon.setMinimumCartValue(750.0);
```

### Applying a Coupon to a Cart via CouponService

```java
import com.expresscom.Services.CouponService;
import com.expresscom.Services.OrderService;

OrderService orderService = new OrderService();
CouponService couponService = new CouponService();

User user = orderService.createUser("John", "john@example.com", 30);
Product product = orderService.createProduct("Laptop", 999.99);
Cart cart = orderService.createCart(user, product, 2); // Total: $1999.98

Coupon coupon = new Coupon("SAVE10", "10% off", "Min $1000", 1000.0, 10.0);

double cartTotal = orderService.calculateCartTotal(cart);
CouponService.CouponApplicationResult result = couponService.applyCoupon(coupon, cartTotal);

if (result.isApplied()) {
    System.out.println("Original Total: $" + result.getOriginalTotal());  // $1999.98
    System.out.println("Discount:      -$" + result.getDiscountAmount()); // -$199.998
    System.out.println("Final Total:    $" + result.getFinalTotal());     // $1799.982
} else {
    System.out.println("Coupon not applied: " + result.getMessage());
}
```

### Using OutputFormatter

```java
import com.expresscom.UI.OutputFormatter;

OutputFormatter.displayWelcomeMessage(user);
OutputFormatter.displayUserQualification(user);
OutputFormatter.displayCartInformation(user, product, cart);
OutputFormatter.displayCouponDetails(coupon);
OutputFormatter.displayCouponApplicationResult(result);
OutputFormatter.displaySectionHeader("Order Summary");
OutputFormatter.displayError("Something went wrong");
OutputFormatter.displayInfo("Processing complete.");

String formatted = OutputFormatter.formatCurrency(1999.98); // "1999.98"
```

## 🛠️ Technologies Used

- **Java**: Version 25
- **Apache Maven**: Build automation and dependency management
- **JUnit 5** (`5.10.1`): Unit testing framework
- **SLF4J API** (`2.0.9`): Logging facade used throughout all service and UI classes
- **Logback Classic** (`1.4.14`): SLF4J logging implementation
- **Maven Compiler Plugin** (`3.11.0`): Java compilation
- **Maven Surefire Plugin** (`3.2.2`): Test execution

## 📝 Notes

- The project targets **Java 25**. To use a different version, update `<maven.compiler.source>` and `<maven.compiler.target>` in `pom.xml`
- All source code follows standard Java naming conventions
- All domain classes enforce **encapsulation** with private fields and public getter/setter methods
- **`User`** requires a `UUID` on construction (no auto-generation); use `OrderService.createUser()` to get auto-generated UUID
- **`User.age`** is typed as `Integer` (nullable); `isAdult()` safely handles `null` by returning `false`
- **`User.setAge()`** only updates the value if it is between 1 and 99 (inclusive); values of 0 or ≥ 100 are silently ignored; negative values throw `IllegalArgumentException`
- **`Product`** and **`Cart`** validate that price and quantity are non-negative at construction and via setters
- **`Cart`** auto-generates a unique `cartId` unless the full 5-argument constructor is used
- **`Coupon`** auto-generates a unique `couponId` unless the full 6-argument constructor is used
- **`Coupon`** validates that all string fields are non-null, `minimumCartValue` is non-negative, and `discountPercentage` is between 0 and 100
- **`CouponService`** and **`OrderService`** encapsulate all business logic and validation; prefer them over direct object construction in application code
- **`ApplicationConstants`** is a non-instantiable utility class; use its nested static classes (`Defaults`, `SampleData`, `Display`, `BusinessRules`) to access constants
- **`OutputFormatter`** is a non-instantiable utility class; all methods are static
- All services use **SLF4J** for logging; log output is controlled via the Logback configuration
- All validation methods throw `IllegalArgumentException` with descriptive messages for invalid input

## 🤝 Contributing

This is a learning project. Feel free to experiment, modify, and extend the code to deepen your understanding of Java and enterprise design patterns.

## 📄 License

This project is for educational purposes.