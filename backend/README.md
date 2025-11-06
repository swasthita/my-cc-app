# My CC App Backend

A Spring Boot application with PostgreSQL, providing REST APIs for managing products, customers, and orders.

## Features

- RESTful APIs for Products, Customers, and Orders
- PostgreSQL database with Spring Data JPA
- Automatic inventory management when creating orders
- Order total calculation from items
- Sample data initialization on startup
- Docker support for containerization

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+ (running on localhost:5432)
- Database named `myccapp`

## Database Setup

Create the database before running the application:

```bash
# Using psql
psql -U postgres
CREATE DATABASE myccapp;
\q
```

Or using command line:

```bash
createdb -U postgres myccapp
```

## Running the Application

### Option 1: Using Maven

```bash
cd backend
mvn spring-boot:run
```

### Option 2: Using Docker

```bash
cd backend
docker build -t my-cc-app-backend .
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/myccapp \
  -e SPRING_DATASOURCE_USERNAME=postgres \
  -e SPRING_DATASOURCE_PASSWORD=postgres \
  my-cc-app-backend
```

### Option 3: Build JAR and Run

```bash
cd backend
mvn clean package
java -jar target/backend-1.0.0.jar
```

## API Endpoints

The application runs on `http://localhost:8080`

### Products

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Customers

- `GET /api/customers` - Get all customers
- `GET /api/customers/{id}` - Get customer by ID
- `POST /api/customers` - Create new customer

### Orders

- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID
- `POST /api/orders` - Create new order

## Sample Data

On startup, the application initializes:
- 10 sample products (electronics and furniture)
- 3 sample customers

## Example API Requests

### Create a Product

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Product",
    "description": "A test product",
    "price": 99.99,
    "inventory": 100,
    "category": "Electronics"
  }'
```

### Create a Customer

```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Alice",
    "lastName": "Williams",
    "email": "alice.williams@example.com",
    "phone": "+1-555-0104",
    "address": "321 Elm St, Boston, MA 02101"
  }'
```

### Create an Order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "items": [
      {
        "productId": 1,
        "quantity": 2
      },
      {
        "productId": 3,
        "quantity": 1
      }
    ]
  }'
```

## Configuration

Configuration is in `src/main/resources/application.yml`:

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/myccapp
    username: postgres
    password: postgres
```

You can override these settings using environment variables:
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

## Business Logic

### Order Creation
When creating an order:
1. Validates customer exists
2. Validates products exist and have sufficient inventory
3. Reduces product inventory by ordered quantity
4. Calculates subtotal for each item (price × quantity)
5. Calculates order total from all items
6. Saves order with all items in a single transaction

## Technologies Used

- Spring Boot 3.2.0
- Spring Data JPA
- PostgreSQL
- Lombok
- Maven
