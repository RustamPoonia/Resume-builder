<div align="center">

# 🚀 ResumeCraft – Resume Builder Backend API

A backend-focused Resume Builder system designed to handle **secure authentication, resume management, subscription-based access, payments, cloud storage, and email workflows**.

Built to understand and implement **real-world backend architecture and business logic**, beyond basic CRUD applications.

</div>

---

## 🛠️ Technologies Used

<div align="center">

<img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java&logoColor=white"/>
<img src="https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=for-the-badge&logo=springboot&logoColor=white"/>
<img src="https://img.shields.io/badge/Spring%20Security-JWT-success?style=for-the-badge&logo=springsecurity&logoColor=white"/>
<img src="https://img.shields.io/badge/MongoDB-NoSQL-green?style=for-the-badge&logo=mongodb&logoColor=white"/>

<br/>

<img src="https://img.shields.io/badge/JWT-Authentication-blue?style=for-the-badge&logo=jsonwebtokens&logoColor=white"/>
<img src="https://img.shields.io/badge/Cloudinary-Image%20Storage-blue?style=for-the-badge&logo=cloudinary&logoColor=white"/>
<img src="https://img.shields.io/badge/Razorpay-Payment%20Gateway-0C2451?style=for-the-badge&logo=razorpay&logoColor=white"/>
<img src="https://img.shields.io/badge/JavaMail-Email%20Service-red?style=for-the-badge"/>

<br/>

<img src="https://img.shields.io/badge/Maven-Build-yellow?style=for-the-badge&logo=apachemaven&logoColor=black"/>
<img src="https://img.shields.io/badge/Swagger-OpenAPI-green?style=for-the-badge&logo=swagger&logoColor=white"/>
<img src="https://img.shields.io/badge/Postman-API%20Testing-orange?style=for-the-badge&logo=postman&logoColor=white"/>

</div>

---

## 📌 Project Overview

This project implements the **backend of a Resume Builder application**, focusing on **secure user management, resume CRUD operations, and subscription-based feature access**.

Users can create and manage resumes, upload images, unlock premium features through payments, and share resumes via email — all handled through **secure and well-structured REST APIs**.

---

## 🚀 Features

### 🔐 Authentication & Security
- User registration and login
- JWT-based authentication and authorization
- Email verification with token and expiry
- Secure access to protected endpoints

### 📝 Resume Management
- Create, update, fetch, and delete resumes
- Structured resume sections (profile, education, skills, projects, experience, etc.)
- Ownership checks to ensure users access only their data

### 💼 Subscription & Payment Model
- Free and paid subscription plans
- Premium resume features restricted to paid users
- Secure payment workflow:
  - Order creation
  - Payment verification
  - Automatic subscription upgrade

### ☁️ Cloud & Email Services
- Image uploads using Cloudinary
- Resume thumbnails and profile image handling
- Email verification and resume sharing with PDF attachments

---

## 🔗 Important API Endpoints

### 🔑 Authentication

POST /api/auth/register
POST /api/auth/login
GET /api/auth/verify-email

### 📝 Resume
POST /api/resumes
GET /api/resumes
GET /api/resumes/{id}
PUT /api/resumes/{id}
DELETE /api/resumes/{id}

### 💳 Payments
POST /api/payments/create-order
POST /api/payments/verify
GET /api/payments/history

### 📧 Email
POST /api/email/send-resume

---

## 📘 API Documentation (Swagger)

This project uses **Swagger / OpenAPI** for interactive API documentation.

Once the application is running, Swagger UI is available at:

http://localhost:8080/swagger-ui/index.html

### 🔐 Authorization in Swagger
1. Call Login API to get JWT token  
2. Click **Authorize**  
3. Enter:
Bearer <your-jwt-token>

---

## 🧱 Backend Architecture

controller  → request handling
service     → business logic
repository  → database access
security    → JWT & authorization
dto         → request / response models
exception  → global error handling

---

##🔐 Configuration

Configure sensitive values using environment variables or application.properties:

spring.data.mongodb.uri=
jwt.secret=
cloudinary.api.key=
cloudinary.api.secret=
razorpay.key.id=
razorpay.key.secret=
spring.mail.username=
spring.mail.password=

---

🎯 Why This Project

This project was built to move beyond basic CRUD applications and understand how real backend systems handle authentication, payments, subscriptions, and secure data access.

👨‍💻 Author

Rustam Poonia
Backend Developer | Java & Spring Boot

⭐ If you find this project useful, feel free to star the repository.


---

## 🧠 Golden Rule (Never forget this)

> Every  
> ```bash  
> MUST be closed with  
> ```  

Before you write:
- headings
- emojis
- normal text

---

## ✅ Why this WILL fix it
- Code blocks are properly closed
- Headings are outside code blocks
- GitHub renders sections normally
- No more “everything in copy zone”

---

### If you want
Paste your **entire README** here and I’ll:
- Fix **every Markdown issue**
- Align spacing perfectly
- Make it **GitHub-preview flawless**

You’re very close — this is a **small syntax issue**, not a concept problem 👍
