# Spring Boot Filter Demo

A simple Spring Boot project for learning how servlet filters process HTTP requests before and after they reach a controller.

## Concepts demonstrated

- Filter chaining with `FilterChain`
- Request logging
- Token-based authentication
- Unique request tracing with `X-Request-ID`
- API execution-time tracking
- Custom filter responses
- Controller, service, and repository layers
- In-memory student storage using `HashMap`

## Request flow

```text
Client
  -> LoggingFilter
  -> AuthenticationFilter
  -> StudentController
  -> StudentService
  -> StudentRepository
  -> HashMap
  -> Response
```

`LoggingFilter` records the request method, URI, response status, request ID, and execution time. `AuthenticationFilter` checks the `token` request header. A request continues only when the token is `12345`.

## Requirements

- Java 21 or later
- Maven, or the included Maven Wrapper

## Run the application

From the project directory, run:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

Alternatively, run `FilterDemoApplication` directly from IntelliJ IDEA.

## API endpoints

All endpoints require this header:

```text
token: 12345
```

### Create a student

```text
POST http://localhost:8080/api/students
```

Headers:

```text
Content-Type: application/json
token: 12345
```

Request body:

```json
{
  "id": 1,
  "name": "Kaif",
  "email": "kaif@example.com"
}
```

### Get a student by ID

```text
GET http://localhost:8080/api/students/1
```

### Get all students

```text
GET http://localhost:8080/api/students
```

## Authentication behavior

If the token is missing or incorrect, `AuthenticationFilter` stops the request and returns:

```text
401 Unauthorized
```

The controller is not called in this case. When the token is valid, the filter calls `filterChain.doFilter(...)`, allowing the request to continue.

## Repository behavior

`StudentRepository` stores students in an in-memory `HashMap` keyed by student ID. The available operations are:

- `save(Student student)`
- `findById(Long id)`
- `findAll()`

Because the data is stored only in memory, all students are lost when the application restarts.

## Project structure

```text
src/main/java/com/example/filterDemo
├── FilterDemoApplication.java
├── controller/StudentController.java
├── dto/Student.java
├── filter/AuthenticationFilter.java
├── filter/LoggingFilter.java
├── repository/StudentRepository.java
└── service/StudentService.java
```

## Learning guide

The project includes `Filter_Revision_Guide.docx`, which provides a detailed revision guide for the filter concepts demonstrated here.
