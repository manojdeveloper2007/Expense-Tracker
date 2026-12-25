# 💰 Expense Tracker API

A RESTful backend application built using Spring Boot, Spring Data JPA
and PostgreSQL to manage users, expenses, categories and spending
summaries.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)

## 📌 Features

- User management
- Expense CRUD operations
- Category management
- Expense filtering by date
- User-wise expense tracking
- Total expense calculation
- Entity relationships using JPA
- Request validation
- Global exception handling
- Pagination and sorting
- Swagger API documentation

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Dependency and build management |
| Lombok | Reduce boilerplate code |
| Swagger | API documentation |
| Postman | API testing |

## 🏗️ System Architecture

```mermaid
flowchart TD
    A[Postman / Swagger] --> B[REST Controller]
    B --> C[Service Layer]
    C --> D[Repository Layer]
    D --> E[PostgreSQL Database]
```

## 🗄️ Database Design

```mermaid
erDiagram
    USER ||--o{ EXPENSE : records
    CATEGORY ||--o{ EXPENSE : classifies

    USER {
        bigint id PK
        string name
        string email
    }

    CATEGORY {
        bigint id PK
        string name
    }

    EXPENSE {
        bigint id PK
        decimal amount
        string description
        date created_at
        bigint user_id FK
        bigint category_id FK
    }
```

## 🔌 REST API Endpoints

### User APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/users | Create user |
| GET | /api/users | Get all users |
| GET | /api/users/{id} | Get user by ID |
| PUT | /api/users/{id} | Update user |
| DELETE | /api/users/{id} | Delete user |

### Expense APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/expenses | Add expense |
| GET | /api/expenses | Get all expenses |
| GET | /api/expenses/{id} | Get expense by ID |
| PUT | /api/expenses/{id} | Update expense |
| DELETE | /api/expenses/{id} | Delete expense |

## 📂 Project Structure

```text
src/main/java/com/expense/tracker/
├── controller/
├── service/
├── repository/
├── model/
├── dto/
├── exception/
└── ExpenseTrackerApplication.java
```

## 🚀 Getting Started

### Prerequisites

- Java 21
- PostgreSQL
- Maven (or Maven Wrapper)

### Database Configuration

Create a PostgreSQL database and configure
`application.properties` with your local credentials.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/expense_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

### Run the Application

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

## 🔮 Future Improvements

- Spring Security
- JWT authentication
- AI-powered spending analysis
- Monthly expense reports
- React frontend integration