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
