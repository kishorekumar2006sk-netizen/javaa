# Learning Notes — Java Web & REST API Development

## 1. HTTP routing and REST
HTTP is the communication protocol used by clients and servers. A REST API exposes resources through URLs and uses HTTP methods to describe operations:
- GET retrieves resources.
- POST creates a resource.
- PUT updates a resource.
- DELETE removes a resource.

The project uses `/api/users` as its resource route. JSON is used for request and response data, and HTTP status codes communicate the result.

## 2. Spring Boot MVC architecture
Spring MVC separates responsibilities:
- **Controller:** receives HTTP requests, maps routes, validates input, and returns responses.
- **Service:** contains business/application logic.
- **Repository:** performs database operations.
- **Model/Entity:** represents the data stored in the database.

This separation improves readability, testing, and maintenance.

## 3. JPA and Hibernate
Jakarta Persistence (JPA) defines an object-relational mapping standard. Hibernate is the JPA implementation used by Spring Boot in this project. The `User` class is marked with `@Entity`; `@Id` and `@GeneratedValue` define its primary key. `JpaRepository` supplies common CRUD operations without manually writing SQL.

## 4. Validation and error handling
Bean Validation annotations such as `@NotBlank`, `@Email`, and `@Size` check incoming data. `@Valid` activates validation for request bodies. `@RestControllerAdvice` centralizes exception handling and returns consistent JSON error information. The API uses 400 for invalid input, 404 for missing users, and 409 for duplicate email values.

## 5. Tools used
- **Java 17:** programming language and runtime.
- **Spring Boot:** application setup and REST framework.
- **Spring Web:** REST controllers and HTTP routing.
- **Spring Data JPA:** repository abstraction and persistence.
- **Hibernate:** ORM implementation.
- **H2:** lightweight in-memory database for development/testing.
- **Maven:** dependency management and build automation.
- **Postman:** manual endpoint testing.

## 6. Workflow
1. Define the user resource and fields.
2. Create the JPA entity and repository.
3. Implement service-layer CRUD operations.
4. Map HTTP routes in the controller.
5. Add validation and centralized error handling.
6. Run the application and test each endpoint with Postman.
7. Document the project and publish the source repository.

## 7. Practical application
The API can serve as the backend for a small user-registration or administration application. A frontend can call the endpoints to create, view, edit, and delete user records. This demo uses an in-memory H2 database, so records reset when the application restarts; a production system should use a persistent database and add authentication, authorization, logging, and stronger operational configuration.

## 8. Conclusion
This module demonstrates how a Java application can expose REST endpoints using Spring Boot, organize code using MVC layers, persist entities through JPA/Hibernate, validate JSON input, and return meaningful error responses. Postman can verify the CRUD workflow.
