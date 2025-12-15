Spring Boot Docker Compose MySQL

This project is a Spring Boot RESTful API for managing devices.
It is built using Java 21, Spring Boot, JPA/Hibernate, MySQL, and Docker Compose, with Swagger/OpenAPI documentation and automated tests.

The project supports local development, containerized execution, and test execution with an in-memory database.

📌 Features

Create a new device

Fully or partially update an existing device

Fetch a single device

Fetch all devices

Fetch devices by brand

Fetch devices by state

Delete a device

Swagger/OpenAPI documentation

Dockerized MySQL and application

Integration tests with H2

🧰 Tech Stack

Java 21

Spring Boot

Spring Web

Spring Data JPA

Hibernate

MySQL

H2 (testing)

Maven

Docker & Docker Compose

Swagger / OpenAPI (springdoc-openapi)


⚙️ Prerequisites

Ensure the following are installed:

Java 21

Maven 3.9+

Docker

Docker Compose

🚀 Running the Application
Option 1: Run with Docker (Recommended)

Build the application and database:

docker build -t spring-boot-docker-compose-mysql .docker build -t spring-boot-docker-compose-mysql .

Start the application and database:

docker compose up -d


This will start:

MySQL database

Spring Boot application

Option 2: Run Locally (Without Docker)

Start a local MySQL instance

Update database credentials in application.yml

Run:

mvn spring-boot:run

🌐 Accessing the Application
Service	URL
REST API	http://localhost:8080
Swagger UI	http://localhost:8080/swagger-ui.html
OpenAPI Spec	http://localhost:8080/v3/api-docs
📘 API Documentation (Swagger)

Swagger is enabled using springdoc-openapi.

All endpoints are documented and accessible via:

http://localhost:8080/swagger-ui.html

🗄 Database Configuration
MySQL (Production)

Database runs inside Docker

Tables are created automatically by Hibernate

Initial data is inserted using DeviceInitializer

H2 (Testing)

Tests use an in-memory H2 database to ensure isolation.

spring:
  datasource:
    url: jdbc:h2:mem:testdb
  jpa:
    hibernate:
      ddl-auto: create-drop

🧪 Running Tests

Run all tests with:

mvn test

Important Notes

Tests use the test profile

H2 database is used instead of MySQL

DeviceInitializer is disabled during tests to avoid database conflicts

🧩 Profiles
Profile	Purpose
default	Production / Docker
test	Test execution with H2
📦 Build the Application

Create a runnable JAR:

mvn clean package

🐳 Docker Images

To rebuild images:

docker compose build --no-cache

❗ Common Issues
Table Not Found During Tests

Ensure:

spring.jpa.hibernate.ddl-auto=create-drop is set for tests

Initializers are disabled in test profile

👤 Author

Youssef Jardak
JAVA Developer
