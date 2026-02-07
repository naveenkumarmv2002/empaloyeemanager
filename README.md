### Employee Management System – Backend

A robust **Employee Management System Backend** built using **Spring Boot**. This RESTful API handles all business logic, database operations, and integrations required for managing employee data.

🚀 Features

* 🧩 RESTful APIs for employee management
* ➕ Create new employees
* 📄 View all employees
* ✏️ Update employee details
* ❌ Delete employees
* 🗄️ Database integration with JPA & Hibernate
* 🔄 Seamless integration with Angular frontend
* 🌐 CORS configured for frontend communication

## 🛠️ Tech Stack

Backend Framework: Spring Boot
Language:** Java
* **Database:** MySQL 
* **ORM:** Spring Data JPA (Hibernate)
* **Build Tool:** Maven
* **API Testing:** Postman
* **Version Control:** Git & GitHub


## ⚙️ Setup & Installation

### 1️⃣ Clone the repository

```
git clone https://github.com/naveenkumarmv2002/employeemanagementsystem-backend.git
```

### 2️⃣ Open the project

Open the project in **IntelliJ IDEA / Eclipse / VS Code**.

---

### 3️⃣ Configure Database

Update your database details in:

```
src/main/resources/application.properties
```

Example:

```
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4️⃣ Run the application

Using Maven:

```
mvn spring-boot:run
```

Or run directly from your IDE.

Backend will start at:

```
http://localhost:8080
```

---

## 🔗 API Endpoints

| Method | Endpoint                | Description        |
| ------ | ----------------------- | ------------------ |
| GET    | `/employee/all`         | Get all employees  |
| GET    | `/employee/find/{id}`   | Get employee by ID |
| POST   | `/employee/add`         | Add new employee   |
| PUT    | `/employee/update`      | Update employee    |
| DELETE | `/employee/delete/{id}` | Delete employee    |

---

## 🌐 Frontend Integration

This backend is designed to work with the **Angular Employee Management System frontend**.

Ensure frontend runs on:

```
http://localhost:4200
```

CORS should allow this origin.

---

## 🧪 Testing APIs

Use **Postman** or **HTTPie** to test endpoints.

Example:

```
GET http://localhost:8080/employee/all
```

---

## 📌 Future Enhancements

* 🔐 Authentication & Authorization (JWT)
* 👥 Role-based access (Admin / User)
* 📊 Advanced search & pagination
* 🐳 Docker support
* ☁️ Cloud deployment (AWS / Azure)

https://naveenkumarmv2002.github.io/employeemanagementsystem-backend/


