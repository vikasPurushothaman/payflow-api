# PayFlow API

PayFlow API is a RESTful backend service for a fintech application built using Java and Spring Boot. It provides core functionalities for managing user accounts and processing financial transactions.

## 🚀 Technologies Used
- **Java 17**
- **Spring Boot 4.0.6** (Web, Data JPA, Validation)
- **Database:** MySQL (Production/Local), H2 (In-memory/Testing)
- **Build Tool:** Maven

## 📂 Project Architecture
The project follows a standard layered architecture:
- **Controllers (`com.payflow.payflow_api.controller`)**: Exposes REST endpoints to clients.
- **Services (`com.payflow.payflow_api.service`)**: Contains the core business logic.
- **Repositories (`com.payflow.payflow_api.repository`)**: Interfaces for database operations using Spring Data JPA.
- **Entities (`com.payflow.payflow_api.entity`)**: JPA entity classes representing database tables.
- **DTOs (`com.payflow.payflow_api.DTO`, `dto`)**: Data Transfer Objects used for request/response payloads.
- **Exceptions (`com.payflow.payflow_api.exception`)**: Custom exception classes for structured error handling.

## 💾 Database Schema

### `User`
Manages user account details and balance.
- `id` (Long, Primary Key)
- `name` (String, Not Blank)
- `upi_id` (String, Unique, Not Blank)
- `balance` (Double)
- `phone_number` (String, Not Null)

### `Transaction`
Records money transfers between users.
- `transcation_id` (Long, Primary Key)
- `sender_upi_id` (String, Not Empty)
- `receiver_upi_id` (String, Not Empty)
- `amount` (Double, Positive value)
- `note` (String, Optional)

## 📡 API Endpoints

### User Endpoints
| HTTP Method | Endpoint | Description |
| ----------- | -------- | ----------- |
| `POST` | `/users` | Create a new user account |
| `GET` | `/users` | Fetch a list of all users |
| `GET` | `/users/{id}` | Fetch a specific user by their ID |

### Transaction Endpoints
| HTTP Method | Endpoint | Description |
| ----------- | -------- | ----------- |
| `POST` | `/transactions` | Initiate a new transaction between users |
| `GET` | `/transactions` | Fetch a paginated list of all transactions |
*(Note: `GET /transactions` supports pagination and sorting via query parameters: `pageSize`, `pageNumber`, `sortDir`)*

## ⚙️ Configuration
The application is configured via `src/main/resources/application.properties`. By default, it attempts to connect to a local MySQL instance:
- **Port:** `8000`
- **Database URL:** `jdbc:mysql://localhost:3306/payflow?createDatabaseIfNotExist=true`
- **Username:** `root`
- **Password:** `root123`
- **JPA DDL Auto:** `update` (Automatically updates database schema based on entities)

## 🏃 Getting Started
1. Ensure you have **Java 17** and **MySQL** installed.
2. Start your local MySQL server.
3. Build the project using Maven:
   ```bash
   ./mvnw clean install
   ```
4. Run the Spring Boot application:
   ```bash
   ./mvnw spring-boot:run
   ```
The application will start on `http://localhost:8000`.

---
*Note: Refer to `Conceptual.md` in the project root for detailed notes on request lifecycles, serialization, and Spring Boot architecture.*
# payflow-api
# payflow-api
# payflow-api
# payflow-api
