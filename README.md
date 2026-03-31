# 📚 ReadSphere — Digital Library Platform

A scalable backend system for managing a digital library with personalized book recommendations and subscription-based access.

---

## 🚀 Tech Stack

* **Backend:** Spring Boot
* **Database:** PostgreSQL
* **Authentication:** Firebase Authentication
* **Security:** Spring Security
* **ORM:** JPA / Hibernate
* **Database Migration:** Liquibase

---

## ✨ Features

### 🔐 Authentication

* Integrated Firebase Authentication for secure login/signup
* No passwords stored in the database

### 📚 Book Management

* Designed a normalized **8-table PostgreSQL database**
* Implemented relationships, constraints, and data integrity

### 🎯 Recommendation Engine

* Suggests books based on:

  * Genre
  * Author
  * Popularity
  * Language
  * Ratings

### 💳 Subscription System

* FREE and PREMIUM plans
* Monthly limits on reading/download
* Pricing and discount logic

### 🧱 Architecture

* Layered architecture:

  * Controller → Service → Repository
* Designed with scalability and microservices principles

### 🔄 Database Versioning

* Managed schema changes using Liquibase
* Disabled automatic schema generation by Hibernate

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/readsphere.git
cd readsphere
```

### 2️⃣ Configure Application

Create a file:

```
src/main/resources/application.yml
```

Add your configuration:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/your_db
    username: your_username
    password: your_password

firebase:
  config:
    path: your-firebase-json-path
```

### 3️⃣ Run the Application

```bash
./mvnw spring-boot:run
```

---

## 📡 API Endpoints (Sample)

| Method | Endpoint               | Description           |
| ------ | ---------------------- | --------------------- |
| POST   | /auth/login            | User login            |
| GET    | /books                 | Get all books         |
| GET    | /books/recommendations | Get recommended books |
| POST   | /subscription/upgrade  | Upgrade plan          |

---

## 📁 Project Structure

```
src/
 ├── main/
 │   ├── java/com/readsphere/
 │   │   ├── controller/
 │   │   ├── service/
 │   │   ├── repository/
 │   │   └── config/
 │   └── resources/
 └── test/
```

---

## 🔒 Security Note

Sensitive files are excluded using `.gitignore`:

* application.yml
* Firebase service account key

---

## 🚀 Future Improvements

* Payment integration (Razorpay / Stripe)
* Frontend (React / Angular)
* Advanced ML-based recommendations
* Docker deployment

---

## 👨‍💻 Author

**Vikas Kumar**

---

## ⭐ If you like this project

Give it a star on GitHub ⭐
