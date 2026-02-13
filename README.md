# 🎂 CakeBaker - Spring Boot Dependency Injection Demo

A beginner-friendly Spring Boot project that demonstrates the core concepts of **Dependency Injection (DI)** and **Inversion of Control (IoC)** using a fun cake-baking theme.

---

## 📋 Table of Contents

- [About the Project](#about-the-project)
- [Concepts Covered](#concepts-covered)
- [Project Structure](#project-structure)
- [Technologies Used](#technologies-used)
- [How It Works](#how-it-works)
- [Getting Started](#getting-started)
- [Expected Output](#expected-output)

---

## 📖 About the Project

This is a basic Spring Boot application built as a homework assignment to understand how Spring manages **beans**, handles **dependency injection**, and uses **qualifiers** to select between multiple implementations of the same interface.

The application simulates a `CakeBaker` that bakes a cake using a specific type of `Frosting` and `Syrup`. Instead of the baker choosing its own ingredients, Spring injects them automatically — this is the core idea of **Inversion of Control**.

---

## 🧠 Concepts Covered

### 1. Spring Boot
Spring Boot is a framework built on top of Spring that simplifies Java application development. It auto-configures the Spring context so you don't need to write boilerplate XML or configuration files. The `@SpringBootApplication` annotation is the entry point that enables component scanning, auto-configuration, and more.

### 2. Dependency Injection (DI)
Instead of a class creating its own dependencies using `new`, Spring **injects** those dependencies from the outside. This makes code loosely coupled and easier to test. In this project, `CakeBaker` does not create `Frosting` or `Syrup` objects itself — Spring provides them.

### 3. Inversion of Control (IoC) Container
Spring acts as a container that manages the creation and lifecycle of all objects (called **beans**). You tell Spring what to create using annotations, and it handles the wiring automatically.

### 4. `@Component`
Marks a class as a Spring-managed bean. When Spring scans the package, it detects classes annotated with `@Component` and registers them in the IoC container. `CakeBaker` is annotated with `@Component` so Spring knows to manage it.

### 5. `@Autowired`
Tells Spring to inject a dependency automatically. In this project, `@Autowired` is placed on the `CakeBaker` constructor so Spring knows to call that constructor and supply the required `Frosting` and `Syrup` beans.

### 6. Interfaces (`Frosting` & `Syrup`)
Using interfaces allows multiple implementations to exist for the same type. For example, you could have `ChocolateFrosting` and `VanillaFrosting` both implementing `Frosting`. This is key to writing flexible, swappable code.

### 7. `@Qualifier`
When Spring finds **multiple beans** of the same type (e.g., multiple `Frosting` implementations), it doesn't know which one to inject. `@Qualifier("beanName")` tells Spring exactly which implementation to use. In this project:
- `@Qualifier("chocolateFrosting")` selects the chocolate frosting bean.
- `@Qualifier("strawberrySyrup")` selects the strawberry syrup bean.

### 8. Constructor Injection
Dependencies are passed through the constructor. This is the **recommended** approach in Spring because it makes dependencies explicit, supports immutability, and makes the class easier to unit test.

### 9. `CommandLineRunner`
An interface provided by Spring Boot. When implemented, its `run()` method is automatically called after the Spring application context is fully loaded. Here it is used to trigger `cakeBaker.bakeCake()` so the output is visible in the console.

### 10. Interface Implementations (`impl` package)
The `impl` sub-package contains the concrete classes that implement the `Frosting` and `Syrup` interfaces. Each class is annotated with `@Component` and `@Qualifier` so Spring can identify and inject the right one.

| Class | Interface | `@Qualifier` name | Returns |
|---|---|---|---|
| `ChocolateFrosting` | `Frosting` | `"chocolateFrosting"` | `"Chocolate Frosting"` |
| `StrawberryFrosting` | `Frosting` | `"strawberryFrosting"` | `"Strawberry Frosting"` |
| `ChocolateSyrup` | `Syrup` | `"chocolateSyrup"` | `"Chocolate Syrup"` |
| `StrawberrySyrup` | `Syrup` | `"strawberrySyrup"` | `"Strawberry Syrup"` |

---

## 📁 Project Structure

```
src/
└── main/
    └── java/
        └── com/
            └── example/
                └── homework/
                    ├── impl/
                    │   ├── ChocolateFrosting.java   # Implements Frosting
                    │   ├── ChocolateSyrup.java      # Implements Syrup
                    │   ├── StrawberryFrosting.java  # Implements Frosting
                    │   └── StrawberrySyrup.java     # Implements Syrup
                    ├── CakeBaker.java               # Core component, uses DI
                    ├── Frosting.java                # Interface for frosting types
                    ├── HomeworkApplication.java     # Main entry point
                    └── Syrup.java                   # Interface for syrup types
```

![project-structure-output](https://github.com/user-attachments/assets/4cdbbacf-ea7c-4558-b2d7-6353bc042d23)

---

## 🛠️ Technologies Used

| Technology    | Version | Purpose               |
|---------------|---------|-----------------------|
| Java          | 17+     | Programming language  |
| Spring Boot   | 3.x     | Application framework |
| Maven         | Latest  | Build tool            |
| IntelliJ IDEA | Latest  | IDE                   |

---

## ⚙️ How It Works

```
HomeworkApplication (entry point)
        │
        ▼
Spring IoC Container starts
        │
        ├── Scans package: com.example.homework
        ├── Finds @Component: CakeBaker, ChocolateFrosting, StrawberrySyrup, ...
        ├── Injects @Qualifier("chocolateFrosting") → ChocolateFrosting
        └── Injects @Qualifier("strawberrySyrup")   → StrawberrySyrup
        │
        ▼
CommandLineRunner.run() is called automatically
        │
        ▼
cakeBaker.bakeCake() → prints frosting + syrup type to console
```

---

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher installed
- Maven installed
- IntelliJ IDEA (recommended) or any IDE

### Run the Application

**Using Maven:**
```bash
./mvnw spring-boot:run
```

**Or run directly from IntelliJ IDEA:**
```
Right-click HomeworkApplication.java → Run 'HomeworkApplication'
```

---

## 🖥️ Expected Output

```
🎂 Cake Baking Started
Chocolate Frosting
Strawberry Syrup
```

![console-output](https://github.com/user-attachments/assets/381644ce-eccc-4927-a071-07c9b26fd824)

---

## 📸 Demo Screenshots

**`CakeBaker.java` — `@Autowired` + `@Qualifier` constructor injection:**

![cakebaker-qualifier](https://github.com/user-attachments/assets/e6c06bb8-a6fb-402e-b335-968faaae85f7)

**`ChocolateFrosting.java` — concrete `Frosting` implementation:**

![chocolate-frosting-impl](https://github.com/user-attachments/assets/17ff183e-41f6-4229-9f32-2db26ee3643a)

**`StrawberrySyrup.java` — concrete `Syrup` implementation:**

![strawberry-syrup-impl](https://github.com/user-attachments/assets/720192ca-31fb-4152-85b9-58bf34588d50)

---

## 📚 Key Takeaway

This project shows that with Spring:
- You **declare** what you need (via interfaces + `@Autowired`)
- You **specify** which one (via `@Qualifier`)
- Spring **does the wiring** for you

This is the foundation of building large, maintainable Spring applications.
