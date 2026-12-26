# Online Shopping Application – Java Spring Boot Microservices

**Author:** Shaik Latheef
**Tech Stack:** Java 17, Spring Boot 3.3.4, Spring Cloud 2023.0.3, MySQL 8, Docker, Postman

## 1. Introduction
Spring Boot Microservices with 6 modules: database-per-service, Eureka discovery, API Gateway, OpenFeign.

## 2. Architecture
Postman -> API Gateway (8080) -> User (8081), Product (8082), Order (8083), Payment (8084). All register with Eureka (8761).

## 3. Modules

### Eureka Server (8761)
Service discovery. Dashboard: http://localhost:8761 (local only)

### API Gateway (8080)
Routes /api/users/**, /api/products/**, /api/orders/**, /api/payments/** using lb://

### User Service (8081, user_db)
POST /api/users/register, GET /api/users, GET /api/users/{id}, PUT /api/users/{id}, DELETE /api/users/{id}

### Product Service (8082, product_db)
POST /api/products, GET /api/products, GET /api/products/{id}, PUT /api/products/{id}, DELETE /api/products/{id}, GET /api/products/search?name=..., GET /api/products/category/{category}

### Order Service (8083, order_db)
POST /api/orders (Feign validates user and computes total), GET /api/orders, GET /api/orders/{id}, GET /api/orders/user/{userId}, PUT /api/orders/{id}/status?status=PAID, DELETE /api/orders/{id}

### Payment Service (8084, payment_db)
POST /api/payments/process, GET /api/payments, GET /api/payments/{id}, GET /api/payments/order/{orderId}

## 4. Database Schema
See sql/schema.sql

## 5. How to Run
1. MySQL: docker run -d --name shop-mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root mysql:8
2. Eureka: cd eureka-server && mvn spring-boot:run
3. Product: cd product-service && mvn spring-boot:run
4. User: cd user-service && mvn spring-boot:run
5. Order: cd order-service && mvn spring-boot:run
6. Payment: cd payment-service && mvn spring-boot:run
7. Gateway: cd api-gateway && mvn spring-boot:run

## 6. Testing
All API calls via Gateway: http://localhost:8080/api/... (local URLs, only work when services run)
See screenshots folder for Postman test results.

## 7. Highlights
- Eureka service discovery
- API Gateway with lb:// routing
- Feign inter-service calls (Order -> User, Order -> Product)
- Database-per-service pattern
- Bean validation + global exception handling
- Simulated payments with UUID transaction reference

## 8. Author
Shaik Latheef

## Architecture Diagram
![Architecture](docs/architecture.png)
