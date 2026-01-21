# Student Management System – Spring Boot REST API

## Project Description
A Spring Boot RESTful CRUD application to manage student data.  
The project demonstrates backend development using Spring MVC and Spring Data JPA with a clean layered architecture.

---

## Architecture
Controller → Service → Repository → Database


- Controller: Handles HTTP requests
- Service: Contains business logic
- Repository: Database interaction using JPA
- Entity: Maps to database table

---

## Technologies Used
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- Postman

---

## REST APIs

| Operation | Method | Endpoint |
|---------|--------|----------|
| Create Student | POST | `/students` |
| Get All Students | GET | `/students` |
| Get Student by ID | GET | `/students/{id}` |
| Update Student | PUT | `/students/{id}` |
| Delete Student | DELETE | `/students/{id}` |

---

## Sample Request

**POST /students**

{
  "name": "Narasimha",
  "email": "narsy@gmail.com",
  "age": 24
}



## Key Features
- RESTful API design
- JSON request and response handling
- Proper HTTP status codes using `ResponseEntity`
- Conditional update logic
- Clean separation of concerns
- ORM-based database interaction using Spring Data JPA

---

## How to Run

### 1. Create Database
- CREATE DATABASE student_db;

### 2. Update Configuration
- Update database credentials in application.properties

### 3. Run the Application
 - mvn spring-boot:run
### 4. Access APIs
- http://localhost:8080/students

---
## Learning Outcome
### Understanding of Spring Boot REST APIs
- Spring MVC request handling
- CRUD operations using Spring Data JPA
- Real-world debugging and API testing using Postman

---
## Author
**Peddanagalla Narasimha**
