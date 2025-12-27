#!/bin/bash

echo "Building Spring Boot Healthcare Management Application..."

cd springapp

echo "Cleaning previous builds..."
./mvnw clean

echo "Running tests..."
./mvnw test

echo "Building application..."
./mvnw package -DskipTests

echo "Build completed successfully!"
echo "JAR file location: target/springapp-0.0.1-SNAPSHOT.jar"