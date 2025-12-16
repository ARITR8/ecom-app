# E-Commerce Application

A robust, production-ready RESTful e-commerce application built with Spring Boot, featuring user management, product catalog, shopping cart, and order processing capabilities.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [API Documentation](#api-documentation)
- [Running the Application](#running-the-application)
- [Docker/Podman Support](#dockerpodman-support)
- [Project Structure](#project-structure)
- [Monitoring & Health Checks](#monitoring--health-checks)
- [Database](#database)
- [Testing](#testing)
- [Contributing](#contributing)
- [License](#license)
- [Author](#author)

## 🎯 Overview

This e-commerce application provides a complete backend solution for managing users, products, shopping carts, and orders. Built following industry best practices with clean architecture, separation of concerns, and comprehensive error handling.

## ✨ Features

### User Management

- User registration and profile management
- Role-based access control (CUSTOMER, ADMIN)
- Address management with one-to-one relationship

### Product Management

- CRUD operations for products
- Product search with keyword matching
- Stock quantity management
- Soft delete functionality (active/inactive products)
- Category-based organization

### Shopping Cart

- Add products to cart with quantity management
- Automatic price calculation
- Cart item updates (increment quantity for existing items)
- Remove items from cart
- View user's cart

### Order Processing

- Create orders from cart items
- Automatic cart clearing after order placement
- Order status tracking (PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED)
- Order history with detailed item information

### Monitoring & Observability

- Spring Boot Actuator integration
- Health checks and metrics
- Application monitoring endpoints

## 🛠 Tech Stack

- **Framework**: Spring Boot 4.0.0
- **Language**: Java 21
- **Build Tool**: Maven
- **Database**: H2 Database (In-Memory)
- **ORM**: Spring Data JPA / Hibernate
- **API**: RESTful Web Services
- **Monitoring**: Spring Boot Actuator
- **Containerization**: Docker/Podman support
- **Code Generation**: Lombok

## 🏗 Architecture

The application follows a layered architecture pattern:

```
┌─────────────────────────────────────┐
│         Controllers (REST API)       │
├─────────────────────────────────────┤
│         Services (Business Logic)    │
├─────────────────────────────────────┤
│      Repositories (Data Access)      │
├─────────────────────────────────────┤
│         Models (Entities)            │
└─────────────────────────────────────┘
```

### Key Design Patterns

- **DTO Pattern**: Separation of API contracts from domain models
- **Repository Pattern**: Abstraction of data access layer
- **Service Layer**: Business logic encapsulation
- **RESTful Design**: Stateless, resource-based API

## 📦 Prerequisites

- **Java**: JDK 21 or higher
- **Maven**: 3.6+ (or use included Maven Wrapper)
- **Docker/Podman**: For containerized deployment (optional)
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code (recommended)

## 🚀 Installation

### Clone the Repository

```bash
git clone <repository-url>
cd ecom-app
```

### Build the Project

```bash
# Using Maven Wrapper (recommended)
./mvnw clean install

# Or using Maven directly
mvn clean install
```

### Run the Application

```bash
# Using Maven Wrapper
./mvnw spring-boot:run

# Or using Maven directly
mvn spring-boot:run
```

The application will start on `http://localhost:9090`

## ⚙️ Configuration

### Application Properties

Key configuration options in `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=9090
spring.application.name=ecom-app

# Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.h2.console.enabled=true

# JPA Configuration
spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=true

# Actuator Configuration
management.endpoints.web.exposure.include=*
management.endpoint.health.show-details=always
```

### H2 Database Console

Access the H2 console at: `http://localhost:9090/h2-console`

- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (leave empty)

## 📚 API Documentation

### Base URL

```
http://localhost:9090/api
```

### User Endpoints

| Method | Endpoint          | Description     |
| ------ | ----------------- | --------------- |
| `GET`  | `/api/users`      | Get all users   |
| `GET`  | `/api/users/{id}` | Get user by ID  |
| `POST` | `/api/users`      | Create new user |
| `PUT`  | `/api/users/{id}` | Update user     |

**Example Request (Create User)**:

```json
POST /api/users
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "phone": "1234567890",
  "address": {
    "street": "123 Main St",
    "city": "New York",
    "state": "NY",
    "country": "USA",
    "zipCode": "10001"
  }
}
```

### Product Endpoints

| Method   | Endpoint                                 | Description             |
| -------- | ---------------------------------------- | ----------------------- |
| `GET`    | `/api/products`                          | Get all active products |
| `GET`    | `/api/products/{id}`                     | Get product by ID       |
| `GET`    | `/api/products/search?keyword={keyword}` | Search products         |
| `POST`   | `/api/products`                          | Create new product      |
| `PUT`    | `/api/products/{id}`                     | Update product          |
| `DELETE` | `/api/products/{id}`                     | Soft delete product     |

**Example Request (Create Product)**:

```json
POST /api/products
Content-Type: application/json

{
  "name": "iPhone 15 Pro",
  "description": "Latest iPhone with advanced features",
  "price": 999.99,
  "quantity": 10,
  "category": "Electronics",
  "imageUrl": "https://example.com/iphone15.jpg"
}
```

### Cart Endpoints

| Method   | Endpoint                      | Description           | Headers               |
| -------- | ----------------------------- | --------------------- | --------------------- |
| `GET`    | `/api/cart`                   | Get user's cart       | `X-User-Id: {userId}` |
| `POST`   | `/api/cart`                   | Add item to cart      | `X-User-Id: {userId}` |
| `DELETE` | `/api/cart/items/{productId}` | Remove item from cart | `X-User-Id: {userId}` |

**Example Request (Add to Cart)**:

```json
POST /api/cart
X-User-Id: {userId}
Content-Type: application/json

{
  "productId": 1,
  "quantity": 2
}
```

### Order Endpoints

| Method | Endpoint      | Description            | Headers               |
| ------ | ------------- | ---------------------- | --------------------- |
| `POST` | `/api/orders` | Create order from cart | `X-User-Id: {userId}` |

**Example Request (Place Order)**:

```
POST /api/orders
X-User-Id: {userId}
```

## 🐳 Docker/Podman Support

### Building Docker Image

#### Option 1: Using Dockerfile (Recommended for Podman)

```bash
# Build JAR file
./mvnw clean package

# Build Docker image
docker build -t ecom-app:latest .
# Or with Podman:
podman build -t ecom-app:latest .
```

#### Option 2: Using Spring Boot Maven Plugin

```bash
# Build Docker image using Buildpacks
./mvnw spring-boot:build-image
```

### Running Container

```bash
# Run in foreground
docker run -p 9090:9090 ecom-app:latest

# Run in detached mode
docker run -d -p 9090:9090 --name ecom-app-container ecom-app:latest

# View logs
docker logs ecom-app-container

# Stop container
docker stop ecom-app-container
```

**Podman Commands** (replace `docker` with `podman`):

```bash
podman run -d -p 9090:9090 --name ecom-app-container ecom-app:latest
podman logs ecom-app-container
podman stop ecom-app-container
```

## 📁 Project Structure

```
ecom-app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ecom/app/ecom_app/
│   │   │       ├── cart/              # Shopping cart module
│   │   │       │   ├── controller/
│   │   │       │   ├── dto/
│   │   │       │   ├── model/
│   │   │       │   ├── repository/
│   │   │       │   └── service/
│   │   │       ├── order/              # Order processing module
│   │   │       │   ├── controller/
│   │   │       │   ├── dto/
│   │   │       │   ├── model/
│   │   │       │   ├── repository/
│   │   │       │   └── service/
│   │   │       ├── product/            # Product management module
│   │   │       │   ├── controller/
│   │   │       │   ├── dto/
│   │   │       │   ├── model/
│   │   │       │   ├── repository/
│   │   │       │   └── service/
│   │   │       ├── user/               # User management module
│   │   │       │   ├── controller/
│   │   │       │   ├── dto/
│   │   │       │   ├── model/
│   │   │       │   ├── repository/
│   │   │       │   └── service/
│   │   │       └── EcomAppApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── Dockerfile
├── pom.xml
└── README.md
```

## 📊 Monitoring & Health Checks

### Actuator Endpoints

The application exposes Spring Boot Actuator endpoints for monitoring:

| Endpoint             | Description                  |
| -------------------- | ---------------------------- |
| `/actuator`          | List all available endpoints |
| `/actuator/health`   | Application health status    |
| `/actuator/info`     | Application information      |
| `/actuator/metrics`  | Application metrics          |
| `/actuator/env`      | Environment variables        |
| `/actuator/beans`    | Spring beans                 |
| `/actuator/mappings` | URL mappings                 |

**Example Health Check**:

```bash
curl http://localhost:9090/actuator/health
```

Response:

```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP",
      "details": {
        "database": "H2",
        "validationQuery": "isValid()"
      }
    }
  }
}
```

## 🗄 Database

### Entity Relationships

- **User** ↔ **Address**: One-to-One
- **User** ↔ **CartItem**: One-to-Many
- **User** ↔ **Order**: One-to-Many
- **Product** ↔ **CartItem**: One-to-Many
- **Product** ↔ **OrderItem**: One-to-Many
- **Order** ↔ **OrderItem**: One-to-Many

### Database Schema

- `user_table`: User information
- `addresses`: User addresses
- `products`: Product catalog
- `cart_item`: Shopping cart items
- `orders`: Order information
- `order_item`: Order line items

## 🧪 Testing

### Manual Testing

Use Postman or curl to test the API endpoints:

```bash
# Create a user
curl -X POST http://localhost:9090/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "phone": "1234567890",
    "address": {
      "street": "123 Main St",
      "city": "New York",
      "state": "NY",
      "country": "USA",
      "zipCode": "10001"
    }
  }'

# Get all products
curl http://localhost:9090/api/products

# Search products
curl "http://localhost:9090/api/products/search?keyword=iPhone"
```

### Automated Testing

Run tests with Maven:

```bash
./mvnw test
```

## 🤝 Contributing

Contributions are welcome! Please follow these guidelines:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Code Style

- Follow Java naming conventions
- Use meaningful variable and method names
- Add Javadoc comments for public methods
- Maintain consistent indentation (4 spaces)

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👤 Author

**Aritra Das**

- Email: aritradas75@gmail.com
- GitHub: [@yourusername](https://github.com/yourusername)

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- H2 Database for in-memory database support
- All open-source contributors

---

**Note**: This is a practice/learning project. For production use, consider:

- Using a production-grade database (PostgreSQL, MySQL)
- Implementing authentication and authorization (Spring Security)
- Adding comprehensive test coverage
- Setting up CI/CD pipelines
- Implementing caching strategies
- Adding API rate limiting
- Setting up proper logging and monitoring
