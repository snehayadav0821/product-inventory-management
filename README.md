
# Product Inventory Management System

A RESTful backend application built using Java,
Spring Boot and MySQL for managing product inventory,
categories, stock levels and user access.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Spring Security
- JWT Authentication
- BCrypt
- Swagger / OpenAPI
- JUnit
- Mockito
- MockMvc
- H2 Database
- Postman

## Features

- Product CRUD operations
- Category management
- Inventory tracking
- Low-stock identification
- Product search and filtering
- Price-range filtering
- Inventory value calculation
- Pagination and sorting
- Request and Response DTOs
- Entity relationships
- Input validation
- Global exception handling
- User registration and login
- JWT authentication
- USER and ADMIN authorization
- API documentation
- Unit and integration testing

## Application Architecture

Controller -> Service -> Repository -> Database

Security is implemented using Spring Security
and a custom JWT authentication filter.

## Authentication APIs

| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /auth/register | Public |
| POST | /auth/login | Public |

## Product APIs

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /products | USER, ADMIN |
| GET | /products/{id} | USER, ADMIN |
| POST | /products | ADMIN |
| PUT | /products/{id} | ADMIN |
| DELETE | /products/{id} | ADMIN |
| GET | /products/paginated | USER, ADMIN |
| GET | /products/search | USER, ADMIN |
| GET | /products/low-stock | USER, ADMIN |
| GET | /products/price-range | USER, ADMIN |
| GET | /products/inventory-value | USER, ADMIN |

## Environment Variables

Configure the following environment variables:

- DB_PASSWORD
- JWT_SECRET
- ADMIN_PASSWORD

Never commit actual credentials to the repository.

## Running Locally

1. Install Java, Maven and MySQL.
2. Create a database named inventory_db.
3. Configure the environment variables.
4. Execute mvn clean package.
5. Execute mvn spring-boot:run.

## API Documentation

http://localhost:8080/swagger-ui/index.html

## Running Tests

mvn clean test

## Future Enhancements

- Docker containerization
- Cloud deployment
- CI/CD pipeline
- Refresh token implementation
- Inventory management frontend

## Author

Sneha Jangala
