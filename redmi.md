# 🚀 Quiz Application - Spring Boot Monolithic Project

A backend Quiz Application built using **Java, Spring Boot, PostgreSQL, and JPA/Hibernate**.

This project demonstrates how a real-world Monolithic Backend Application works using layered architecture.

---

# 📌 Features

✅ Add Questions  
✅ Update Questions  
✅ Delete Questions  
✅ Fetch All Questions  
✅ Fetch Questions by Category  
✅ Generate Random Quiz  
✅ Submit Quiz Responses  
✅ Calculate Quiz Score  
✅ REST APIs using Spring Boot  
✅ PostgreSQL Integration

---

# 🛠 Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- REST APIs

---

# 🏗 Architecture

```text id="4k2jpa"
Controller → Service → Repository → Database
```

---

# 📂 Project Structure

```text id="8v3qlo"
quiz-app/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── kanesh/
│       │           └── quizapp/
│       │
│       │               ├── controller/
│       │               │   ├── QuestionController.java
│       │               │   └── QuizController.java
│       │               │
│       │               ├── service/
│       │               │   ├── QuestionService.java
│       │               │   └── QuizService.java
│       │               │
│       │               ├── dao/
│       │               │   ├── QuestionDao.java
│       │               │   └── QuizDao.java
│       │               │
│       │               ├── model/
│       │               │   ├── Questionsi.java
│       │               │   ├── Quiz.java
│       │               │   ├── Response.java
│       │               │   └── QuestionWrapper.java
│       │               │
│       │               └── QuizappApplication.java
│       │
│       └── resources/
│           ├── application.properties
│           └── data.sql
│
├── pom.xml
│
└── README.md
```

---

# 📌 API Endpoints

## Question APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/question/allQuestions` | Get all questions |
| GET | `/question/category/{category}` | Get questions by category |
| POST | `/question/add` | Add new question |
| PUT | `/question/update/{id}` | Update question |
| DELETE | `/question/delete/{id}` | Delete question |

---

## Quiz APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/quiz/create` | Create quiz |
| GET | `/quiz/qet/{id}` | Get quiz questions |
| POST | `/quiz/submit/{id}` | Submit quiz |

---

# 🧪 Sample Quiz Creation URL

```text id="6u1dme"
http://localhost:8080/quiz/create?category=java&numQ=5&title=JavaQuiz
```

---

# 🧪 Sample Request Body

## Submit Quiz

```json id="q8w2tr"
[
  {
    "id": 10,
    "response": "set"
  },
  {
    "id": 15,
    "response": "new"
  }
]
```

---

# ⚙️ application.properties

```properties id="m4k8dz"
spring.datasource.url=jdbc:postgresql://localhost:5432/quizApp
spring.datasource.username=postgres
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

---

# ▶️ How to Run

## 1️⃣ Clone Repository

```bash id="y7p4sx"
git clone https://github.com/YOUR_GITHUB_USERNAME/quiz-app.git
```

## 2️⃣ Open Project

Open the project in IntelliJ IDEA or Eclipse.

## 3️⃣ Configure Database

Create PostgreSQL database:

```sql id="f2n9wb"
CREATE DATABASE quizApp;
```

Update database credentials inside:

```text id="z6l3cv"
src/main/resources/application.properties
```

## 4️⃣ Run Application

Run:

```text id="e1v8ko"
QuizappApplication.java
```

Application will start at:

```text id="h3q9ut"
http://localhost:8080
```

---

# 💡 Learning Outcomes

- Spring Boot REST APIs
- Layered Architecture
- JPA & Hibernate
- Native Queries
- PostgreSQL Integration
- Monolithic Architecture Design

---

# 🚀 Future Goals

This project will be converted into **Microservices Architecture** to learn:

- API Gateway
- Service Discovery
- Config Server
- Inter-service Communication
- Distributed Systems

---


---

# ⭐ Author

Kanesh Kumar