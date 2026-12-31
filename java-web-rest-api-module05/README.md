# User Management REST API — Module 05

A Spring Boot REST API demonstrating HTTP routing, MVC layering, JSON processing, JPA/Hibernate persistence, validation, and centralized exception handling.

## Requirements
- Java 17+
- Maven 3.8+
- Postman (for API testing)

## Run
```bash
mvn spring-boot:run
```
The API runs at `http://localhost:8080`. H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:userdb`, username `sa`, blank password).

## Endpoints

| Method | URL | Purpose |
|---|---|---|
| GET | `/api/users` | List users |
| GET | `/api/users/{id}` | Get one user |
| POST | `/api/users` | Create a user |
| PUT | `/api/users/{id}` | Update a user |
| DELETE | `/api/users/{id}` | Delete a user |

### Sample POST/PUT JSON
```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com"
}
```

## Expected status codes
- `200 OK`: successful GET or PUT
- `201 Created`: successful POST
- `204 No Content`: successful DELETE
- `400 Bad Request`: invalid name or email
- `404 Not Found`: requested user does not exist
- `409 Conflict`: duplicate email

## Postman test sequence
1. POST `/api/users` with the sample JSON.
2. GET `/api/users` and verify the created user.
3. GET `/api/users/1` (use the ID returned by POST).
4. PUT `/api/users/1` with changed name/email.
5. DELETE `/api/users/1`.
6. GET `/api/users/1` and verify the 404 response.

## Architecture
`UserController` handles HTTP requests → `UserService` contains application logic → `UserRepository` uses Spring Data JPA → H2 database stores records. `ApiExceptionHandler` formats validation and application errors.

## GitHub upload
Create a public repository named `java-user-management-rest-api`, then upload/push this project folder. Do not commit credentials or private information.
