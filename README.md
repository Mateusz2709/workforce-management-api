# 🧑‍💼 Workforce Management API

![Java](https://img.shields.io/badge/Java-23-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-brightgreen?logo=springboot)
![License](https://img.shields.io/badge/Status-Learning%20Project-blue)
![Made with Love](https://img.shields.io/badge/Made%20by-Mateusz%20Malerek-ff69b4)

> 💡 **Note:** This is a **simple REST API** developed as part of my journey learning **Spring Boot** and backend development.  
> It demonstrates how to build a secure CRUD API with layered architecture and role-based access control.

---

## 🚀 Overview

The **Workforce Management API** is a **Spring Boot REST API** for managing employee data.  
It supports CRUD operations, custom exception handling, and **Spring Security** authentication with **role-based access control (RBAC)**.

🔹 **Key Goals:**
- Learn Spring Boot fundamentals
- Explore RESTful API design
- Understand EntityManager and JPA
- Implement authentication and authorisation

---

## 🧩 Architecture  
com.mateusz.workforce.workforce_management_api
│
├── entity/
│ ├── Employee.java
│ └── EmployeeStatus.java
│
├── repository/
│ ├── EmployeeRepository.java
│ └── EmployeeRepositoryImpl.java
│
├── service/
│ ├── EmployeeService.java
│ └── EmployeeServiceImpl.java
│
├── rest/
│ └── EmployeeRestController.java
│
├── exception/
│ ├── EmployeeErrorResponse.java
│ ├── EmployeeNotFoundException.java
│ └── EmployeeRestExceptionHandler.java
│
└── security/
├── SecurityConfig.java
├── entity/
│ ├── User.java
│ └── Role.java
├── repo/
│ ├── UserDao.java
│ ├── UserDaoImpl.java
│ ├── RoleDao.java
│ └── RoleDaoImpl.java
└── service/
└── UserService.java


---

## 🧱 Features

✅ **Employee Management**
- Create, read, update, delete employees
- Partial updates using `PATCH`
- Data validation with `jakarta.validation` annotations

✅ **Security**
- Authentication with Spring Security
- Passwords encrypted using BCrypt
- Role-based access control:
    - `EMPLOYEE` → can view employees
    - `MANAGER` → can add or update employees
    - `ADMIN` → can delete employees

✅ **Error Handling**
- Custom exceptions (`EmployeeNotFoundException`)
- Global handler returning JSON responses

✅ **Configuration & Metadata**
- `/api/appinfo` shows app details like name, version, and developer

---

## 🔐 Endpoints

### 🔓 Public
| Method | Endpoint | Description |
|--------|-----------|-------------|
| `GET` | `/api/appinfo` | Returns application info |

### 🔒 Secured
| Method | Endpoint | Role | Description |
|--------|-----------|------|-------------|
| `GET` | `/api/employees` | EMPLOYEE | List all employees |
| `GET` | `/api/employees/{id}` | EMPLOYEE | Get employee by ID |
| `POST` | `/api/employees` | MANAGER | Add new employee |
| `PUT` | `/api/employees` | MANAGER | Update existing employee |
| `PATCH` | `/api/employees/{id}` | MANAGER | Partial update |
| `DELETE` | `/api/employees/{id}` | ADMIN | Delete employee |

---

## 🧰 Technologies Used

| Layer | Technology |
|-------|-------------|
| Framework | Spring Boot 3 |
| Security | Spring Security, BCrypt |
| ORM | JPA with EntityManager |
| Validation | Jakarta Validation |
| Database | MySQL |
| Build Tool | Maven |
| Language | Java 23 |
| API Testing | Postman / cURL |

---

## ⚙️ Configuration Example

```properties
spring.application.name=workforce-management-api
spring.datasource.url=jdbc:mysql://localhost:3306/workforce_dev?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=workforce_user
spring.datasource.password=MateuszDev9

info.app.name=Workforce Management API
info.app.version=1.0.0
info.app.description=Spring Boot REST API for managing employees
developer.name=Mateusz Malerek

management.endpoints.web.exposure.include=health,info

🧪 Example Requests
➕ Create Employee

POST /api/employees
Authorization: Basic manager:test123
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Malerek",
  "email": "john.malerek@example.com",
  "phone": "07533016444",
  "hireDate": "2024-10-10",
  "position": "Mechanic",
  "salary": 45000.00,
  "status": "ACTIVE"
}

🔍 Get All Employees
GET /api/employees
Authorization: Basic employee:test123

❌ Delete Employee

DELETE /api/employees/5
Authorization: Basic admin:test123

🧾 Example Error Response

{
  "status": 404,
  "message": "Employee id not found - 7",
  "timeStamp": 1738601222021
}
🔒 Security Roles

| Username | Role     | Password | Permissions   |
| -------- | -------- | -------- | ------------- |
| alice    | EMPLOYEE | test123  | Read only     |
| bob      | MANAGER  | test123  | Create/Update |
| admin    | ADMIN    | test123  | Full access   |

Roles are stored in tables user, role, and the join table users_roles

🧠 Learning Focus

This project was created to learn:

How to build REST APIs with Spring Boot

How to use EntityManager instead of JpaRepository

How to handle exceptions globally

How to secure endpoints with Spring Security and roles

👨‍💻 Author

Mateusz Malerek
📍 United Kingdom
🎓 Software Engineering Student at the University of Bolton
💬 “I built this project to improve my Spring Boot skills and understand how real APIs are structured.”








