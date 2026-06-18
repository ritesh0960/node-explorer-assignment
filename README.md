# Graph Node Management System

## Overview

This project is a **Graph Node Management System** built using **Spring Boot** and **Maven**. It provides APIs to manage and retrieve graph nodes, their relationships, and associated transactions. The system handles various exceptions and ensures data integrity.

---

## Features

- Retrieve graph nodes by ID with configurable depth.
- Build parent chains and hierarchical trees for nodes.
- Handle cycles in the graph structure.
- Custom exception handling for:
    - Node not found.
    - Cycles detected in the graph.
    - Invalid depth values.

---

## Technologies Used

- **Java**
- **Spring Boot**
- **Maven**
- **Lombok**

---

## Project Structure

### Key Packages

1. **`com.iacuity.transaction.controller`**
    - Contains REST controllers for handling API requests.
    - Example: `GraphController` for managing graph nodes.

2. **`com.iacuity.transaction.service`**
    - Contains business logic for graph node operations.
    - Example: `GraphService` for retrieving nodes and building trees.

3. **`com.iacuity.transaction.exceptions`**
    - Contains custom exception classes and a global exception handler.
    - Example: `NodeNotFoundException`, `CycleDetectedException`.

4. **`com.iacuity.transaction.dtos`**
    - Contains Data Transfer Objects (DTOs) for API responses.
    - Example: `GraphNodeResponse`, `ChildrenTreeDto`.

5. **`com.iacuity.transaction.entity`**
    - Contains entity classes representing graph nodes and transactions.

6. **`com.iacuity.transaction.store`**
    - Contains in-memory data storage for graph nodes and relationships.

---

## API Endpoints

### Base URL: `/api/graph/nodes`

1. **GET `/api/graph/nodes/{id}`**
    - Retrieves a graph node by ID.
    - **Query Parameters**:
        - `maxDepth` (default: 1): Maximum depth for retrieving child nodes.
    - **Responses**:
        - `200 OK`: Node retrieved successfully.
        - `404 Not Found`: Node does not exist.
        - `400 Bad Request`: Invalid depth or cycle detected.

---

## Exception Handling

Custom exceptions are handled globally using `GlobalExceptionHandler`. The following exceptions are supported:

- **`NodeNotFoundException`**: Thrown when a node is not found.
- **`CycleDetectedException`**: Thrown when a cycle is detected in the graph.
- **`InvalidDepthException`**: Thrown when the depth is invalid (e.g., non-positive).

---

## How to Run

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd <project-directory>
   
2. Ensure you have Java and Maven installed on your system.
      `Java17` `springBoot 4.x.x` and `Maven 3.8+` are recommended.

3. Build the project:
   ```bash
   mvn clean install
   
4. Run the application:
    ```bash
    mvn spring-boot:run
5. Access the API endpoints using a tool like Postman or curl.
   `http://localhost:9090`
6. `Note: Refer DESIGN.md for detailed API specifications and response formats.`