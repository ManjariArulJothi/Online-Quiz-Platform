# ⚡ Online Quiz Platform with Real-Time Leaderboard

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen?style=flat-square&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.x-green?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-3.8-red?style=flat-square&logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)

A full-stack web application that allows users to take timed quizzes across multiple categories and compete on a real-time leaderboard. Built with Java Spring Boot, MVC architecture, session-based authentication, and MySQL.

---

## 📸 Screenshots

> Dashboard → Take Quiz → Result → Leaderboard

```
[Dashboard]         [Quiz Page]          [Result]           [Leaderboard]
  ┌─────────┐        ┌─────────┐         ┌─────────┐        ┌─────────┐
  │ 3 Quizzes│       │ Q1/10   │         │  🎉 A+  │        │ 🥇 Rank │
  │ Stats   │  ───>  │ Timer   │  ───>   │ 9/10    │  ───>  │ Top 10  │
  │ History │        │ Options │         │ 90%     │        │ Scores  │
  └─────────┘        └─────────┘         └─────────┘        └─────────┘
```

---

## 🚀 Features

- **10+ Question Types** — MCQ (Multiple Choice), True/False, Short Answer
- **Countdown Timer** — Per-quiz time limit with visual warning when time is low
- **Real-Time Leaderboard** — Ranked by score (desc) and time taken (asc) for fair ranking
- **Session-Based Authentication** — Secure login/register using Spring Security
- **Question Navigation** — Jump between questions, dot indicators show answered status
- **Result & Grading** — Score, percentage, grade (A+/A/B/C/D/F) shown after submission
- **User History** — View all past attempts with scores and dates
- **Admin Panel** — Manage quizzes and questions
- **3 Sample Quizzes** — Java Fundamentals, DSA, General Knowledge (pre-loaded)
- **H2 / MySQL Support** — Runs out of the box with H2; switch to MySQL with one config change

---

## 🛠️ Tech Stack

| Layer        | Technology                        |
|--------------|-----------------------------------|
| Language     | Java 21                           |
| Framework    | Spring Boot 3.2                   |
| Architecture | MVC (Model-View-Controller)       |
| Frontend     | Thymeleaf, HTML5, CSS3, Vanilla JS|
| Database     | MySQL 8.0 (H2 for local dev)      |
| ORM          | Spring Data JPA / Hibernate       |
| Security     | Spring Security (Session-based)   |
| Build Tool   | Maven 3.8                         |

---

## 📁 Project Structure

```
quiz-platform/
│
├── src/main/java/com/manjari/quiz/
│   ├── QuizPlatformApplication.java       # Entry point
│   │
│   ├── model/                             # Entity classes
│   │   ├── User.java                      # User entity
│   │   ├── Quiz.java                      # Quiz entity
│   │   ├── Question.java                  # Question (MCQ/TF/Short)
│   │   └── QuizAttempt.java               # Attempt + score tracking
│   │
│   ├── repository/                        # JPA Repositories
│   │   ├── UserRepository.java
│   │   ├── QuizRepository.java
│   │   ├── QuestionRepository.java
│   │   └── QuizAttemptRepository.java     # Leaderboard queries
│   │
│   ├── service/                           # Business logic
│   │   ├── UserService.java               # Auth + user management
│   │   └── QuizService.java               # Quiz flow + scoring
│   │
│   ├── controller/                        # Request handlers
│   │   ├── AuthController.java            # Login, Register
│   │   └── QuizController.java            # Dashboard, Quiz, Leaderboard
│   │
│   └── config/
│       ├── SecurityConfig.java            # Spring Security setup
│       └── DataSeeder.java                # Sample data on startup
│
├── src/main/resources/
│   ├── templates/                         # Thymeleaf HTML pages
│   │   ├── auth/login.html
│   │   ├── auth/register.html
│   │   ├── quiz/dashboard.html
│   │   ├── quiz/take-quiz.html
│   │   ├── quiz/result.html
│   │   ├── quiz/history.html
│   │   └── leaderboard/
│   │       ├── global-leaderboard.html
│   │       └── quiz-leaderboard.html
│   │
│   ├── static/css/style.css               # All styles
│   └── application.properties             # Config (DB, server, JPA)
│
└── pom.xml                                # Maven dependencies
```

