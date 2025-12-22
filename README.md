<div align="center">
🧾 Resume Builder Backend API

A backend-focused Resume Builder system designed to handle authentication, resume management, subscriptions, payments, cloud storage, and email workflows.

Built to understand real-world backend architecture and business logic, beyond basic CRUD applications.

</div>
🚀 Tech Stack & Tools
<div align="center">


















</div>
📌 What This Project Does

Handles secure user authentication with JWT

Enforces email verification before full access

Allows users to create, update, and manage resumes

Implements free & paid subscription plans

Unlocks premium resume features after successful payment

Stores images securely using cloud storage

Sends resumes as PDF attachments via email

This project focuses entirely on backend responsibility and workflows.

🔐 Authentication & Security Flow

User registers → verification email is sent

Account activated only after email verification

User logs in → receives JWT token

Token is required for all protected APIs

Ownership checks ensure users access only their own resumes

💼 Subscription & Payment Model

Free Plan

Basic resume features

Limited templates

Paid Plan

Premium templates

Additional resume customization options

Payment Flow:

Order creation

Payment verification

Subscription upgrade

Premium access unlocked automatically

☁️ External Services Used
Service	Purpose
Cloudinary	Profile images & resume thumbnails
Razorpay	Secure payment processing
Java Mail	Email verification & resume sharing
MongoDB	Resume & user data storage
🔗 Important API Endpoints (Sample)

(Endpoints can be updated based on implementation)

🔑 Authentication
POST   /api/auth/register
POST   /api/auth/login
GET    /api/auth/verify-email

📝 Resume Management
POST   /api/resumes
GET    /api/resumes
GET    /api/resumes/{id}
PUT    /api/resumes/{id}
DELETE /api/resumes/{id}

💳 Payments
POST   /api/payments/create-order
POST   /api/payments/verify
GET    /api/payments/history

📧 Email
POST   /api/email/send-resume

🧱 Backend Architecture
controller  → handles API requests
service     → business logic
repository  → database operations
security    → JWT & access control
dto         → request / response models
exception  → global error handling


Clean separation ensures maintainability and scalability.

▶️ Running the Project Locally
Prerequisites

Java 17+

Maven

MongoDB

git clone <your-repo-url>
cd resume-builder-backend
mvn spring-boot:run

🔐 Configuration

Sensitive values are configured via environment variables or application.properties:

spring.data.mongodb.uri=
jwt.secret=
cloudinary.api.key=
cloudinary.api.secret=
razorpay.key.id=
razorpay.key.secret=
spring.mail.username=
spring.mail.password=

🎯 Why This Project Matters

This project helped me understand:

How backend systems work in real products

Payment verification & subscription logic

Secure authentication & authorization

Cloud integrations & email workflows

It goes far beyond simple CRUD and reflects production-level backend thinking.

👨‍💻 Author

Rustam Poonia
Backend Developer | Java & Spring Boot

⭐ If you find this project useful, feel free to star the repository.
