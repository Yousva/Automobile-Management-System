# 🚗 Automobile Management System

A full-stack backend Automobile Management System built with **Spring Boot**. This project provides secure REST APIs for managing vehicles, customers, sales, service records, users, and roles using **JWT Authentication** and **Spring Security**.

## 📌 Features

- 🔐 JWT Authentication & Authorization
- 👥 Role-Based Access Control (Admin, Manager, Staff, Customer)
- 🚗 Vehicle Management
- 👤 Customer Management
- 💰 Sales Management
- 🛠️ Service Record Management
- ✅ Input Validation
- ⚠️ Global Exception Handling
- 🗄️ MySQL Database
- 📖 Swagger API Documentation

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- Lombok
- JWT
- Swagger (OpenAPI)
- IntelliJ IDEA

---

## 📂 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.automobile.project
│   │       ├── configuration
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── exception
│   │       ├── repository
│   │       ├── security
│   │       ├── service
│   │       └── Application.java
│   │
│   └── resources
│       └── application.properties
│
└── test
```

---

## 📦 Dependencies

- Spring Web
- Spring Security
- Spring Data JPA
- Validation
- MySQL Driver
- Lombok
- JWT
- Swagger (SpringDoc)

---

## 🗄️ Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE automobile_db;
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/automobile_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Running the Project

Clone the repository:

```bash
git clone https://github.com/Yousva/Automobile-Management-System.git
```

Open the project:

```bash
cd Automobile-Management-System
```

Run using Maven:

```bash
mvn spring-boot:run
```

Or run the `Application.java` class from IntelliJ IDEA.

---

## 🔑 Authentication

### Register

```
POST /auth/register
```

Example:

```json
{
  "username": "admin",
  "password": "1234",
  "role": "ADMIN"
}
```

---

### Login

```
POST /auth/login
```

Example:

```json
{
  "username": "admin",
  "password": "1234"
}
```

Response:

```json
{
  "token": "JWT_TOKEN"
}
```

Use the token in requests:

```
Authorization: Bearer YOUR_TOKEN
```

---

## 📚 REST APIs

### Authentication

- POST `/auth/register`
- POST `/auth/login`

### Roles

- GET `/api/roles`
- POST `/api/roles`
- PUT `/api/roles/{id}`
- DELETE `/api/roles/{id}`

### Users

- GET `/user`
- GET `/user/{id}`
- POST `/user`
- DELETE `/user/{id}`

### Customers

- GET `/customer`
- POST `/customer`
- PUT `/customer/{id}`
- DELETE `/customer/{id}`

### Vehicles

- GET `/vehicle`
- POST `/vehicle`
- PUT `/vehicle/{id}`
- DELETE `/vehicle/{id}`

### Sales

- GET `/sale`
- POST `/sale`
- DELETE `/sale/{id}`

### Service Records

- GET `/service-records`
- POST `/service-records`
- DELETE `/service-records/{id}`

---

## 📖 Swagger Documentation

After running the application, open:

```
http://localhost:8080/swagger-ui/index.html
```

---

## 🚀 Future Improvements

- Image upload for vehicles
- Dashboard with analytics
- Email notifications
- PDF invoice generation
- Unit and integration tests
- Docker support
- CI/CD pipeline

---

## 👨‍💻 Author

**Yousva**

GitHub: https://github.com/Yousva

---

## 📄 License

This project is for learning and portfolio purposes.
