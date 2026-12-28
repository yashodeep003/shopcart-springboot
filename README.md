# 🛒 ShopCart - E-Commerce Web Application (Spring Boot Edition)
 
A complete online shopping platform rebuilt with **Spring Boot**, migrating from traditional JSP + Servlets + JDBC to a modern Spring ecosystem.
 
---

## 🔗 Project Link

https://shopcart-springboot-production.up.railway.app/signIn
 
## 📌 Project Overview
 
ShopCart is a fully functional e-commerce web application that allows customers to browse products, manage a shopping cart, and place orders with simulated payment options. It includes a comprehensive **Admin Panel** for managing products, users, and orders.
 
Originally built using **JSP, Servlets, and JDBC** with MVC architecture, the project has been converted to **Spring Boot**, leveraging Spring MVC, Spring Data JPA, Spring Security, and embedded Tomcat for a cleaner, production-ready architecture.
 
---
 
## ✨ Features
 
### 👤 Customer Features
 
| # | Feature | Description |
|---|---------|-------------|
| 1 | 🔐 User Registration | Create a new account with username, password, and security question |
| 2 | 🔑 User Login | Secure authentication with session management |
| 3 | 🛍️ Product Browsing | View all products with real-time search functionality |
| 4 | 🛒 Shopping Cart | Add, update quantity, and remove items from cart |
| 5 | 📦 Checkout Process | Enter shipping details (name, address, phone, pincode) |
| 6 | 💳 Payment Simulation | Support for Credit Card, UPI, and Cash on Delivery |
| 7 | ✅ Order Confirmation | View order summary after successful placement |
| 8 | 📋 Order History | Track all past orders with status |
| 9 | 🔍 Order Details | View detailed information of each order |
| 10 | 👤 Profile Management | View and manage profile information |
| 11 | 🔒 Password Recovery | Reset password using security questions |
| 12 | 🚪 Logout | Secure session termination |
 
### 👑 Admin Features
 
| # | Feature | Description |
|---|---------|-------------|
| 1 | 👑 Admin Login | Secure login with admin credentials |
| 2 | 📊 Dashboard | View statistics (total products, users, orders, revenue) |
| 3 | ➕ Product Management | Add new products with image upload |
| 4 | ✏️ Edit Product | Update existing product details and images |
| 5 | ❌ Delete Product | Remove products (with foreign key constraint handling) |
| 6 | 👥 User Management | View all registered users |
| 7 | 🚫 Block/Unblock User | Prevent blocked users from logging in |
| 8 | 📦 Order Management | View all customer orders |
| 9 | 🔄 Update Order Status | Change status (Pending → Processing → Shipped → Delivered) |
 
---
 
## 🛠️ Tech Stack
 
### Backend (Spring Boot)
 
| Technology | Version | Purpose |
|------------|---------|---------|
| Java | JDK 17+ | Core programming language |
| Spring Boot | 3.x | Application framework and auto-configuration |
| Spring MVC | 6.x | Request handling and controller logic |
| Spring Data JPA | 3.x | Database ORM and repository abstraction |
| Spring Security | 6.x | Authentication, authorization and role-based access |
| Hibernate | 6.x | JPA implementation |
| Thymeleaf / JSP | 3.x | Server-side view rendering |
| Maven | 3.9+ | Build and dependency management |
 
### Database
 
| Technology | Version | Purpose |
|------------|---------|---------|
| MySQL | 8.0+ | Relational database |
| MySQL Connector/J | 8.0.33 | JDBC driver for Java–MySQL connection |
 
### Frontend
 
| Technology | Purpose |
|------------|---------|
| HTML5 | Page structure |
| CSS3 | Styling and responsive design |
| JavaScript (ES6) | Client-side validation and real-time search |
 
### Server
 
| Technology | Version | Purpose |
|------------|---------|---------|
| Embedded Tomcat | 10.1.x | Provided by Spring Boot |
 
### Development Tools
 
| Tool | Purpose |
|------|---------|
| IntelliJ IDEA / Eclipse | IDE |
| Git | Version control |
| Postman | API testing (optional) |
 
