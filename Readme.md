🧑‍💻 Employee Database Management System (Spring Boot + PostgreSQL)

This project is a Java-based Employee Management System built using Spring Boot, PostgreSQL, Spring Data JPA, and ModelMapper. It provides a RESTful API for performing CRUD operations on employee records.

📌 Task Objective

Task 7: Java JDBC – Employee Database App
Goal: Connect to PostgreSQL DB and perform CRUD operations.

✅ Features

- Create (Add) new employees
- Read (View) all or specific employee data
- Update existing employee records
- Delete employee entries
- PostgreSQL integration using Spring Data JPA
- Clean structure using DTOs, Entities, and Service layer
- Mapping using ModelMapper

🛠️ Tech Stack

| Tool         | Version/Usage               |
|--------------|-----------------------------|
| Java         | JDK 17                      |
| Spring Boot  | Starter for REST API        |
| PostgreSQL   | Employee database storage   |
| Maven        | Dependency Management       |
| ModelMapper  | DTO ↔ Entity mapping        |
| Spring Data JPA | Simplified DB access     |

⚙️ Setup Instructions

1. Clone the Repository

git clone https://github.com/your-repo/employee-database-app.git
cd employee-database-app

2. Configure PostgreSQL

Make sure PostgreSQL is installed and running. Create a database:

CREATE DATABASE Employee;

Update your application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/Employee
spring.datasource.username=postgres
spring.datasource.password=admin
spring.jpa.hibernate.ddl-auto=update

3. Build & Run

Use Maven to build and run:

./mvnw spring-boot:run

🔁 API Endpoints

| Method | Endpoint            | Description             |
|--------|---------------------|-------------------------|
| GET    | /employee           | Get all employees       |
| GET    | /employee/{id}      | Get employee by ID      |
| POST   | /employee           | Add new employee        |
| PUT    | /employee/{id}      | Update employee by ID   |
| DELETE | /employee/id/{id}   | Delete employee by ID   |

⚙️ Screenshots
- Screenshots/1.png,
- Screenshots/2.png,
- Screenshots/3.png,
- Screenshots/4.png

🧪 Testing the API

Use tools like Postman, Insomnia, or cURL to test the REST API.

Example URL:

curl -X GET http://localhost:8080/employee

📃 Deliverables Checklist

- ✅ Spring Boot Project
- ✅ PostgreSQL Integration
- ✅ CRUD Functionalities
- ✅ Clean Code with DTO & Services
- ✅ ModelMapper Usage
- ✅ README.md for documentation
