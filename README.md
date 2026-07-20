# Student Management System

A small, clean Spring Boot REST API for managing students (CRUD) backed by PostgreSQL.
It is intentionally simple and demonstrates the classic layered design
(**Controller → Service → Repository**) and the **SOLID** principles without over-engineering.

## Tech stack

- Java 17, Spring Boot 3.5.3
- Spring Web, Spring Data JPA, Bean Validation
- PostgreSQL (runtime), H2 (tests only)
- Maven (via the included `mvnw` wrapper)

## Project structure

```
com.example.studentmanagement
├── controller   # StudentController  – HTTP layer only
├── service      # StudentService (interface) + impl/StudentServiceImpl – business logic
├── repository   # StudentRepository – Spring Data JPA (Repository pattern)
├── model        # Student – JPA entity
├── dto          # StudentRequest / StudentResponse – API contract, separate from entity
└── exception    # StudentNotFoundException + GlobalExceptionHandler
```

## How SOLID & the patterns are applied

- **S – Single Responsibility:** each layer has one job — controller handles HTTP,
  service holds business logic, repository handles persistence, entity holds state,
  DTOs shape the API.
- **O – Open/Closed:** new behaviour is added by new implementations / new
  `@ExceptionHandler` methods rather than editing existing classes.
- **L – Liskov Substitution:** `StudentServiceImpl` fully honours the
  `StudentService` contract and can substitute it anywhere.
- **I – Interface Segregation:** `StudentService` is a small, focused contract of
  only the CRUD use cases callers need.
- **D – Dependency Inversion:** controller depends on the `StudentService`
  abstraction and the service depends on the `StudentRepository` abstraction,
  wired via constructor injection — which also makes them easy to unit-test.
- **Patterns:** Repository (`StudentRepository`), Service (`StudentService`),
  Controller (`StudentController`), plus DTO mapping to decouple API from entity.

## Setup & run

1. Start PostgreSQL and create the database (schema tables are auto-created on first run):

   ```sql
   CREATE DATABASE student_db;
   ```

2. Configure the connection (defaults shown; override via environment variables):

   | Variable      | Default                                    |
   |---------------|--------------------------------------------|
   | `DB_URL`      | `jdbc:postgresql://localhost:5432/student_db` |
   | `DB_USERNAME` | `postgres`                                  |
   | `DB_PASSWORD` | `postgres`                                  |

3. Run the app:

   ```bash
   ./mvnw spring-boot:run
   ```

   The API starts on `http://localhost:8080`.

## API

| Method | Endpoint             | Description        |
|--------|----------------------|--------------------|
| POST   | `/api/students`      | Create a student   |
| GET    | `/api/students`      | List all students  |
| GET    | `/api/students/{id}` | Get one by id      |
| PUT    | `/api/students/{id}` | Update a student   |
| DELETE | `/api/students/{id}` | Delete a student   |

### Example

```bash
# Create
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Ada","lastName":"Lovelace","email":"ada@example.com","age":28}'

# List
curl http://localhost:8080/api/students
```

## Tests

```bash
./mvnw test
```

Tests run against an in-memory H2 database, so no PostgreSQL is needed to build/verify.
