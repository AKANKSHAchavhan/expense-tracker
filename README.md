# Expense Tracker API

A backend REST API for managing personal income and expenses, built with **Java 21 and Spring Boot**. The application provides complete transaction management, category/type filtering, financial calculations, request validation, Swagger/OpenAPI documentation, and service-layer unit testing with **JUnit 5 and Mockito**.

## Overview

The Expense Tracker API is designed as a backend application for recording and managing financial transactions.

It supports:

* Creating income and expense transactions
* Retrieving individual or all transactions
* Updating and deleting transactions
* Filtering transactions by category and type
* Calculating total income
* Calculating total expenses
* Calculating the current balance
* Validating incoming request data
* Interactive API documentation through Swagger/OpenAPI
* Unit testing of service-layer business logic using JUnit 5 and Mockito

The application follows a **layered architecture** to separate API handling, business logic, data access, and data representation.

---

## Tech Stack

| Technology             | Purpose                             |
| ---------------------- | ----------------------------------- |
| **Java 21**            | Core programming language           |
| **Spring Boot 3.x**    | Backend application framework       |
| **Spring Data JPA**    | Repository and database abstraction |
| **Hibernate ORM**      | Object-relational mapping           |
| **MySQL**              | Relational database                 |
| **Jakarta Validation** | Request validation                  |
| **Swagger / OpenAPI**  | API documentation and testing       |
| **Maven**              | Dependency and build management     |
| **JUnit 5**            | Unit testing                        |
| **Mockito**            | Mocking repository dependencies     |

---

## Architecture

```text
src/main/java/com/example/expense_tracker/
│
├── controller/
│   └── TransactionController.java
│
├── service/
│   └── TransactionService.java
│
├── repository/
│   └── TransactionRepository.java
│
├── dto/
│   └── TransactionDTO.java
│
└── entity/
    └── Transaction.java
```

### Layer Responsibilities

**Controller Layer**

* Exposes REST API endpoints
* Receives HTTP requests
* Validates request bodies
* Returns appropriate HTTP responses

**Service Layer**

* Contains business logic
* Processes transaction operations
* Performs income, expense, and balance calculations
* Communicates with the repository layer

**Repository Layer**

* Handles database operations
* Uses Spring Data JPA
* Provides derived query methods for category and type filtering

**DTO Layer**

* Transfers transaction data between the client and application
* Separates request data from the persistence entity

**Entity Layer**

* Represents the transaction stored in MySQL
* Uses JPA/Hibernate mapping

---

## Core Features

### Transaction Management

* Create a transaction
* Retrieve all transactions
* Retrieve a transaction by ID
* Update a transaction
* Delete a transaction

### Filtering

Transactions can be filtered by:

* Category
* Type — `Income` or `Expense`

### Financial Calculations

The service layer calculates:

```text
Total Income
Total Expenses
Balance = Total Income - Total Expenses
```

These values are calculated from the transactions stored in the database.

### Request Validation

Incoming transaction requests use **Jakarta Bean Validation** to prevent invalid data from being processed.

Validation is applied before the request reaches the service layer.

### API Documentation

The project uses **Swagger/OpenAPI** to provide interactive API documentation.

Swagger allows the available endpoints to be viewed and executed directly from the browser.

### Unit Testing

The service layer is tested using:

* **JUnit 5**
* **Mockito**
* `@Mock`
* `@InjectMocks`
* JUnit assertions
* Mockito `when()` and `verify()`

The test suite covers:

* Retrieving all transactions
* Retrieving a transaction by ID
* Handling a transaction-not-found scenario
* Filtering by category
* Filtering by type
* Calculating total income
* Calculating total expenses
* Calculating balance

**88 service-layer unit tests are implemented and passing.**

---

## REST API Endpoints

| Method   | Endpoint               | Description                     |
| -------- | ---------------------- | ------------------------------- |
| `POST`   | `/add`                 | Add a new transaction           |
| `GET`    | `/all`                 | Retrieve all transactions       |
| `GET`    | `/get/{id}`            | Retrieve transaction by ID      |
| `PUT`    | `/update/{id}`         | Update an existing transaction  |
| `DELETE` | `/delete/{id}`         | Delete a transaction            |
| `GET`    | `/category/{category}` | Filter transactions by category |
| `GET`    | `/type/{type}`         | Filter transactions by type     |
| `GET`    | `/income/total`        | Calculate total income          |
| `GET`    | `/expense/total`       | Calculate total expenses        |
| `GET`    | `/balance`             | Calculate current balance       |

