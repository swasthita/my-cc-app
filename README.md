# My E-Commerce Application

A simple e-commerce application built with a mono-repo structure, featuring a React frontend and Spring Boot backend.

## 📁 Project Structure

```
my-cc-app/
├── frontend/          # React + Vite + TypeScript
├── backend/           # Spring Boot + Maven
├── docker-compose.yml # PostgreSQL database configuration
└── README.md
```

## 🚀 Quick Start

### Prerequisites

- Node.js 20+ and npm
- Java 17+
- Maven 3.9+
- Docker and Docker Compose

### Running with Docker Compose

The easiest way to run the entire application:

```bash
# Start all services (PostgreSQL, backend, frontend)
docker-compose up --build

# Stop all services
docker-compose down

# Stop and remove volumes
docker-compose down -v
```

Services will be available at:
- **Frontend**: http://localhost:5173
- **Backend API**: http://localhost:8080
- **PostgreSQL**: localhost:5432

### Running Locally (Development)

#### 1. Start PostgreSQL

```bash
docker-compose up postgres -d
```

#### 2. Run Backend

```bash
cd backend
mvn spring-boot:run
```

The backend will start on http://localhost:8080

#### 3. Run Frontend

```bash
cd frontend
npm install
npm run dev
```

The frontend will start on http://localhost:5173

## 🛠️ Tech Stack

### Frontend
- **React** - UI library
- **Vite** - Build tool and dev server
- **TypeScript** - Type safety

### Backend
- **Spring Boot 3.2** - Java framework
- **Spring Data JPA** - Database access
- **PostgreSQL** - Database
- **Maven** - Build tool

## 📦 Available Entities

The application includes the following entities:

- **Products** - Product catalog
- **Customers** - Customer information
- **Orders** - Order management
- **OrderItems** - Items within orders

## 🔌 API Endpoints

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
- `PUT /api/customers/{id}` - Update customer
- `DELETE /api/customers/{id}` - Delete customer

### Orders
- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID
- `POST /api/orders` - Create new order
- `PUT /api/orders/{id}` - Update order
- `DELETE /api/orders/{id}` - Delete order

## 🔧 Configuration

### Database Configuration

The PostgreSQL database is configured in `docker-compose.yml`:
- **Database**: myccapp
- **Username**: postgres
- **Password**: postgres
- **Port**: 5432

Backend database configuration is in `backend/src/main/resources/application.yml`.

## 📝 Development

### Backend Development

```bash
cd backend

# Run tests
mvn test

# Build
mvn clean package

# Run
mvn spring-boot:run
```

### Frontend Development

```bash
cd frontend

# Install dependencies
npm install

# Run dev server
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview
```

## 🐳 Docker

Each service has its own Dockerfile:
- `backend/Dockerfile` - Multi-stage build for Spring Boot
- `frontend/Dockerfile` - Multi-stage build for React app

## 📄 License

This project is open source and available under the MIT License.
