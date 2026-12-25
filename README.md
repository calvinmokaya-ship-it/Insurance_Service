
# Insurance Service

A Spring Boot REST API for an insurance management system. The project provides authentication, user management, role-based permissions, and database-backed functionality.

## Technology Stack

- Java 21
- Spring Boot 3
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT Authentication
- Maven
- Flyway Database Migrations
- JUnit 5

## Key Features

- User registration and authentication
- JWT-based authentication
- Password encryption
- Password reset functionality
- Token validation and invalidation
- Role-based access control
- Permission management
- Email service integration
- Database versioning using Flyway

## Project Structure

```text
Insurance_Service/
├── src/
│   ├── main/
│   │   ├── java/com/insurance_service/
│   │   │   ├── Controller/
│   │   │   ├── DTO/
│   │   │   ├── ENUM/
│   │   │   ├── Entity/
│   │   │   ├── Repository/
│   │   │   ├── Security/
│   │   │   └── Service/
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/migration/
│   └── test/
├── pom.xml
└── README.md
```

## Prerequisites

Ensure you have installed:

- JDK 21
- PostgreSQL
- Maven (or use the included Maven Wrapper)
- Git

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/calvinmokaya-ship-it/Insurance_Service.git
```

### 2. Navigate into the project

```bash
cd Insurance_Service
```

### 3. Configure the database

Create a PostgreSQL database and update your `application.properties` file with your database connection details.

Do not commit database passwords, JWT secrets, or other sensitive credentials.

### 4. Run the application

Using Maven Wrapper:

Windows:

```bash
mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Alternatively:

```bash
mvn spring-boot:run
```

### 5. Run tests

Windows:

```bash
mvnw.cmd test
```

Linux/macOS:

```bash
./mvnw test
```

## Database Migrations

Flyway manages database schema changes.

Migration scripts are located in:

```text
src/main/resources/db/migration/
```

Migrations are executed automatically when the application starts, subject to the Flyway configuration.

## API Documentation

API endpoints are exposed through REST controllers.

Swagger/OpenAPI documentation can be enabled if the corresponding dependency and configuration are available.

## Contributing

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Submit a pull request.

## License

This project is currently not distributed under a specified open-source license.
