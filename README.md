# PayFlow – Backend Payment Processing System

## Overview

PayFlow is a backend-focused payment processing system built to simulate real-world money transfer workflows and financial transaction handling. The project is designed with scalability, clean architecture, and production-oriented backend practices in mind.

Instead of focusing on UI development, this project emphasizes:

* REST API design
* Secure transaction handling
* Layered backend architecture
* Event-driven communication
* Authentication & authorization
* Async processing
* Database management
* Exception handling
* Scalability concepts

The goal of PayFlow is to replicate how payment systems process transfers between accounts while maintaining consistency and reliability.

---

## Project Objectives

This project was created to:

* Build a backend-centric application suitable for product-company interviews
* Understand payment system architecture
* Practice Spring Boot enterprise development
* Implement clean architecture principles
* Learn asynchronous processing patterns
* Demonstrate production-style coding practices

---

## Features

### User Management

* User registration
* Secure login
* JWT-based authentication
* User account retrieval

### Account Operations

* Account creation
* Balance management
* Balance lookup APIs

### Payment Processing

* Transfer money between accounts
* Validate sender and receiver
* Verify available balance
* Track transaction status
* Maintain transaction history

### Security

* Spring Security integration
* JWT authentication
* Protected APIs
* Role-based authorization support

### Reliability Features

* Centralized exception handling
* Validation checks
* Database transaction management
* Consistent API responses

### Event Driven Components

* Kafka integration
* Async payment events
* Decoupled processing

---

## Tech Stack

### Backend

* Java
* Spring Boot
* Spring Data JPA
* Spring Security

### Database

* MySQL 

### Messaging

* Apache Kafka

### Utilities

* Lombok
* Swagger
* Maven

### Testing

* JUnit
* Mockito


## Architecture

The project follows a layered architecture:

```text
Client
   ↓
Controller Layer
   ↓
Service Layer
   ↓
Repository Layer
   ↓
Database
```

### Layer Responsibilities

#### Controller Layer

Handles incoming HTTP requests and responses.

#### Service Layer

Contains business logic and validation.

#### Repository Layer

Communicates with the database.

#### Entity Layer

Represents database models.

#### DTO Layer

Transfers request and response data.

---

## Project Structure

```text
payflow-service
│
├── controller
│      PaymentController
│      UserController
│      AccountController
│
├── service
│      PaymentService
│      UserService
│      
│
├── repository
│      PaymentRepository
│      UserRepository
│      
│
├── entity
│      User
│      Account
│      Transaction
│
├── dto
│      PaymentRequestDTO
│      PaymentResponseDTO
│
├── security
│      JwtFilter
│      JwtUtil
│      SecurityConfig
│
├── kafka
│      Producer
│      Consumer
│
├── exception
│      GlobalExceptionHandler
│
└── config
       KafkaConfig
```

---

## Database Design

### User Table

| Field    | Description        |
| -------- | ------------------ |
| id       | User identifier    |
| username | Username           |
| email    | Email              |
| password | Encrypted password |

### Account Table

| Field         | Description           |
| ------------- | --------------------- |
| id            | Account identifier    |
| accountNumber | Unique account number |
| balance       | Available balance     |
| userId        | Associated user       |

### Transaction Table

| Field           | Description                |
| --------------- | -------------------------- |
| id              | Transaction id             |
| senderAccount   | Sender account             |
| receiverAccount | Receiver account           |
| amount          | Transfer amount            |
| status          | SUCCESS / FAILED / PENDING |
| timestamp       | Created time               |

---

## API Endpoints

### Authentication

```http
POST /auth/register
POST /auth/login
```

### Accounts

```http
GET /accounts/balance
GET /accounts/{accountId}
```

### Payments

```http
POST /payments/transfer
GET /payments/{id}
GET /payments/history
```

---

## Payment Flow

```text
User Initiates Payment
        ↓
Validate Accounts
        ↓
Check Balance
        ↓
Create Transaction
        ↓
Status = PENDING
        ↓
Publish Kafka Event
        ↓
Consumer Processes Payment
        ↓
Update Status
        ↓
SUCCESS / FAILED
```

---

## Security Flow

1. User logs in
2. JWT token generated
3. Token sent in request header
4. Filter validates token
5. Request proceeds to secured APIs

---

## Exception Handling

The application includes centralized exception handling for:

* Invalid requests
* Insufficient balance
* Account not found
* Authentication failures
* Validation errors
* Internal server errors

---

## Validation Rules

Examples:

* Transfer amount > 0
* Sender account exists
* Receiver account exists
* Sender cannot transfer to self
* Sufficient balance required

---

## Running Locally


### Move to Project

```bash
cd payflow-service
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

Application:

```text
http://localhost:8080
```

---

## Swagger Documentation

```text
http://localhost:8080/swagger-ui/index.html
```

---



## Learning Outcomes

This project helped strengthen understanding of:

* Spring Boot architecture
* REST APIs
* JWT authentication
* Database design
* Event-driven systems
* Kafka workflows
* Layered architecture
* Exception handling
* Backend scalability

---

## Author

Developed as a backend-focused learning project to practice enterprise application development and production-oriented backend concepts.