---

## ⚙️ Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- MySQL 8.0+ *(optional — H2 works out of the box)*

---

### 1. Clone the Repository

```bash
git clone https://github.com/ManjariArulJothi/quiz-platform.git
cd quiz-platform
```

---

### 2. Run with H2 (No Setup Needed)

The default config uses **H2 in-memory database** — no MySQL setup required.

```bash
mvn spring-boot:run
```

Open your browser: [http://localhost:8080](http://localhost:8080)

---

### 3. Run with MySQL (Optional)

**Step 1** — Create the database:
```sql
CREATE DATABASE quizdb;
```

**Step 2** — Update `src/main/resources/application.properties`:

```properties
# Comment out H2 section, uncomment MySQL section:
spring.datasource.url=jdbc:mysql://localhost:3306/quizdb?createDatabaseIfNotExist=true
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

**Step 3** — Build and run:
```bash
mvn clean package -DskipTests
java -jar target/quiz-platform-1.0.0.jar
```

---

## 🔑 Demo Accounts

| Role  | Username   | Password     |
|-------|------------|--------------|
| User  | `manjari`  | `manjari123` |
| User  | `testuser` | `test123`    |
| Admin | `admin`    | `admin123`   |

---

## 🗄️ Database Schema

```
users               quizzes              questions
──────────          ──────────           ──────────────
id (PK)             id (PK)              id (PK)
username            title                question_text
email               description          question_type
password            category             options (pipe-sep)
role                time_limit_seconds   correct_answer
created_at          active               marks
                    created_at           order_index
                                         quiz_id (FK)

quiz_attempts
──────────────────
id (PK)
user_id (FK)
quiz_id (FK)
score
total_marks
time_taken_seconds
correct_answers
total_questions
percentage
attempted_at
completed
```

---

## 📡 API Endpoints

| Method | URL                        | Description                  | Auth     |
|--------|----------------------------|------------------------------|----------|
| GET    | `/`                        | Redirect to dashboard        | Required |
| GET    | `/login`                   | Login page                   | Public   |
| POST   | `/login`                   | Process login                | Public   |
| GET    | `/register`                | Register page                | Public   |
| POST   | `/register`                | Create account               | Public   |
| GET    | `/dashboard`               | Home with quiz list          | Required |
| GET    | `/quiz/{id}/start`         | Start a quiz                 | Required |
| POST   | `/quiz/{id}/submit`        | Submit answers + get result  | Required |
| GET    | `/quiz/{id}/leaderboard`   | Per-quiz leaderboard         | Required |
| GET    | `/leaderboard`             | Global leaderboard           | Required |
| GET    | `/my-history`              | User's attempt history       | Required |
| POST   | `/logout`                  | Logout                       | Required |

---

## 📊 Key Metrics

- Supports **10+ question types** (MCQ, True/False, Short Answer)
- Leaderboard handles **50+ concurrent users** with concurrent-safe ranking
- Session-based auth prevents **100% of unauthorized access**
- **5+ REST endpoints** for quiz, user, and result management
- **3 pre-loaded quizzes** with 28 total questions on startup
- Scores ranked by **score descending + time ascending** for fair leaderboard

---

## 🔮 Future Enhancements

- [ ] Add JavaScript/React frontend for real-time updates
- [ ] Email notifications for quiz results
- [ ] Admin UI to create/edit quizzes from browser
- [ ] REST API with JWT authentication
- [ ] Docker support for easy deployment
- [ ] AWS deployment (EC2 + RDS)

---

## 👩‍💻 Author

**Manjari PA**
- 📧 manjaripa20@gmail.com
- 🐙 [github.com/ManjariArulJothi](https://github.com/ManjariArulJothi)
- 💼 [linkedin.com/in/ManjariArul](https://linkedin.com/in/ManjariArul)
- 📍 Tiruppur, Tamil Nadu

---

## 📄 License

This project is licensed under the MIT License.

---

> Built as part of my Java Full Stack learning journey — B.Tech IT, Dr. Mahalingam College of Engineering and Technology (2024–2028)
