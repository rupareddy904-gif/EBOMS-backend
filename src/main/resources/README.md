# EBOMS – Enterprise Business & Operations Management System

## Project Description
EBOMS is a web-based application developed to manage business operations.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Spring Security
- JWT Authentication
- BCrypt
- HTML, CSS, JavaScript
- Maven

## Main Modules
1. Employee Management
2. Customer Management
3. Product Management
4. Inventory Management
5. Order Management
6. Support Ticket Management
7. User Registration and Login

## Features
- CRUD operations
- REST API development
- Input validation
- MySQL database integration
- JWT-based authentication
- Role-based authorization
- Password encryption

## Run Backend

Run this command from the backend folder:

    .\mvnw.cmd spring-boot:run

Backend URL: http://localhost:8080

## API Endpoints
- /api/v1/employees
- /api/v1/customers
- /api/v1/products
- /api/v1/inventory
- /api/v1/orders
- /api/v1/tickets
- /api/v1/auth/register
- /api/v1/auth/login