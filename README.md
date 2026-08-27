# User Management Microservice (Relational Database)

## Student Information
- **Student Name:** J P Bhanuka Viraj Madhuranga
- **Student Number:** 241711105
- **GCP Project ID:** enterprise-cloud-module-503705

---

## Project Description
User management microservice handling user registrations and instructor profiles, backed by a relational database on Google Cloud SQL (MySQL).

---

## Database Configuration
- **Database Engine:** MySQL 8.0 / Google Cloud SQL
- **ORM:** Spring Data JPA / Hibernate

---

## API Endpoints
- GET /api/v1/users — Retrieve all users
- GET /api/v1/users/{id} — Retrieve user by ID
- POST /api/v1/users — Register new user

---

## Technology Stack
- Java 25
- Spring Boot 4.1.1
- Spring Data JPA
- MySQL Connector/J
- PM2 Process Manager

---

## Running Locally
- Default Port: 8081
`ash
./mvnw clean package
java -jar target/user-service-0.0.1-SNAPSHOT.jar
`