**Total REST endpoints: 10**

---

## Example

If the database contains:

| Type    | Category  |  Amount |
| ------- | --------- | ------: |
| Income  | Salary    | ₹50,000 |
| Expense | Food      |  ₹5,000 |
| Expense | Transport |  ₹2,000 |

The API calculates:

```text
Total Income  = ₹50,000
Total Expense = ₹7,000
Balance       = ₹43,000
```

---

## Database

The application uses **MySQL** for persistent storage.

A transaction contains:

| Field         | Description                   |
| ------------- | ----------------------------- |
| `id`          | Unique transaction identifier |
| `amount`      | Transaction amount            |
| `type`        | Income or Expense             |
| `category`    | Transaction category          |
| `date`        | Transaction date              |
| `description` | Transaction description       |

**Spring Data JPA + Hibernate** are used to persist and retrieve transaction data.

---

## How the Request Flows

For example, when a client sends a request to:

```text
POST /add
```

the request follows this flow:

```text
Client
   ↓
TransactionController
   ↓
TransactionDTO
   ↓
TransactionService
   ↓
TransactionRepository
   ↓
Hibernate / JPA
   ↓
MySQL
```

The saved transaction then travels back through the layers and is returned to the client as an HTTP response.

This separation keeps the controller focused on HTTP handling while the service layer handles business logic and the repository handles database access.

---

## Running the Application

### Prerequisites

Make sure you have:

* Java 21
* MySQL
* Maven
* An IDE such as Eclipse or IntelliJ IDEA

### 1. Clone the repository

```bash
git clone https://github.com/AKANKSHAchavhan/expense-tracker.git
```

### 2. Navigate to the project

```bash
cd expense-tracker
```

### 3. Configure MySQL

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

### 4. Run the application

Using Maven:

```bash
mvn spring-boot:run
```

Or run the Spring Boot main application class from your IDE.

The application runs on:

```text
http://localhost:8082
```

---

## Swagger UI

Once the application is running, open:

```text
http://localhost:8082/swagger-ui/index.html
```

From Swagger UI, you can:

* View all 10 endpoints
* Inspect request/response formats
* Enter request parameters
* Execute API calls
* View HTTP responses

---

## Unit Tests

The project includes service-layer unit tests using **JUnit 5 and Mockito**.

Run the tests with:

```bash
mvn test
```

The tests mock the repository layer so that the service logic can be tested independently of the actual database.

Example testing approach:

```text
TransactionService
       ↓
TransactionRepository (Mock)
       ↓
JUnit 5 Assertions
```

This verifies the business logic without requiring actual database operations for each unit test.

---

## Project Highlights

* Built a complete backend REST API using **Spring Boot**
* Implemented CRUD operations using **Spring Data JPA**
* Integrated **MySQL** for persistent data storage
* Implemented derived repository queries for filtering
* Added financial calculation logic for income, expenses, and balance
* Added request validation using **Jakarta Validation**
* Added interactive API documentation using **Swagger/OpenAPI**
* Implemented service-layer unit tests using **JUnit 5 and Mockito**
* Followed a layered backend architecture

---

## Future Enhancements

Possible improvements for future versions include:

* Spring Security with JWT authentication
* User-specific transactions
* Date-range filtering
* Monthly and yearly financial reports
* Pagination and sorting
* Integration testing
* Global exception handling improvements
* React.js frontend

---

## Author

**Akanksha Chavhan**

**Java Developer | Java · Spring Boot · Spring Data JPA · REST APIs · MySQL**

[![GitHub](https://img.shields.io/badge/GitHub-AKANKSHAchavhan-181717?style=flat-square\&logo=github)](https://github.com/AKANKSHAchavhan)

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0077B5?style=flat-square\&logo=linkedin)](https://www.linkedin.com/in/akanksha-chavhan-5600992a/)

---

If you find this project useful, feel free to ⭐ the repository.
