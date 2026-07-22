# ShopEase 🛍️

A modern, full-stack e-commerce web application built with Spring Boot, showcasing clean MVC architecture, RESTful API design, and a polished, Apple/Nike-inspired UI.

## Features

- **Product Catalog** — browsable product listing with search, category filtering, and pagination
- **Product Details** — dedicated pages with dynamic pricing, discount display, and stock status
- **Shopping Cart** — session-based cart with AJAX add/update/remove (no page reloads)
- **Admin Dashboard** — full CRUD for products and categories
- **Responsive Design** — mobile, tablet, and desktop layouts
- **REST API** — clean, versioned endpoints for products and categories

## Tech Stack

**Backend**
- Java 21
- Spring Boot 4
- Spring Data JPA / Hibernate
- Spring MVC + REST
- Spring Validation
- Lombok
- MySQL

**Frontend**
- Thymeleaf
- Bootstrap 5
- Vanilla JavaScript (Fetch API / AJAX)

## Architecture

The project follows a clean layered MVC architecture:

```
controller/   → REST + view controllers
service/      → business logic layer
repository/   → Spring Data JPA repositories
entity/       → JPA entities (Category, Product)
dto/          → data transfer objects
exception/    → centralized exception handling
```

## Key REST Endpoints

| Method | Endpoint | Description |
|--------|----------|--------------|
| GET | `/api/products` | Paginated product list |
| GET | `/api/products/{id}` | Single product |
| GET | `/api/products/search?keyword=` | Search products |
| POST | `/api/products` | Create product |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |
| GET | `/api/categories` | List categories |
| POST/PUT/DELETE | `/api/categories/**` | Manage categories |
| POST | `/api/cart/add` | Add item to cart |
| POST | `/api/cart/update` | Update cart item quantity |
| POST | `/api/cart/remove` | Remove item from cart |

## Getting Started

1. Clone the repository
2. Create a MySQL database: `CREATE DATABASE shopease;`
3. Configure `application.properties` with your database credentials
4. Run the application: `mvn spring-boot:run`
5. Visit `http://localhost:8080`

## What This Project Demonstrates

- Spring Boot application architecture and dependency injection
- JPA entity relationships (`@OneToMany` / `@ManyToOne`)
- RESTful API design with proper HTTP status codes
- Server-side rendering with Thymeleaf fragments (reusable navbar/footer)
- AJAX-driven interactivity without a full frontend framework
- DTO pattern for clean separation between entities and API responses
- Centralized exception handling with `@RestControllerAdvice`
