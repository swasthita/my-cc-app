# MyCC App - Full-Stack E-Commerce Application

A modern, full-stack e-commerce application built with Spring Boot, React, and PostgreSQL, fully containerized with Docker.

## 📋 Table of Contents

- [Technology Stack](#technology-stack)
- [Architecture](#architecture)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Quick Start](#quick-start)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Project Structure](#project-structure)
- [Development](#development)
- [Testing](#testing)
- [Troubleshooting](#troubleshooting)

## 🚀 Technology Stack

### Backend
- **Java 17** - Programming language
- **Spring Boot 3.2.0** - Application framework
- **Spring Data JPA** - Data persistence
- **PostgreSQL** - Database
- **Maven** - Build tool
- **Lombok** - Reduce boilerplate code

### Frontend
- **React 18** - UI library
- **Vite** - Build tool and dev server
- **React Router** - Client-side routing
- **Axios** - HTTP client
- **CSS3** - Styling

### DevOps
- **Docker** - Containerization
- **Docker Compose** - Multi-container orchestration
- **Nginx** - Web server for production frontend

## 🏗️ Architecture

```
┌─────────────────┐      ┌─────────────────┐      ┌─────────────────┐
│                 │      │                 │      │                 │
│   React SPA     │─────▶│  Spring Boot    │─────▶│   PostgreSQL    │
│   (Port 3000)   │      │   (Port 8080)   │      │   (Port 5432)   │
│                 │      │                 │      │                 │
└─────────────────┘      └─────────────────┘      └─────────────────┘
     Frontend                  Backend                 Database
```

### Application Flow

1. **Frontend (React)** - User interface for browsing products, managing cart, and checkout
2. **Backend (Spring Boot)** - RESTful API handling business logic and data persistence
3. **Database (PostgreSQL)** - Stores products, cart items, and orders
4. **Docker Network** - All services communicate through a custom bridge network

### Key Design Patterns

- **MVC Architecture** - Separation of concerns in backend
- **Repository Pattern** - Data access abstraction
- **Context API** - State management in React
- **RESTful API** - Stateless communication between frontend and backend

## ✨ Features

### User Features
- ✅ Browse product catalog
- ✅ Search products by name
- ✅ View product details
- ✅ Add products to cart
- ✅ Update cart quantities
- ✅ Remove items from cart
- ✅ Checkout and create orders
- ✅ View order confirmation

### Technical Features
- ✅ Responsive design
- ✅ Real-time cart updates
- ✅ Session-based cart management
- ✅ CORS configuration for cross-origin requests
- ✅ Hot reload for development
- ✅ Docker containerization
- ✅ Database persistence
- ✅ Input validation

## 📦 Prerequisites

- **Docker** (version 20.10 or higher)
- **Docker Compose** (version 2.0 or higher)

Optional (for local development without Docker):
- **Java 17** or higher
- **Node.js 18** or higher
- **Maven 3.9** or higher
- **PostgreSQL 15** or higher

## 🚀 Quick Start

### 1. Clone the Repository

```bash
git clone https://github.com/swasthita/my-cc-app.git
cd my-cc-app
```

### 2. Run Setup

```bash
bash scripts/setup.sh
```

This will:
- Create `.env` file from `.env.example`
- Install dependencies (if Maven/Node are available locally)
- Start PostgreSQL database

### 3. Start the Application

**Option A: Development Mode (with hot reload)**
```bash
bash scripts/run-dev.sh
```

**Option B: Production Mode (Docker)**
```bash
bash scripts/run-docker.sh
```

### 4. Access the Application

- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080/api
- **Database**: localhost:5432 (user: `postgres`, password: `postgres`)

## 🎯 Running the Application

### Development Mode

Development mode provides hot reload for both frontend and backend:

```bash
bash scripts/run-dev.sh
```

This starts:
- PostgreSQL database
- Spring Boot backend with Spring DevTools
- React frontend with Vite HMR

Changes to source code will automatically reload.

### Production Mode

Production mode builds optimized Docker images:

```bash
bash scripts/run-docker.sh
```

This:
- Builds production-ready Docker images
- Starts all services in containers
- Serves frontend through Nginx

### Stopping Services

```bash
bash scripts/stop.sh
```

Or manually:
```bash
# Stop development mode
docker-compose -f docker-compose.dev.yml down

# Stop production mode
docker-compose down
```

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Products API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/products` | Get all products |
| GET | `/products/{id}` | Get product by ID |
| GET | `/products/category/{category}` | Get products by category |
| GET | `/products/search?q={query}` | Search products by name |
| POST | `/products` | Create new product |
| PUT | `/products/{id}` | Update product |
| DELETE | `/products/{id}` | Delete product |

**Example: Get All Products**
```bash
curl http://localhost:8080/api/products
```

**Example Response:**
```json
[
  {
    "id": 1,
    "name": "Laptop Pro 15",
    "description": "High-performance laptop",
    "price": 1299.99,
    "imageUrl": "https://...",
    "stockQuantity": 50,
    "category": "Electronics"
  }
]
```

### Cart API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/cart` | Get cart items |
| POST | `/cart` | Add item to cart |
| PUT | `/cart/{itemId}` | Update cart item quantity |
| DELETE | `/cart/{itemId}` | Remove item from cart |
| DELETE | `/cart` | Clear cart |

**Note:** Cart operations require `X-Session-ID` header (automatically handled by frontend)

**Example: Add to Cart**
```bash
curl -X POST http://localhost:8080/api/cart \
  -H "Content-Type: application/json" \
  -H "X-Session-ID: my-session" \
  -d '{"productId": 1, "quantity": 2}'
```

### Orders API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/orders` | Get all orders |
| GET | `/orders/{id}` | Get order by ID |
| GET | `/orders/customer/{email}` | Get orders by customer email |
| POST | `/orders` | Create new order |
| PATCH | `/orders/{id}/status` | Update order status |

**Example: Create Order**
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -H "X-Session-ID: my-session" \
  -d '{
    "customerName": "John Doe",
    "customerEmail": "john@example.com",
    "shippingAddress": "123 Main St, New York, NY 10001"
  }'
```

## 📁 Project Structure

```
my-cc-app/
├── backend/                    # Spring Boot backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/myccapp/
│   │   │   │   ├── config/    # Configuration classes
│   │   │   │   │   └── CorsConfig.java
│   │   │   │   ├── controller/ # REST controllers
│   │   │   │   │   ├── ProductController.java
│   │   │   │   │   ├── CartController.java
│   │   │   │   │   └── OrderController.java
│   │   │   │   ├── model/     # Entity classes
│   │   │   │   │   ├── Product.java
│   │   │   │   │   ├── CartItem.java
│   │   │   │   │   ├── Order.java
│   │   │   │   │   └── OrderItem.java
│   │   │   │   ├── repository/ # JPA repositories
│   │   │   │   │   ├── ProductRepository.java
│   │   │   │   │   ├── CartItemRepository.java
│   │   │   │   │   └── OrderRepository.java
│   │   │   │   ├── service/   # Business logic
│   │   │   │   │   ├── ProductService.java
│   │   │   │   │   ├── CartService.java
│   │   │   │   │   └── OrderService.java
│   │   │   │   └── MyccappApplication.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── data.sql   # Sample data
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/                   # React frontend
│   ├── src/
│   │   ├── components/        # Reusable components
│   │   │   ├── Header.jsx
│   │   │   └── ProductCard.jsx
│   │   ├── contexts/          # React contexts
│   │   │   └── CartContext.jsx
│   │   ├── pages/             # Page components
│   │   │   ├── ProductsPage.jsx
│   │   │   ├── CartPage.jsx
│   │   │   ├── CheckoutPage.jsx
│   │   │   └── OrderConfirmationPage.jsx
│   │   ├── services/          # API services
│   │   │   └── api.js
│   │   ├── App.jsx
│   │   ├── main.jsx
│   │   └── index.css
│   ├── Dockerfile
│   ├── nginx.conf
│   ├── package.json
│   └── vite.config.js
│
├── scripts/                    # Helper scripts
│   ├── setup.sh               # Initialize project
│   ├── run-dev.sh             # Run in development mode
│   ├── run-docker.sh          # Run in Docker
│   └── stop.sh                # Stop all services
│
├── docker-compose.yml          # Production compose file
├── docker-compose.dev.yml      # Development compose file
├── .env.example               # Environment variables template
└── README.md                  # This file
```

## 🛠️ Development

### Local Development (without Docker)

#### Backend

```bash
cd backend

# Create .env file
cp .env.example .env

# Install dependencies
mvn clean install

# Run application
mvn spring-boot:run
```

Backend will start on http://localhost:8080

#### Frontend

```bash
cd frontend

# Create .env file
cp .env.example .env

# Install dependencies
npm install

# Run development server
npm run dev
```

Frontend will start on http://localhost:3000

### Environment Variables

Create a `.env` file in the root directory:

```bash
cp .env.example .env
```

Edit the values as needed:
```env
DATABASE_URL=jdbc:postgresql://localhost:5432/myccapp
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=postgres
VITE_API_URL=http://localhost:8080/api
```

### Hot Reload

Both frontend and backend support hot reload in development mode:
- **Frontend**: Vite HMR automatically reloads on file changes
- **Backend**: Spring Boot DevTools restarts the application on code changes

## 🧪 Testing

### Test the Complete Workflow

1. **Browse Products**
   - Open http://localhost:3000
   - View the product catalog
   - Use the search bar to find specific products

2. **Add to Cart**
   - Click "Add to Cart" on any product
   - See the cart badge update in the header
   - Click multiple "Add to Cart" buttons

3. **View Cart**
   - Click "Cart" in the header
   - Verify all added items are displayed
   - Update quantities using +/- buttons
   - Remove items if needed

4. **Checkout**
   - Click "Proceed to Checkout"
   - Fill in customer information:
     - Name: Your Name
     - Email: your.email@example.com
     - Address: Your shipping address
   - Click "Place Order"

5. **Order Confirmation**
   - View order confirmation page
   - Note the Order ID
   - Verify order details are correct

### API Testing with cURL

```bash
# Get all products
curl http://localhost:8080/api/products

# Search products
curl "http://localhost:8080/api/products/search?q=laptop"

# Add to cart
curl -X POST http://localhost:8080/api/cart \
  -H "Content-Type: application/json" \
  -H "X-Session-ID: test-session" \
  -d '{"productId": 1, "quantity": 1}'

# Get cart
curl -H "X-Session-ID: test-session" \
  http://localhost:8080/api/cart

# Create order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -H "X-Session-ID: test-session" \
  -d '{
    "customerName": "Test User",
    "customerEmail": "test@example.com",
    "shippingAddress": "123 Test St"
  }'
```

## 🐛 Troubleshooting

### Port Already in Use

If you get a "port already in use" error:

```bash
# Find process using the port
lsof -i :8080  # Backend
lsof -i :3000  # Frontend
lsof -i :5432  # Database

# Kill the process
kill -9 <PID>
```

### Database Connection Issues

```bash
# Check if PostgreSQL is running
docker-compose ps

# View database logs
docker-compose logs postgres

# Restart database
docker-compose restart postgres
```

### Frontend Can't Connect to Backend

1. Verify backend is running: `curl http://localhost:8080/api/products`
2. Check CORS configuration in `backend/src/main/java/com/myccapp/config/CorsConfig.java`
3. Verify `VITE_API_URL` in frontend `.env` file

### Docker Issues

```bash
# Remove all containers and volumes
docker-compose down -v

# Rebuild images
docker-compose build --no-cache

# Clean Docker system
docker system prune -a
```

### Backend Won't Start

```bash
# Check logs
docker-compose logs backend

# Common issues:
# - Database not ready: Wait a few seconds and retry
# - Port conflict: Stop other services on port 8080
# - Build failure: Check Java version and Maven dependencies
```

### Frontend Build Errors

```bash
# Clear node_modules and reinstall
cd frontend
rm -rf node_modules package-lock.json
npm install

# Clear Vite cache
rm -rf node_modules/.vite
```

## 📝 Sample Data

The application comes with pre-populated sample products:
- Laptop Pro 15
- Wireless Mouse
- Mechanical Keyboard
- USB-C Hub
- Wireless Headphones
- Smartphone Stand
- Laptop Backpack
- Webcam HD

You can add more products using the API:

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "New Product",
    "description": "Product description",
    "price": 99.99,
    "imageUrl": "https://example.com/image.jpg",
    "stockQuantity": 100,
    "category": "Electronics"
  }'
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👥 Authors

- Your Name - Initial work

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- React team for the amazing UI library
- Docker for containerization technology
