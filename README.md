# 💰 Expense Tracker Application

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?style=flat-square&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=flat-square&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=flat-square&logo=apachemaven)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=flat-square&logo=swagger)
![REST API](https://img.shields.io/badge/REST-API-blue?style=flat-square)

A Spring Boot REST API for tracking personal income and expenses — with real financial calculations, data validation, and interactive API documentation.

---

## 📌 Overview

This project goes beyond basic CRUD — it implements real business logic for personal finance tracking using **Java 21**, **Spring Boot**, **Spring Data JPA**, and **MySQL**. It calculates live balances, filters transactions by category and type, and enforces strict data validation on every request.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core language |
| Spring Boot | Application framework |
| Spring Data JPA | Data access abstraction |
| Hibernate ORM | ORM & database mapping |
| MySQL | Relational database |
| Jakarta Validation | Request data integrity |
| Swagger / OpenAPI | Interactive API documentation |
| Maven | Build & dependency management |
| Postman | API testing |

---

## 🏗️ Project Architecture

```
src/main/java/com/example/expense_tracker/
│
├── controller/        → Handles HTTP requests and API responses
├── service/            → Business logic (interfaces)
├── serviceImpl/        → Business logic implementation
├── repository/         → Database operations using Spring Data JPA
├── dto/                → Data Transfer Objects (request/response)
├── entity/             → JPA entities mapped to database tables
└── exception/          → Global exception handling
```

---

## 🚀 Features

### 💸 Transaction Management
- ✅ Add a new transaction
- ✅ Retrieve all transactions
- ✅ Retrieve a transaction by ID
- ✅ Update an existing transaction
- ✅ Delete a transaction

### 📊 Filtering & Aggregation
- ✅ Filter transactions by category
- ✅ Filter transactions by type (Income / Expense)
- ✅ Calculate total income
- ✅ Calculate total expenses
- ✅ Real-time balance calculation (Total Income − Total Expense)

### 🛡️ Validation & Documentation
- ✅ Jakarta Validation on all incoming requests (`@NotBlank`, `@Positive`)
- ✅ Clean, field-level error messages on validation failure
- ✅ Global exception handling
- ✅ Swagger UI / OpenAPI for interactive, browser-based API testing

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/add` | Add a new transaction |
| `GET` | `/all` | Get all transactions |
| `GET` | `/{id}` | Get transaction by ID |
| `PUT` | `/update/{id}` | Update a transaction |
| `DELETE` | `/delete/{id}` | Delete a transaction |
| `GET` | `/category/{category}` | Get transactions by category |
| `GET` | `/type/{type}` | Get transactions by type |
| `GET` | `/income/total` | Get total income |
| `GET` | `/expense/total` | Get total expenses |
| `GET` | `/balance` | Get current balance |

---

## ⚙️ How to Run

### Prerequisites
- Java 21 installed
- MySQL running locally
- Maven installed

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/AKANKSHAchavhan/expense-tracker.git

# 2. Navigate into the project
cd expense-tracker

# 3. Configure MySQL in application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

# 4. Build and run
mvn spring-boot:run
```

> API will be available at `http://localhost:8082`
> Swagger UI: `http://localhost:8082/swagger-ui.html`

Test all endpoints using **Postman**, **Swagger UI**, or any REST client.

---

## 🔮 Planned Enhancements

- [ ] Spring Security — JWT-based authentication & authorisation
- [ ] Unit testing (JUnit 5 + Mockito)
- [ ] Integration testing
- [ ] Date range filtering for transactions
- [ ] Monthly/yearly expense reports

---

## 👩‍💻 Author

**Akanksha Chavhan**
Java Full Stack Developer | Spring Boot · React · REST APIs

[![GitHub](https://img.shields.io/badge/GitHub-AKANKSHAchavhan-181717?style=flat-square&logo=github)](https://github.com/AKANKSHAchavhan)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0077B5?style=flat-square&logo=linkedin)](https://www.linkedin.com/in/akanksha-chavhan-5600992a7/)

---

> ⭐ If you found this project useful, consider giving it a star!
