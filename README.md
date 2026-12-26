# Online Shopping Application - Java Spring Boot Microservices

Individual mini project - Spring Boot 3.3.4 + Spring Cloud 2023.0.3 + MySQL 8 + Docker + Postman.

## Modules

| Service | Port | Database | Description |
|---------|------|----------|-------------|
| Eureka Server | 8761 | - | Service discovery |
| API Gateway | 8080 | - | Central routing |
| User Service | 8081 | user_db | User registration and management |
| Product Service | 8082 | product_db | Product CRUD |
| Order Service | 8083 | order_db | Place orders + Feign calls to User/Product |
| Payment Service | 8084 | payment_db | Simulated payment processing |

## Tech Stack
Java 17, Spring Boot 3.3.4, Spring Cloud 2023.0.3 (Eureka, Gateway, OpenFeign), MySQL 8, Maven, Postman, VS Code

## How to Run
1. MySQL (Docker): docker run -d --name shop-mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root mysql:8
2. Eureka Server: cd eureka-server && mvn spring-boot:run
3. Product Service: cd product-service && mvn spring-boot:run
4. User Service: cd user-service && mvn spring-boot:run
5. Order Service: cd order-service && mvn spring-boot:run
6. Payment Service: cd payment-service && mvn spring-boot:run
7. API Gateway: cd api-gateway && mvn spring-boot:run

Eureka dashboard: http://localhost:8761
All APIs via Gateway: http://localhost:8080/api/...

## API Endpoints (via Gateway)
- Users: POST /api/users/register, GET /api/users, GET /api/users/{id}, PUT /api/users/{id}, DELETE /api/users/{id}
- Products: POST /api/products, GET /api/products, GET /api/products/{id}, PUT /api/products/{id}, DELETE /api/products/{id}, GET /api/products/search?name=..., GET /api/products/category/{category}
- Orders: POST /api/orders, GET /api/orders, GET /api/orders/{id}, GET /api/orders/user/{userId}, PUT /api/orders/{id}/status?status=PAID, DELETE /api/orders/{id}
- Payments: POST /api/payments/process, GET /api/payments, GET /api/payments/{id}, GET /api/payments/order/{orderId}

## Highlights
- Eureka service discovery for all 5 services
- API Gateway with lb:// load-balanced routing
- Feign clients: Order -> User and Order -> Product
- Database-per-service pattern
- Bean validation + global exception handler
- Simulated payments with UUID transaction reference

## Author
Latheef Shaik