---
 
## 🏗️ Architecture
 
```text
┌──────────────────────────────────────────────────────────┐
│                     Spring Boot App                      │
│                                                          │
│  ┌────────────┐   ┌──────────┐   ┌───────────────────┐   │
│  │ Controller │──▶│ Service  │──▶│ Repository (JPA)  │   │
│  │(Spring MVC)│   │  Layer   │   │  (Spring Data)    │   │
│  └─────┬──────┘   └──────────┘   └─────────┬─────────┘   │
│        │                                   │             │
│        ▼                                   ▼             │
│  ┌────────────┐                    ┌───────────────┐     │
│  │    View    │                    │     MySQL     │     │
│  │ Thymeleaf  │                    │    Database   │     │
│  │   / JSP    │                    │               │     │
│  └────────────┘                    └───────────────┘     │
└──────────────────────────────────────────────────────────┘
```
 
### Key Architectural Changes: JSP/Servlet → Spring Boot
 
| Old (JSP/Servlet) | New (Spring Boot) |
|-------------------|-------------------|
| Manual `web.xml` config | `application.properties` + auto-configuration |
| Servlets per endpoint | `@RestController` / `@Controller` |
| JDBC + DAO boilerplate | Spring Data JPA repositories |
| Manual session handling | Spring Security session management |
| Manual dependency wiring | Dependency Injection (`@Autowired` / constructor) |
| External Tomcat deployment | Embedded Tomcat (runnable JAR) |
| `@MultipartConfig` file upload | `MultipartFile` in Spring MVC |
 
---
 
## 📁 Project Structure
 
```text
shopcart-springboot/
├── src/
│   ├── main/
│   │   ├── java/com/shopcart/
│   │   │   ├── ShopCartApplication.java
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── WebConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── HomeController.java
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── ProductController.java
│   │   │   │   ├── CartController.java
│   │   │   │   ├── OrderController.java
│   │   │   │   └── AdminController.java
│   │   │   ├── service/
│   │   │   │   ├── UserService.java
│   │   │   │   ├── ProductService.java
│   │   │   │   ├── CartService.java
│   │   │   │   └── OrderService.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── ProductRepository.java
│   │   │   │   ├── CartRepository.java
│   │   │   │   ├── OrderRepository.java
│   │   │   │   └── OrderItemRepository.java
│   │   │   ├── model/
│   │   │   │   ├── User.java
│   │   │   │   ├── Product.java
│   │   │   │   ├── CartItem.java
│   │   │   │   ├── Order.java
│   │   │   │   └── OrderItem.java
│   │   │   └── dto/
│   │   │       ├── CheckoutRequest.java
│   │   │       └── RegisterRequest.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       │   ├── css/
│   │       │   └── js/
│   │       ├── templates/              # Thymeleaf templates
│   │       │   ├── index.html
│   │       │   ├── login.html
│   │       │   ├── register.html
│   │       │   ├── products.html
│   │       │   ├── cart.html
│   │       │   ├── checkout.html
│   │       │   ├── orders.html
│   │       │   └── admin/
│   │       │       ├── dashboard.html
│   │       │       ├── products.html
│   │       │       ├── users.html
│   │       │       └── orders.html
│   │       └── uploads/                # Product images
│   └── test/
│       └── java/com/shopcart/
├── pom.xml
└── README.md
```
 
---
 
## ⚙️ Prerequisites
 
- Java JDK 17+
- Maven 3.9+ (or use the included `mvnw` wrapper)
- MySQL 8.0+
- Git
 
---
 
## 🚀 Getting Started
 
### 1. Clone the Repository
 
```bash
git clone https://github.com/yashodeep003/shopcart-springboot.git
cd shopcart-springboot
```
 
### 2. Configure the Database
 
Create a MySQL database:
 
```sql
CREATE DATABASE shopcart_db;
```
 
Update `src/main/resources/application.properties`:
 
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/shopcart_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
 
# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
 
