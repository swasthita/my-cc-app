#!/bin/bash

# MyCC App Setup Script
# This script initializes the database and installs dependencies

set -e

echo "========================================="
echo "MyCC App - Setup Script"
echo "========================================="
echo ""

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    echo "Error: Docker is not installed. Please install Docker first."
    exit 1
fi

# Check if Docker Compose is installed
if ! command -v docker-compose &> /dev/null && ! docker compose version &> /dev/null; then
    echo "Error: Docker Compose is not installed. Please install Docker Compose first."
    exit 1
fi

echo "✓ Docker and Docker Compose are installed"
echo ""

# Create .env file if it doesn't exist
if [ ! -f .env ]; then
    echo "Creating .env file from .env.example..."
    cp .env.example .env
    echo "✓ .env file created"
else
    echo "✓ .env file already exists"
fi

echo ""
echo "Installing backend dependencies..."
cd backend
if command -v mvn &> /dev/null; then
    mvn dependency:go-offline
    echo "✓ Backend dependencies installed"
else
    echo "⚠ Maven not installed locally. Dependencies will be installed in Docker."
fi
cd ..

echo ""
echo "Installing frontend dependencies..."
cd frontend
if command -v npm &> /dev/null; then
    npm install
    echo "✓ Frontend dependencies installed"
else
    echo "⚠ Node.js/npm not installed locally. Dependencies will be installed in Docker."
fi
cd ..

echo ""
echo "Starting PostgreSQL database..."
docker-compose up -d postgres

echo "Waiting for database to be ready..."
sleep 5

echo ""
echo "========================================="
echo "✓ Setup completed successfully!"
echo "========================================="
echo ""
echo "Next steps:"
echo "  - Run 'bash scripts/run-dev.sh' for development mode"
echo "  - Run 'bash scripts/run-docker.sh' to run in Docker"
echo ""
