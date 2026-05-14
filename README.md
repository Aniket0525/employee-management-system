# Employee Management System

A Spring Boot REST API application for managing employee records with MySQL database integration, JWT authentication, pagination, sorting, and unit testing.

This project is developed as part of the Java Developer assignment for Zest India IT Services Pvt. Ltd.

---

## Project Objective

The main objective of this project is to build a secure Spring Boot application that connects to a relational database and performs CRUD operations on employee records.

The application includes user registration, login, password encryption using BCrypt, JWT token generation, and protected employee APIs.

---

## Technologies Used

- Java 17
- Spring Boot 4.0.6
- Spring Web
- Spring Data JPA
- Hibernate
- Spring Security
- JWT Authentication
- MySQL
- Maven
- JUnit 5
- Mockito
- H2 Database for testing
- Postman

---

## Features

### User Management

- User registration
- User login
- Password encryption using BCrypt
- JWT token generation after successful login

### Employee Management

- Create employee
- Get all employees
- Get employee by ID
- Update employee
- Delete employee
- Pagination
- Sorting

### Security

- JWT based authentication
- Register and login APIs are public
- Employee APIs are protected
- Bearer Token is required to access employee APIs

---

## Project Structure

```text
src/main/java/com/zest/employee
│
├── config
│   └── SecurityConfig.java
│
├── controller
│   ├── AuthController.java
│   └── EmployeeController.java
│
├── dto
│   ├── AuthResponse.java
│   ├── LoginRequest.java
│   └── RegisterRequest.java
│
├── entity
│   ├── User.java
│   └── Employee.java
│
├── repository
│   ├── UserRepository.java
│   └── EmployeeRepository.java
│
├── security
│   ├── CustomUserDetailsService.java
│   ├── JwtAuthenticationFilter.java
│   └── JwtService.java
│
├── service
│   ├── AuthService.java
│   └── EmployeeService.java
│
└── EmployeeManagementSystemApplication.java
```

---

## Employee Fields

The employee record contains the following fields:

- id
- name
- email
- department
- position
- salary
- dateOfJoining

---

## Database Configuration

Database used: MySQL

Create the database manually in MySQL:

```sql
CREATE DATABASE employee_management_db;
```

Update database configuration in:

```text
src/main/resources/application.properties
```

Example configuration:

```properties
spring.application.name=employee-management-system

server.port=8081

spring.datasource.url=jdbc:mysql://localhost:3306/employee_management_db
spring.datasource.username=root
spring.datasource.password=your_mysql_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

jwt.secret=ZestIndiaAssignmentSecretKeyForJwtAuthentication2026
jwt.expiration=86400000
```

---

## API Endpoints

Base URL:

```text
http://localhost:8081
```

---

## Authentication APIs

### 1. Register User

```http
POST /api/auth/register
```

Request Body:

```json
{
  "name": "Aniket Kamble",
  "email": "aniket@gmail.com",
  "password": "12345"
}
```

Sample Response:

```json
{
  "token": "jwt_token_here",
  "message": "User registered successfully"
}
```

---

### 2. Login User

```http
POST /api/auth/login
```

Request Body:

```json
{
  "email": "aniket@gmail.com",
  "password": "12345"
}
```

Sample Response:

```json
{
  "token": "jwt_token_here",
  "message": "Login successful"
}
```

---

## Employee APIs

All employee APIs require JWT token.

In Postman, add token as:

```text
Authorization → Type → Bearer Token
```

Or add header manually:

```http
Authorization: Bearer jwt_token_here
```

---

### 1. Create Employee

```http
POST /api/employees
```

Request Body:

```json
{
  "name": "Shreyash Warankar",
  "email": "shreyash.warankar@gmail.com",
  "department": "IT",
  "position": "Java Developer",
  "salary": 350000,
  "dateOfJoining": "2026-05-14"
}
```

Sample Response:

```json
{
  "id": 1,
  "name": "Shreyash Warankar",
  "email": "shreyash.warankar@gmail.com",
  "department": "IT",
  "position": "Java Developer",
  "salary": 350000.0,
  "dateOfJoining": "2026-05-14"
}
```

---

### 2. Get All Employees with Pagination and Sorting

```http
GET /api/employees?page=0&size=5&sortBy=name&sortDir=asc
```

Sample Response:

```json
{
  "content": [
    {
      "id": 1,
      "name": "Shreyash Warankar",
      "email": "shreyash.warankar@gmail.com",
      "department": "IT",
      "position": "Java Developer",
      "salary": 350000.0,
      "dateOfJoining": "2026-05-14"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 5,
  "number": 0
}
```

---

### 3. Get Employee by ID

```http
GET /api/employees/{id}
```

Example:

```http
GET /api/employees/1
```

---

### 4. Update Employee

```http
PUT /api/employees/{id}
```

Example:

```http
PUT /api/employees/1
```

Request Body:

```json
{
  "name": "Shreyash Warankar",
  "email": "shreyash.warankar@gmail.com",
  "department": "Development",
  "position": "Backend Java Developer",
  "salary": 400000,
  "dateOfJoining": "2026-05-14"
}
```

---

### 5. Delete Employee

```http
DELETE /api/employees/{id}
```

Example:

```http
DELETE /api/employees/1
```

Sample Response:

```text
Employee deleted successfully
```

---

## How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/employee-management-system.git
```

### 2. Open the Project

Open the project in Spring Tool Suite or Eclipse.

### 3. Configure Database

Update MySQL username and password in:

```text
src/main/resources/application.properties
```

### 4. Run the Application

Using STS:

```text
Right click project → Run As → Spring Boot App
```

Or using Maven:

```bash
mvn spring-boot:run
```

Application will run on:

```text
http://localhost:8081
```

---

## How to Run Tests

Run the following command:

```bash
mvn test
```

Test result:

```text
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## Testing

Postman is used to test all APIs.

Tested APIs:

- Register User
- Login User
- Create Employee
- Get All Employees with Pagination and Sorting
- Get Employee by ID
- Update Employee
- Delete Employee
- Access employee API with JWT token
- Access employee API without JWT token

---

## Security Flow

1. User registers with name, email, and password.
2. Password is stored in encrypted format using BCrypt.
3. User logs in with email and password.
4. Application generates JWT token.
5. User sends JWT token as Bearer Token.
6. Employee APIs are accessible only with valid JWT token.

---

## Assignment Requirements Covered

- Spring Boot application
- MySQL database integration
- JPA / Hibernate
- User registration
- User login
- BCrypt password hashing
- JWT authentication and authorization
- Employee CRUD operations
- Pagination
- Sorting
- Unit testing for service and repository layers
- Postman API testing
- Maven dependency management

---

## Author

**Aniket Kamble**

---

## Project Name

Employee Management System