# File Upload
spring.servlet.multipart.max-file-size=5MB
spring.servlet.multipart.max-request-size=5MB
 
# Session
server.servlet.session.timeout=30m
```
 
> 💡 `ddl-auto=update` will automatically create/update tables from your JPA entities.
> For production, use `validate` or `none` and manage the schema with Flyway or Liquibase.
 
### 3. Build and Run
 
```bash
# Using Maven wrapper (Linux / macOS)
./mvnw clean spring-boot:run
 
# On Windows
mvnw.cmd clean spring-boot:run
```
 
The application will start at: <http://localhost:8080>
 
### 4. Default Admin Credentials
 
| Username | Password |
|----------|----------|
| `Admin` | `Admin123` |
 
> ⚠️ Change these credentials in `application.properties` or seed them via a `CommandLineRunner` before deploying.
 
---
 
## 🧪 Testing
 
```bash
./mvnw test
```
 
Run the application and manually test:
 
1. Register a new user → Login → Browse products → Add to cart → Checkout → Place order.
2. Login as Admin → Dashboard → Add/Edit/Delete product → Manage users → Update order status.
 
---
 
## 🛒 Core Functionality
 
### Shopping Cart Logic
 
- Cart is stored in session (`HashMap<Long, CartItem>` or a Cart entity) and persisted to the database for cross-session restoration.
- Each `CartItem` holds product details and quantity.
- Subtotal, shipping (free above ₹500), and tax (5%) are calculated automatically.
- Cart synchronizes with the database to prevent data loss on logout/login.
 
### Order Processing
 
1. On checkout, order details are saved to the `orders` and `order_items` tables.
2. Cart is cleared from both session and database.
3. Product stock is updated automatically.
4. Order status starts as **Pending**.
 
### Admin Dashboard
 
- Real-time statistics: total products, users, orders, and revenue.
- Quick access to all management functions.
 
### File Upload
 
- Product images are uploaded via Spring's `MultipartFile`.
- Stored in a configurable directory (e.g., `uploads/`) and served as static resources.
 
---
 
## 🔄 Migration Notes (JSP/Servlet → Spring Boot)
 
| JSP/Servlet Concept | Spring Boot Equivalent |
|---------------------|------------------------|
| `web.xml` | `application.properties` / `@Configuration` |
| Servlet classes | `@Controller` / `@RestController` |
| `HttpSession` manual handling | Spring Security `SecurityContext` + session |
| Manual JDBC + DAO | `JpaRepository` interfaces |
| `@MultipartConfig` | `MultipartFile` + `MultipartConfigElement` |
| JSP + JSTL views | Thymeleaf templates (or JSP if retained) |
| External Tomcat WAR | Embedded Tomcat fat JAR |
| Manual `PreparedStatement` | JPA criteria / parameterized queries (built-in SQL injection protection) |
| Hardcoded admin login | `SecurityConfig` + role-based access (`ROLE_ADMIN`, `ROLE_USER`) |
 
---
 
## 📹 Project Demo Video
 
<p align="center">
  <a href=" " target="_blank">
    <img src="https://img.shields.io/badge/▶️_Watch_Demo_on_Google_Drive-4285F4?style=for-the-badge&logo=googledrive&logoColor=white" alt="Watch Demo">
  </a>
</p>
 
<p align="center">
  <i>Click the button above to view the complete project demonstration on Google Drive</i>
</p>
 
---
 
## 🤝 Contributing
 
1. Fork the repository.
2. Create a feature branch (`git checkout -b feature/amazing-feature`).
3. Commit your changes (`git commit -m 'Add amazing feature'`).
4. Push to the branch (`git push origin feature/amazing-feature`).
5. Open a Pull Request.
 
---
 
## 📄 License
 
This project is open-source and available under the **MIT License**.
 
---
 
## 👨‍💻 Author
 
**Yashodeep Badge**
 
- 📧 Email: [yashodeepbadge190@gmail.com](mailto:yashodeepbadge190@gmail.com)
- 🐙 GitHub: [@yashodeep003](https://github.com/yashodeep003)
 
