#!/bin/bash

# MyCC App - Development Mode Runner
# Starts all services in development mode with hot reload

set -e

echo "========================================="
echo "MyCC App - Development Mode"
echo "========================================="
echo ""

# Check if setup has been run
if [ ! -f .env ]; then
    echo "⚠ .env file not found. Running setup first..."
    bash scripts/setup.sh
fi

echo "Starting all services in development mode..."
echo ""
echo "This will start:"
echo "  - PostgreSQL on port 5432"
echo "  - Backend API on port 8080"
echo "  - Frontend on port 3000"
echo ""

# Start services using development compose file
docker-compose -f docker-compose.dev.yml up

# When user stops with Ctrl+C, clean up
trap 'echo "Stopping services..."; docker-compose -f docker-compose.dev.yml down; exit 0' INT TERM

echo ""
echo "========================================="
echo "Services are running!"
echo "========================================="
echo ""
echo "Access the application:"
echo "  Frontend: http://localhost:3000"
echo "  Backend API: http://localhost:8080/api"
echo "  Database: localhost:5432 (user: postgres, password: postgres)"
echo ""
echo "Press Ctrl+C to stop all services"
echo ""
