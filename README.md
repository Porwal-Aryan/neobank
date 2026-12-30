# NeoBank Backend

A Spring Boot-based backend for a digital banking application, built to explore backend development, REST API design, database integration, and secure authentication.

## Overview

NeoBank is a backend development project focused on building the foundational services of a digital banking application.

The project follows a layered architecture, separating HTTP request handling, business logic, and database operations. It currently includes user registration and login, password encryption, JWT-based authentication, and stateless security using Spring Security.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend framework |
| Spring Security | Application security |
| Spring Data JPA | Data persistence |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Build and dependency management |
| JJWT | JWT generation and validation |
| Lombok | Boilerplate reduction |
| Postman | API testing |
| Git | Version control |

## Implemented Features

### 1. User Management
- User registration and login APIs.
- Email and phone number uniqueness validation.
- Password hashing using BCrypt.
- Custom request and response DTOs.

### 2. JWT Authentication
- JWT access-token generation during login.
- User ID stored as the token subject.
- Token signature and expiration validation.
- User identity extraction from JWT claims.

### 3. Spring Security
- Custom JWT authentication filter.
- Stateless session management.
- Security filter chain configuration.
- Public authentication endpoints.
- Authentication requirements for protected endpoints.
- Authentication failure handling.

### 4. Database Integration
- PostgreSQL database integration.
- JPA/Hibernate entity mapping.
- User and Payment entities.
- Spring Data JPA repositories.

### 5. Exception Handling
- Centralized exception handling using `@RestControllerAdvice`.
- Custom exceptions for duplicate users, missing users, and invalid credentials.

## Architecture

The application follows a layered architecture:

```text
                 Client / Postman
                        |
                        v
                   Controller
                        |
                        v
                    Service
                        |
                        v
                   Repository
                        |
                        v
                    PostgreSQL
```

**Layer responsibilities:**

- **Controller:** Handles incoming HTTP requests and API responses.
- **Service:** Contains application and business logic.
- **Repository:** Handles database access through Spring Data JPA.
- **Entity:** Represents the application's database models.
- **DTO:** Defines the structure of incoming requests and outgoing responses.
- **Security:** Handles JWT authentication and Spring Security configuration.

### Authentication Flow

```text
              Client Login
                   |
                   v
             AuthController
                   |
                   v
              AuthService
                   |
                   v
          Verify User Credentials
                   |
                   v
              JwtService
                   |
                   v
          Generate Signed JWT
                   |
                   v
           Return Access Token
```

Subsequent authenticated requests:

```text
           Client Request
                 |
                 v
       Authorization: Bearer JWT
                 |
                 v
       Spring Security Filter Chain
                 |
                 v
       JwtAuthenticationFilter
                 |
                 v
          Validate JWT
                 |
                 v
       Create Authentication
                 |
                 v
          SecurityContext
                 |
                 v
          Protected Endpoint
```

## Project Structure

```text
neobank/
├── src/
│   ├── main/
│   │   ├── java/com/aryan/neobank/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   │   ├── request/
│   │   │   │   └── response/
│   │   │   ├── entity/
│   │   │   ├── enums/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   ├── service/
│   │   │   └── NeobankApplication.java
│   │   └── resources/
│   │       └── application.yaml
│   └── test/
└── pom.xml
```

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 21
- Maven (or use the included Maven Wrapper)
- PostgreSQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/neobank-backend.git
cd neobank-backend
```

### 2. Create the PostgreSQL database

Create a database named:

```sql
CREATE DATABASE neobank;
```

### 3. Configure environment variables

The application uses externalized configuration to keep sensitive credentials out of the source code.

Configure the following environment variables:

```text
DB_USERNAME=your_postgres_username
DB_PASSWORD=your_postgres_password
JWT_SECRET=your_base64_encoded_jwt_secret
```

The JWT secret must meet the signing algorithm's key-length requirements.

### 4. Run the application

Using Maven:

```bash
mvn spring-boot:run
```

Or using the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application will start on the default Spring Boot port unless configured otherwise.

## API Overview

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate a user and generate a JWT access token |
| GET | `/health` | Check application health and verify that NeoBank is running |
| POST | `/payments` | Create a payment record with sender, receiver, and amount details |

Authenticated endpoints require a JWT in the Authorization header:

```http
Authorization: Bearer <access_token>
```

Use Postman to test the implemented APIs.

## Security Considerations

- Passwords are hashed using BCrypt rather than stored in plaintext.
- JWTs are signed and validated before establishing request authentication.
- JWT expiration is configured through application properties.
- Authentication uses a stateless Spring Security configuration.
- Database credentials and JWT signing secrets are supplied through environment variables.

## Future Enhancements

The following functionality is planned for future development:

- Role-based authorization using USER and ADMIN roles.
- Refresh-token implementation and token lifecycle management.
- Bank account creation and account management.
- Account balance management.
- Payment processing and fund transfers.
- Transaction history with pagination and filtering.
- Transaction consistency using `@Transactional`.
- Improved validation and automated integration testing.
- API documentation using Swagger/OpenAPI.
- Docker-based application deployment.
- AWS deployment and monitoring.

## Project Status

The initial backend foundation, user authentication, JWT implementation, exception handling and stateless Spring Security configuration have been implemented.

Account management, complete payment processing, and additional production-oriented features remain under development.
