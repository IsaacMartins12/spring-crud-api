# Spring CRUD API

[![CI](https://github.com/IsaacMartins12/spring-crud-api/actions/workflows/ci.yml/badge.svg)](https://github.com/IsaacMartins12/spring-crud-api/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

A RESTful CRUD API built with **Spring Boot 3**, following a layered architecture with **JWT authentication** via **Spring Security**, **BCrypt** password hashing, and **PostgreSQL** persistence.

---

## Features

- Product CRUD endpoints (`/api/produtos`) protected by JWT authentication
- User registration and login (`/auth/register`, `/auth/login`) with BCrypt password hashing
- Stateless Spring Security filter chain (`JwtAuthFilter`)
- Global exception handling (`GlobalExceptionHandler`)
- Environment-based database configuration (`application.properties` + `.env.example` + Docker Compose)
- Unit tests with JUnit 5 & Mockito + GitHub Actions CI

---

## Tech Stack

- **Java 17** & **Spring Boot 3.4**
- **Spring Security** & **JJWT (JWT)**
- **Spring Data JPA** & **PostgreSQL 16**
- **JUnit 5** & **Mockito**
- **Maven** & **Docker Compose**

---

## Project Structure

```text
src/
├── main/
│   ├── java/com/example/userapi/
│   │   ├── controller/     # AuthController, ProdutoController
│   │   ├── exceptions/     # GlobalExceptionHandler, RecursoNaoEncontradoException
│   │   ├── model/          # Produto, Usuario
│   │   ├── repository/     # ProdutoRepository, UsuarioRepository
│   │   ├── security/       # JwtAuthFilter, JwtUtil, SecurityConfig
│   │   └── service/        # ProdutoService, UsuarioService, UsuarioDetailsService
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/userapi/
        ├── security/       # JwtUtilTest
        └── service/        # ProdutoServiceTest, UsuarioServiceTest
```

---

## API Endpoints

### Authentication (Public)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/auth/register` | Register a new user (`{"username": "...", "password": "..."}`) |
| `POST` | `/auth/login` | Authenticate user and return `{"token": "<jwt>"}` |

### Products (Requires `Authorization: Bearer <token>`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/produtos` | List all products |
| `GET` | `/api/produtos/{id}` | Get product by ID |
| `POST` | `/api/produtos` | Create product (`{"nome": "...", "preco": 99.90}`) |
| `DELETE` | `/api/produtos/{id}` | Delete product by ID |

---

## Running Locally

### Prerequisites
- Java 17+
- Docker & Docker Compose (for PostgreSQL)

### Setup

```bash
# 1. Clone the repository
git clone https://github.com/IsaacMartins12/spring-crud-api.git
cd spring-crud-api

# 2. Configure environment variables (optional — defaults match docker-compose.yml)
cp .env.example .env

# 3. Start PostgreSQL
docker compose up -d

# 4. Run the application
./mvnw spring-boot:run
```

### Running Tests

```bash
./mvnw test
```

---

## License

Licensed under the [MIT License](LICENSE).
