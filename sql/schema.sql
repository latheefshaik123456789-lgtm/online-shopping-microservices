-- Online Shopping Microservices – Database Schema

CREATE DATABASE IF NOT EXISTS user_db;
USE user_db;
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(500)
);

CREATE DATABASE IF NOT EXISTS product_db;
USE product_db;
CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(1000),
    price DOUBLE NOT NULL,
    quantity INT NOT NULL,
    category VARCHAR(255)
);

CREATE DATABASE IF NOT EXISTS order_db;
USE order_db;
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    total_amount DOUBLE,
    status VARCHAR(50),
    order_date DATETIME
);

CREATE DATABASE IF NOT EXISTS payment_db;
USE payment_db;
CREATE TABLE IF NOT EXISTS payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    amount DOUBLE NOT NULL,
    method VARCHAR(50),
    status VARCHAR(50),
    transaction_ref VARCHAR(255),
    paid_at DATETIME
);
