# 🔐 JWT Authentication System (Spring Boot)

## 📌 Overview

This project is a simple **JWT (JSON Web Token) based authentication system** built using **Spring Boot**.
It allows users to log in and receive a token, which can be used to access protected APIs.

JWT-based authentication is widely used in modern applications because it is **stateless, secure, and scalable**. ([Medium][1])

---

## 🚀 Features

* User Login Authentication
* JWT Token Generation
* Token-based API access
* Simple REST APIs
* Layered Architecture (Controller → Service → Repository)

---

## 🏗️ Project Structure

```
src/main/java/com/aml3a/jwt/auth
│
├── controller       → Handles API requests
├── service          → Business logic
├── repository       → Database operations (JPA)
├── model            → Entity classes
├── security         → JWT utility (token generation & validation)
└── JwtAuthApplication.java → Main class
```

---

## ⚙️ Technologies Used

* Java 21
* Spring Boot
* Spring Data JPA
* JWT (io.jsonwebtoken)
* Maven

---

## 🔑 API Endpoints

### 🔹 1. Login

```
POST /api/login
```

**Request Parameters:**

```
username
password
```

**Response:**

```
JWT Token (String)
```

---

### 🔹 2. Test API

```
GET /api/hello
```

**Response:**

```
Hello! JWT Authentication Successful
```

---

## 🔄 How It Works

1. User sends login request with username & password
2. Backend validates credentials using database
3. If valid → JWT token is generated
4. Token is returned to the user
5. User uses token to access secured APIs

---

## 🔐 JWT Implementation

* Token contains:

  * Username (subject)
  * Issue time
  * Expiration time

* Signed using:

```
HS256 Algorithm
```

* Token validity:

```
1 Hour
```

---

## ▶️ How to Run the Project

### 🔹 Step 1: Clone the Repository

```
git clone [<your-repo-link>](https://github.com/its-rishi-py/FSExp9)
```

### 🔹 Step 2: Navigate to Project

```
cd JWT-Auth
```

### 🔹 Step 3: Run Application

```
mvn spring-boot:run
```

OR run directly from Eclipse:

```
Right Click → Run As → Spring Boot App
```

---

## 🧪 Testing Using Postman

### ✅ Login Request

```
POST http://localhost:8080/api/login
```

Body (form-data):

```
username: admin
password: admin
```

👉 Response:

```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImlhdCI6MTcxMjQwMDAwMCwiZXhwIjoxNzEyNDAzNjAwfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c
```

---

### ✅ Access API

```
GET http://localhost:8080/api/hello
```

---

## ⚠️ Current Limitations

* Passwords are stored in plain text (not secure)
* No JWT filter for request validation
* No role-based authorization

---

## 🚀 Future Improvements

* Add Spring Security
* Encrypt passwords using BCrypt
* Add JWT filter for request validation
* Role-based access control (RBAC)

---

## 👨‍💻 Author

* Rishabh Wadhwa
* 23BAI71442

---

## Below are the Screenshots of the Results

<img width="1788" height="641" alt="Screenshot 2026-04-06 140916" src="https://github.com/user-attachments/assets/548a1ba8-50ef-4432-815f-670df3f8e5da" />

<img width="1806" height="690" alt="Screenshot 2026-04-06 141052" src="https://github.com/user-attachments/assets/970484fe-b3bd-41c5-a6d8-020f141b9143" />


