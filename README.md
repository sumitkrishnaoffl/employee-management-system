# Employee Management System

A RESTful Employee Management System built with **Java**, **Spring Boot**, **Spring Data JPA**, and **MySQL**. Supports full CRUD operations, request validation, centralized exception handling, and is covered by JUnit + Mockito tests.

## Tech Stack

- Java 17
- Spring Boot 3.3.4
- Spring Web (REST API)
- Spring Data JPA (Hibernate)
- MySQL
- Bean Validation (Jakarta Validation)
- JUnit 5 + Mockito
- Maven

## Project Structure

```
src/main/java/com/sumit/ems/
├── EmployeeManagementSystemApplication.java   # Entry point
├── entity/Employee.java                       # JPA entity + validation rules
├── repository/EmployeeRepository.java         # Spring Data JPA repository
├── service/EmployeeService.java               # Service interface
├── service/EmployeeServiceImpl.java           # Business logic
├── controller/EmployeeController.java         # REST endpoints
└── exception/                                  # Custom exceptions + global handler

src/test/java/com/sumit/ems/service/
└── EmployeeServiceImplTest.java                # Unit tests (Mockito)
```

## Prerequisites

- JDK 17+
- Maven 3.6+
- MySQL 8+ running locally
- Postman (for manual API testing) — optional

## Setup & Run

1. **Create the database** (or let the app auto-create it — see `application.properties`):
   ```sql
   CREATE DATABASE ems_db;
   ```

2. **Configure your MySQL credentials** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_mysql_password
   ```

3. **Run the tests** (uses an in-memory H2 database, so MySQL doesn't need to be running for this step):
   ```bash
   mvn test
   ```

4. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```
   The API will start on `http://localhost:8080`.

## API Endpoints

| Method | Endpoint                              | Description                     |
|--------|----------------------------------------|----------------------------------|
| POST   | `/api/employees`                      | Create a new employee            |
| GET    | `/api/employees`                      | Get all employees                |
| GET    | `/api/employees/{id}`                 | Get employee by ID               |
| GET    | `/api/employees/department/{dept}`    | Get employees by department      |
| PUT    | `/api/employees/{id}`                 | Update an existing employee      |
| DELETE | `/api/employees/{id}`                 | Delete an employee               |

### Sample request body (POST / PUT)

```json
{
  "firstName": "Sumit",
  "lastName": "Krishna",
  "email": "sumit@example.com",
  "department": "Engineering",
  "salary": 55000
}
```

### Testing with Postman

1. Import the endpoints above into a new Postman collection.
2. Test the **happy path**: create an employee, fetch it, update it, delete it.
3. Test **validation errors**: POST with a blank `firstName` or an invalid `email` → expect `400 Bad Request` with field-level error messages.
4. Test **not-found handling**: GET/PUT/DELETE with a non-existent `id` → expect `404 Not Found`.
5. Test **duplicate email**: POST the same email twice → expect `400 Bad Request`.

## Pushing this project to GitHub

From inside the `employee-management-system` folder:

```bash
git init
git add .
git commit -m "Initial commit: Employee Management System with Spring Boot"
git branch -M main
git remote add origin https://github.com/sumitkrishnaoffl/employee-management-system.git
git push -u origin main
```

(Create the empty repository named `employee-management-system` on GitHub first via "New repository" — don't initialize it with a README there, since you already have one.)
