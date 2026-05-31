# ElectroShop Online Shopping System

A premium, fully featured online shopping system built using **Spring Boot 3**, **Thymeleaf**, and **Bootstrap 5**. The application follows a clean layered architecture, SOLID principles, constructor dependency injection, session-based shopping cart management, transactional database operations, and global exception handling.

---

## 🛠️ Tech Stack & Dependencies

*   **Java**: Version 21 (LTS)
*   **Framework**: Spring Boot 3.3.0 (with Spring MVC & Spring Validation)
*   **Persistence**: Spring Data JPA & Hibernate
*   **Database**: H2 In-Memory Database (with Console support)
*   **Templating**: Thymeleaf
*   **Styling**: Bootstrap 5.3.3 & Bootstrap Icons 1.11.3 (via CDNs)
*   **Utilities**: Lombok for clean model code
*   **Build Tool**: Maven

---

## 🏗️ Architectural Overview

The project is structured under `com.example.shopping` with clear separation of concerns:

1.  **`entity`**: JPA model classes (`Product`, `Order`, `OrderItem`) mapping to database tables. It also includes the `OrderStatus` Enum.
2.  **`dto`**: Data Transfer Objects (`ProductDTO`, `OrderDTO`, `OrderItemDTO`, `CartItemDTO`, `CartDTO`) to isolate database models from the presentation layer. Also contains validation rules.
3.  **`mapper`**: Components (`ProductMapper`, `OrderMapper`, `OrderItemMapper`) that map entities to DTOs and vice versa.
4.  **`repository`**: JPA Interfaces (`ProductRepository`, `OrderRepository`, `OrderItemRepository`) for data operations.
5.  **`service`**: Interfaces and implementations (`ProductService`, `OrderService`, `CartService`) encapsulating the core business rules. Features full JavaDocs and Spring Transaction control.
6.  **`controller`**: Spring Web MVC controllers (`CustomerController`, `CartController`, `AdminProductController`, `AdminOrderController`) directing user traffic and rendering views.
7.  **`exception`**: Custom exceptions (`ResourceNotFoundException`, `InsufficientStockException`) and a global controller advice handler (`GlobalExceptionHandler`).
8.  **`config`**: Application boots, configurations, and a `DatabaseInitializer` to seed data.

---

## ✨ Features Implemented

### 👤 Customer-Facing Features
*   **Shop Catalog**: View products in a grid layout with details, prices, and stock statuses.
*   **Name Search**: Search products in real-time.
*   **Pagination**: Smoothly page through the products list.
*   **Product Detail Page**: Full view of descriptions, active stocks, and a custom quantity spinner.
*   **Session-Backed Shopping Cart**: Add products, change quantities, remove individual items, or empty the cart. Quantities are checked against active stock.
*   **Checkout**: Customer billing form with real-time Spring MVC field validations.
*   **Order Confirmation**: Generates a receipt showing the assigned Order ID, products snapshot (preserving name & price at purchase), and pending status.

### 👑 Administrator Features
*   **Dashboard-Style Admin Layout**: Responsive design with a sidebar navigation system.
*   **Product Inventory CRUD**:
    *   List products table showing active stocks and prices.
    *   Search inventory by name.
    *   Create products with input validations (price > $0.01, positive stock).
    *   Edit existing product specifications.
    *   Safe deletion with confirmation popup hooks.
*   **Order Management Console**:
    *   Review all placed orders (newest first).
    *   Review individual order information (invoice, client phone, delivery address).
    *   Update order state (PENDING -> SHIPPED -> DELIVERED -> CANCELLED).

---

## 🏃 Run Instructions

### Prerequisites
*   **JDK 21** installed and configured in your `JAVA_HOME`.
*   **Apache Maven** installed (or use the wrapper if desired).

### Step 1: Clone or Navigate to Project Root
Open a terminal in the root directory:
```bash
e:\WorkSpace\Projects\Interview\seven_eleven
```

### Step 2: Build the Application
Compile the code and package the JAR file using Maven:
```bash
mvn clean package
```

### Step 3: Run the Application
Start the Spring Boot embedded Tomcat server:
```bash
mvn spring-boot:run
```

Once started, the application will be hosted locally at: **`http://localhost:8080`**

---

## 📂 Exploring the Database Console (H2)

The application utilizes an in-memory H2 database.
*   **Console URL**: `http://localhost:8080/h2-console`
*   **JDBC URL**: `jdbc:h2:mem:shoppingdb`
*   **Username**: `sa`
*   **Password**: `password`

---

## 🧪 Default Test Scenarios (Sample Data)

The system automatically seeds 10 high-quality consumer electronics on startup (e.g. *iPhone 15 Pro*, *Samsung Galaxy S24 Ultra*, *MacBook Pro M3*, *Sony WH-1000XM5*, etc.):
1.  Navigate to `http://localhost:8080/products` to browse the catalog.
2.  Click on **View** for the *MacBook Pro* (only 8 in stock). Try adding 10 to your cart—an error alert will warn you that stock is insufficient.
3.  Add 2 units to the cart, navigate to checkout, and complete the order.
4.  Navigate to the **Admin Portal** -> **Products**; you will see the *MacBook Pro* stock has automatically decreased to 6 units.
5.  Navigate to **Admin Portal** -> **Orders**; you can review your placed order, view the purchase invoice, and change the status from **PENDING** to **SHIPPED**.
