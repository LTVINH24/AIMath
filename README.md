# AIMath

Backend service for primary school math learning system, built with Spring Boot.

## 🚀 Tech Stack

- **Java 25**, **Spring Boot 3.5.7**
- **Data**: PostgreSQL, Flyway, Spring Data JPA
- **Security**: OAuth2 Resource Server (JWT HS512), Google Sign-In
- **Integrations**: Firebase (FCM), SePay, PayOS, Internal AI Service

## ✨ Key Features

- **Authentication**: Email/Password, Google Login, Refresh Token, Password Reset.
- **Learning Content**: Management of Grades, Chapters, Lessons, and detailed content.
- **Assessment**: Question bank (Single/Multiple choice, Fill-blank), Assignments, Auto-grading.
- **AI Integration**: AI Chatbot, Automatic Exercise Generation.
- **Economy & Payment**: Token system, Payment packages, Transaction history.
- **Notification**: Firebase push notification service.
- **Admin Portal**: Full management of users, content, and system settings.



## 🏃 Run the Project

### Prerequisites
- **JDK 25**
- **Docker** (optional for DB)

### Local Run (Windows)

```powershell
# Build
.\mvnw.cmd clean package -DskipTests

# Run
.\mvnw.cmd spring-boot:run
```

### Docker Compose

```powershell
docker compose up --build
```
- API: `http://localhost:8080`
- Database: `localhost:5432`

## 📚 Documentation

- **Swagger UI**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)






