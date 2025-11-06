# E-commerce Monorepo

A simple e-commerce application built with React and Spring Boot in a monorepo structure.

## Project Structure

```
my-cc-app/
├── frontend/           # React application
│   ├── public/
│   ├── src/
│   └── package.json
├── backend/            # Spring Boot application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/ecommerce/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
├── shared/             # Shared documentation
│   └── docs/
│       ├── API.md      # API documentation
│       └── SETUP.md    # Setup guide
├── docker-compose.yml  # PostgreSQL database configuration
├── Makefile            # Convenience commands
└── README.md           # This file
```

## Technology Stack

### Frontend
- React 18
- React Scripts
- CSS3

### Backend
- Java 17
- Spring Boot 3.1.5
- Spring Data JPA
- PostgreSQL

### Infrastructure
- Docker & Docker Compose
- PostgreSQL 15

## Quick Start

### Prerequisites
- Node.js 16+ and npm
- Java 17+
- Maven 3.6+
- Docker and Docker Compose

### Using Makefile (Recommended)

```bash
# Start the database
make start-db

# Start the backend (in a new terminal)
make start-backend

# Start the frontend (in a new terminal)
make start-frontend
```

### Manual Setup

1. **Start PostgreSQL Database:**
   ```bash
   docker-compose up -d
   ```

2. **Start Backend:**
   ```bash
   cd backend
   mvn spring-boot:run
   ```
   Backend runs on http://localhost:8080

3. **Start Frontend:**
   ```bash
   cd frontend
   npm install
   npm start
   ```
   Frontend runs on http://localhost:3000

## Features

- Product listing and management
- RESTful API endpoints
- PostgreSQL database integration
- CORS configured for local development
- Responsive UI

## API Documentation

See [API.md](./shared/docs/API.md) for detailed API documentation.

## Development

### Backend Development
- API endpoints: http://localhost:8080/api
- H2 Console (if enabled): http://localhost:8080/h2-console

### Frontend Development
- Application: http://localhost:3000
- Hot reload enabled

## Database

PostgreSQL database credentials:
- Host: localhost
- Port: 5432
- Database: ecommerce
- Username: postgres
- Password: postgres

## Commands Reference

### Database
```bash
make start-db      # Start PostgreSQL container
make stop-db       # Stop PostgreSQL container
make clean-db      # Remove database container and volumes
```

### Backend
```bash
make start-backend # Run Spring Boot application
make build-backend # Build backend JAR file
```

### Frontend
```bash
make start-frontend # Run React development server
make build-frontend # Build React production bundle
```

### Cleanup
```bash
make clean         # Clean all build artifacts
```

## Project Status

Current features:
- ✅ Basic product CRUD operations
- ✅ REST API endpoints
- ✅ Database integration
- ✅ Frontend product listing

Coming soon:
- Shopping cart functionality
- Order management
- User authentication
- Payment integration

## Contributing

This is a simple demo project. Feel free to fork and modify as needed.

## License

MIT
