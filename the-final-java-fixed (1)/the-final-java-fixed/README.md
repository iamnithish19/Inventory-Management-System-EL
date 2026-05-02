# StockWise IMS — Inventory Management System

A full-stack Inventory Management System built with **Spring Boot** (backend) and **vanilla HTML/CSS/JS** (frontend).

---

## 🗂️ Project Structure

```
inventory-system/
├── backend/                          # Spring Boot Maven project
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/inventory/
│       │   ├── InventoryManagementApplication.java
│       │   ├── config/
│       │   │   ├── SecurityConfig.java
│       │   │   └── DataInitializer.java
│       │   ├── controller/
│       │   │   ├── AuthController.java
│       │   │   ├── ProductController.java
│       │   │   └── PurchaseController.java
│       │   ├── dto/
│       │   │   ├── AuthDTOs.java
│       │   │   ├── ProductDTOs.java
│       │   │   └── PurchaseDTOs.java
│       │   ├── entity/
│       │   │   ├── User.java
│       │   │   ├── Product.java
│       │   │   └── Purchase.java
│       │   ├── repository/
│       │   │   ├── UserRepository.java
│       │   │   ├── ProductRepository.java
│       │   │   └── PurchaseRepository.java
│       │   ├── security/
│       │   │   ├── JwtUtils.java
│       │   │   ├── JwtAuthFilter.java
│       │   │   └── CustomUserDetailsService.java
│       │   └── service/
│       │       ├── AuthService.java
│       │       ├── ProductService.java
│       │       └── PurchaseService.java
│       └── resources/
│           └── application.properties
└── frontend/
    ├── index.html                    # Login page
    ├── css/styles.css
    ├── js/
    │   ├── api.js                    # Shared API utility
    │   └── sidebar.js                # Sidebar builder
    └── pages/
        ├── register.html
        ├── dashboard.html
        ├── products.html
        ├── add-product.html
        ├── update-stock.html
        ├── purchase.html
        ├── purchase-history.html
        └── all-purchases.html
```

---

## ⚡ Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+
- A modern web browser

---

### Step 1 — Build & Run the Backend

```bash
cd backend
mvn spring-boot:run
```

The API starts at **http://localhost:8080**

> **H2 Console** (in-memory DB inspection): http://localhost:8080/h2-console  
> JDBC URL: `jdbc:h2:mem:inventorydb` | User: `sa` | Password: *(empty)*

---

### Step 2 — Open the Frontend

Simply open `frontend/index.html` in your browser.

> **Tip:** Use a local server for best experience (avoids CORS issues with file:// protocol):
> ```bash
> # Python
> cd frontend && python3 -m http.server 3000
> # Node (npx)
> cd frontend && npx serve .
> ```
> Then visit **http://localhost:3000**

---

## 🔑 Demo Accounts

| Username     | Password   | Role        | Permissions                                  |
|--------------|------------|-------------|----------------------------------------------|
| `owner`      | `owner123` | OWNER       | Full access + delete products                |
| `admin`      | `admin123` | ADMIN       | Add/edit products, view all purchases        |
| `shopkeeper` | `shop123`  | SHOPKEEPER  | Update stock levels                          |
| `customer`   | `cust123`  | CUSTOMER    | Browse products, buy, view own history       |

---

## 🔌 REST API Reference

### Auth
| Method | Endpoint             | Body                              | Auth? |
|--------|----------------------|-----------------------------------|-------|
| POST   | /api/auth/register   | `{username,password,email,role}`  | No    |
| POST   | /api/auth/login      | `{username,password}`             | No    |

### Products
| Method | Endpoint                    | Auth Role              |
|--------|-----------------------------|------------------------|
| GET    | /api/products               | All roles              |
| GET    | /api/products/{id}          | All roles              |
| POST   | /api/products               | OWNER, ADMIN           |
| PUT    | /api/products/{id}          | OWNER, ADMIN           |
| PATCH  | /api/products/{id}/stock    | OWNER, ADMIN, SHOPKEEPER |
| DELETE | /api/products/{id}          | OWNER only             |

### Purchases
| Method | Endpoint                    | Auth Role              |
|--------|-----------------------------|------------------------|
| POST   | /api/purchases/buy          | CUSTOMER               |
| GET    | /api/purchases/history      | CUSTOMER (own history) |
| GET    | /api/purchases/history/all  | OWNER, ADMIN           |

All protected endpoints require: `Authorization: Bearer <token>`

---

## 🛢️ Switch to MySQL

1. **Uncomment** the MySQL dependency in `pom.xml`:
```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

2. **Update** `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inventorydb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

3. **Comment out** the H2 dependency and H2 console settings.

---

## 🏛️ Architecture

```
Frontend (HTML/JS)
        │  HTTP REST (JSON + JWT)
        ▼
┌──────────────────┐
│   Controllers    │  ← REST endpoints, request/response mapping
├──────────────────┤
│    Services      │  ← Business logic, transactions
├──────────────────┤
│  Repositories    │  ← JPA/Hibernate data access
├──────────────────┤
│   Entities/DB    │  ← H2 / MySQL
└──────────────────┘
        │
Spring Security (JWT filter) guards all endpoints
```

---

## 🎨 Role-Based Access (UI)

The frontend automatically shows/hides navigation and actions based on the logged-in user's role. Each page also enforces access via `requireAuth(roles)` on load, redirecting unauthorized users.
