.PHONY: help start-db stop-db clean-db start-backend start-frontend build-backend build-frontend clean install

# Default target
help:
	@echo "E-commerce Monorepo - Available Commands"
	@echo "========================================="
	@echo ""
	@echo "Database:"
	@echo "  make start-db       - Start PostgreSQL database"
	@echo "  make stop-db        - Stop PostgreSQL database"
	@echo "  make clean-db       - Remove database container and volumes"
	@echo ""
	@echo "Backend:"
	@echo "  make start-backend  - Run Spring Boot application"
	@echo "  make build-backend  - Build backend JAR file"
	@echo ""
	@echo "Frontend:"
	@echo "  make install        - Install frontend dependencies"
	@echo "  make start-frontend - Run React development server"
	@echo "  make build-frontend - Build React production bundle"
	@echo ""
	@echo "Cleanup:"
	@echo "  make clean          - Clean all build artifacts"
	@echo ""

# Database commands
start-db:
	@echo "Starting PostgreSQL database..."
	docker-compose up -d
	@echo "Database started on localhost:5432"

stop-db:
	@echo "Stopping PostgreSQL database..."
	docker-compose down
	@echo "Database stopped"

clean-db:
	@echo "Removing database container and volumes..."
	docker-compose down -v
	@echo "Database cleaned"

# Backend commands
start-backend:
	@echo "Starting Spring Boot backend..."
	cd backend && mvn spring-boot:run

build-backend:
	@echo "Building backend..."
	cd backend && mvn clean package
	@echo "Backend built successfully"

# Frontend commands
install:
	@echo "Installing frontend dependencies..."
	cd frontend && npm install
	@echo "Frontend dependencies installed"

start-frontend:
	@echo "Starting React frontend..."
	cd frontend && npm start

build-frontend:
	@echo "Building frontend..."
	cd frontend && npm run build
	@echo "Frontend built successfully"

# Cleanup
clean:
	@echo "Cleaning build artifacts..."
	rm -rf backend/target
	rm -rf frontend/build
	rm -rf frontend/node_modules
	@echo "Cleanup complete"
