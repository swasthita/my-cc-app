# E-commerce Backend

Spring Boot backend application for the e-commerce platform.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL database (via Docker Compose)

## Setup

1. Start the PostgreSQL database:
```bash
docker-compose up -d
```

2. Run the application:
```bash
mvn spring-boot:run
```

The application will run on http://localhost:8080

## API Endpoints

### Products

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create a new product
- `PUT /api/products/{id}` - Update a product
- `DELETE /api/products/{id}` - Delete a product

## Build

```bash
mvn clean package
```

## Run Tests

```bash
mvn test
```
