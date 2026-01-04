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
- **Comprehensive Test Suite**: Unit tests covering all User class functionality
- **Maven Build System**: Standard Maven project structure for easy build and dependency management

## 📦 Prerequisites

- **Java Development Kit (JDK)**: Version 25 or compatible
- **Apache Maven**: Version 3.6.0 or higher
- **IDE** (Optional): IntelliJ IDEA, Eclipse, or VS Code with Java extensions

## 📁 Project Structure

```
com.debabrata/
├── pom.xml                          # Maven configuration file
├── README.md                        # Project documentation
├── .gitignore                       # Git ignore rules
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── debabrata/
    │               ├── HelloWorld.java    # Simple Hello World example
    │               ├── Main.java          # Main application demonstrating User class
    │               └── Users/
    │                   └── User.java      # User model class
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
   cd com.debabrata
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
mvn exec:java -Dexec.mainClass="com.debabrata.HelloWorld"
```

Or using Java directly after compilation:

```bash
java -cp target/classes com.debabrata.HelloWorld
```

### Run Main Application

```bash
mvn exec:java -Dexec.mainClass="com.debabrata.Main"
```

Or using Java directly:

```bash
java -cp target/classes com.debabrata.Main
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

### User (com.debabrata.Users.User)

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

### Main

Demonstrates usage of the User class with various operations.

## 💡 Usage Examples

### Creating a User

```java
import com.debabrata.Users.User;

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

