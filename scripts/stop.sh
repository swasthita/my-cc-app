#!/bin/bash

# MyCC App - Stop Script
# Stops all running services

echo "Stopping all services..."

# Stop development services
if docker-compose -f docker-compose.dev.yml ps -q 2>/dev/null | grep -q .; then
    echo "Stopping development services..."
    docker-compose -f docker-compose.dev.yml down
fi

# Stop production services
if docker-compose ps -q 2>/dev/null | grep -q .; then
    echo "Stopping production services..."
    docker-compose down
fi

echo ""
echo "✓ All services stopped"
