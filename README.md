# Project Management System - Backend

A Spring Boot REST API for managing Customers, Projects, and Employees.

## 🚀 Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API

## 📌 Features

- Customer CRUD Operations
- Project CRUD Operations
- Employee CRUD Operations
- DTO Pattern
- Exception Handling
- Layered Architecture
- MySQL Database Integration
- RESTful APIs

## 📂 Project Structure

src
├── controller
├── service
├── repository
├── entity
├── dto
├── exception

## Database

MySQL

Tables:

- Customers
- Projects
- Employees

## API Endpoints

### Customer

GET /api/customers

POST /api/customers

PUT /api/customers/{id}

DELETE /api/customers/{id}

### Project

GET /api/projects

POST /api/projects

PUT /api/projects/{id}

DELETE /api/projects/{id}

### Employee

GET /api/employees

POST /api/employees

PUT /api/employees/{id}

DELETE /api/employees/{id}

## How to Run

1. Clone the repository

```
git clone https://github.com/PrathameshDekhale/project-management-system-backend.git
```

2. Configure MySQL in application.properties

3. Run

```
mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

## Author

Prathamesh Dhekale
