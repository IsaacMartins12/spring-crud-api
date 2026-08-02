# Spring CRUD API

A RESTful CRUD API built with **Spring Boot**, following a layered architecture and implementing **JWT-based authentication** with **Spring Security**.

This project was developed to practice backend development concepts commonly used in enterprise Java applications, including authentication, persistence, REST APIs, and clean architecture.

---

## 🚀 Features

- User CRUD operations
- JWT Authentication
- Spring Security integration
- Password encryption with BCrypt
- PostgreSQL database
- Layered architecture
- Global exception handling
- RESTful API design
- Maven dependency management

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT (JSON Web Token)
- Maven

---

## 📁 Project Structure

```
src/main/java
├── controller
├── exceptions
├── model
├── repository
├── security
└── service
```

### Architecture

The project follows the classic layered architecture:

- **Controller** → Handles HTTP requests.
- **Service** → Business rules.
- **Repository** → Data access layer.
- **Model** → Domain entities.
- **Security** → JWT authentication and authorization.
- **Exceptions** → Centralized exception handling.

---

## 🔐 Authentication

Authentication is implemented using **JWT (JSON Web Tokens)**.

### Register

```
POST /auth/register
```

### Login

```
POST /auth/login
```

After a successful login, the API returns a JWT token that must be sent in the Authorization header.

```
Authorization: Bearer <token>
```

---

## 📌 Example Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Authenticate user |
| GET | `/users` | List users |
| GET | `/users/{id}` | Get user by ID |
| POST | `/users` | Create user |
| PUT | `/users/{id}` | Update user |
| DELETE | `/users/{id}` | Delete user |

---

## ⚙️ Running the Project

Clone the repository

```bash
git clone https://github.com/yourusername/spring-crud-api.git
```

Navigate to the project

```bash
cd spring-crud-api
```

Configure your PostgreSQL database inside:

```
src/main/resources/application.properties
```

Run the application

```bash
mvn spring-boot:run
```

---

## 📚 What I Practiced

- Spring Boot fundamentals
- REST API development
- Dependency Injection
- Spring Security
- JWT Authentication
- Password hashing with BCrypt
- Repository pattern
- Layered Architecture
- Exception handling
- PostgreSQL integration

---

## 📄 License

This project was created for educational purposes and portfolio demonstration.
