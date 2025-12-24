# Microservices Spring Boot Project

## Overview
This repository contains a microservices project built with Spring Boot. The initial setup includes an `accounts` microservice, which manages customer accounts and related information.

## Project Structure

The project is organized as a multi-module Maven project, although currently, only the `accounts` service module is present.

### `accounts` Service

This directory contains the source code and resources for the `accounts` microservice.

-   **`.mvn/`**: Maven wrapper files.
-   **`src/main/java/com/galich/accounts/`**:
    -   `AccountsApplication.java`: The main Spring Boot application class.
    -   `constants/`: Contains constants used within the service.
        -   `AccountsConstants.java`
    -   `controller/`: REST controllers for handling incoming HTTP requests.
        -   `AccountsController.java`
    -   `dto/`: Data Transfer Objects for request and response bodies.
        -   `AccountDetailsDto.java`
        -   `AccountDto.java`
        -   `CustomerDto.java`
        -   `ErrorResponseDto.java`
        -   `ResponseDto.java`
    -   `entity/`: JPA entities representing the database schema.
        -   `Account.java`
        -   `BaseEntity.java`
        -   `Customer.java`
    -   `exceptions/`: Custom exception classes and a global exception handler.
        -   `CustomerAlreadyExistsException.java`
        -   `GlobalExceptionHandler.java`
        -   `ResourceNotFoundException.java`
    -   `mappers/`: Classes responsible for mapping DTOs to entities and vice-versa.
        -   `AccountsMapper.java`
        -   `CustomerMapper.java`
    -   `repository/`: Spring Data JPA repositories for database interaction.
        -   `AccountsRepository.java`
        -   `CustomerRepository.java`
    -   `services/`: Service interfaces and their implementations containing business logic.
        -   `IAccountService.java`
        -   `impl/AccountsServiceImpl.java`
-   **`src/main/resources/`**:
    -   `application.yaml`: Application configuration properties.
    -   `schema.sql`: SQL script for database schema initialization.
-   **`src/test/java/com/galich/accounts/`**:
    -   `AccountsApplicationTests.java`: Spring Boot test class.
-   **`pom.xml`**: Maven Project Object Model file, defining dependencies, build process, and project metadata for the `accounts` service.
-   **`mvnw`, `mvnw.cmd`**: Maven wrapper scripts.

This structure is typical for a Spring Boot application, separating concerns into distinct packages for better organization and maintainability.

## API Endpoints

The `accounts` microservice exposes the following RESTful endpoints:

### Create Account
- **POST** `/api/create`
  - Creates a new customer and a corresponding bank account.
  - **Request Body**: `CustomerDto`
  - **Success Response**: `201 CREATED` with a standard success `ResponseDto`.
  - **Error Response**: `400 BAD REQUEST` if the customer already exists.

### Fetch Account Details
- **GET** `/api/fetch`
  - Fetches account details for a given mobile number.
  - **Request Parameter**: `mobileNumber`
  - **Success Response**: `200 OK` with an `AccountDetailsDto`.
  - **Error Response**: `400 BAD REQUEST` if the customer is not found.

### Update Account Details
- **PUT** `/api/update`
  - Updates the details of an existing account.
  - **Request Body**: `AccountDetailsDto`
  - **Success Response**: `200 OK` with a standard success `ResponseDto`.
  - **Error Response**: `400 BAD REQUEST` if the account is not found or validation fails.

### Delete Account
- **DELETE** `/api/delete`
  - Deletes a customer and their associated account.
  - **Request Parameter**: `mobileNumber`
  - **Success Response**: `200 OK` with a standard success `ResponseDto`.
  - **Error Response**: `417 EXPECTATION_FAILED` if the deletion fails.

## Recent Changes

### CRUD Operations
- Implemented full CRUD (Create, Read, Update, Delete) functionality for bank accounts.
- Added `/api/update` (PUT) and `/api/delete` (DELETE) endpoints.

### Input Validation
- Added robust input validation for all API endpoints using `jakarta.validation` annotations.
- This ensures data integrity and provides clear error messages for invalid requests.

### Enhanced Exception Handling
- The `GlobalExceptionHandler` has been improved to handle `MethodArgumentNotValidException` and `ConstraintViolationException`.
- This provides more specific and helpful error responses.

### Auditing
- Enabled JPA Auditing to automatically track `createdAt`, `createdBy`, `updatedAt`, and `updatedBy` for all entities.
- An `AuditAwareImpl` component provides the auditor's name ("ACCOUNTS_MS").