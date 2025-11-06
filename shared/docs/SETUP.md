# Setup Guide

## Prerequisites

- Node.js 16+ and npm
- Java 17+
- Maven 3.6+
- Docker and Docker Compose

## Quick Start

### 1. Start the Database

```bash
docker-compose up -d
```

This will start a PostgreSQL database on port 5432.

### 2. Start the Backend

```bash
cd backend
mvn spring-boot:run
```

The backend will run on http://localhost:8080

### 3. Start the Frontend

```bash
cd frontend
npm install
npm start
```

The frontend will run on http://localhost:3000

## Using Makefile

You can also use the Makefile for convenience:

```bash
# Start database
make start-db

# Start backend
make start-backend

# Start frontend
make start-frontend

# Stop database
make stop-db

# Clean build artifacts
make clean
```

## Database

The PostgreSQL database will be accessible at:
- Host: localhost
- Port: 5432
- Database: ecommerce
- Username: postgres
- Password: postgres

## Troubleshooting

### Port Already in Use

If ports 3000, 8080, or 5432 are already in use, you'll need to:
1. Stop the service using that port
2. Or modify the port in the respective configuration files

### Database Connection Issues

Make sure Docker is running and the PostgreSQL container is up:
```bash
docker ps
```

You should see a container for PostgreSQL.
