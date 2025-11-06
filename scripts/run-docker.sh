#!/bin/bash

# MyCC App - Production Docker Runner
# Builds and runs everything in Docker containers

set -e

echo "========================================="
echo "MyCC App - Docker Production Mode"
echo "========================================="
echo ""

# Check if setup has been run
if [ ! -f .env ]; then
    echo "⚠ .env file not found. Running setup first..."
    bash scripts/setup.sh
fi

echo "Building Docker images..."
docker-compose build

echo ""
echo "Starting all services..."
echo ""
echo "This will start:"
echo "  - PostgreSQL on port 5432"
echo "  - Backend API on port 8080"
echo "  - Frontend on port 3000"
echo ""

# Start services
docker-compose up -d

echo ""
echo "========================================="
echo "✓ All services started successfully!"
echo "========================================="
echo ""
echo "Access the application:"
echo "  Frontend: http://localhost:3000"
echo "  Backend API: http://localhost:8080/api"
echo ""
echo "Useful commands:"
echo "  View logs: docker-compose logs -f"
echo "  Stop services: docker-compose down"
echo "  Restart: docker-compose restart"
echo ""
echo "Checking service status..."
docker-compose ps

echo ""
echo "Tailing logs (Ctrl+C to exit)..."
docker-compose logs -f
