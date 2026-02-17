# 🚀 Smart Task Management System

A **production-ready RESTful backend application** built with **Java 17 + Spring Boot**, designed to manage tasks with priorities, statuses, and due dates. This project follows industry-standard clean layered architecture and is suitable for inclusion in a software engineering portfolio (e.g., IBM Associate System Engineer roles).

---

## 🧰 Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| ORM | Spring Data JPA (Hibernate) |
| Database | MySQL 8+ |
| Build Tool | Maven |
| Utilities | Lombok, Jakarta Validation |
| Architecture | REST API, MVC, Layered Architecture |

---

## 📁 Project Structure

```
src/main/java/com/example/taskmanager/
├── TaskManagerApplication.java       # Entry point
├── controller/
│   └── TaskController.java           # REST endpoints
├── service/
│   ├── TaskService.java              # Service interface
│   └── TaskServiceImpl.java          # Business logic
├── repository/
│   └── TaskRepository.java           # JPA repository
├── model/
│   └── Task.java                     # JPA entity
├── dto/
│   ├── TaskRequestDTO.java           # Incoming request payload
│   ├── TaskResponseDTO.java          # Outgoing response payload
│   └── ApiResponse.java              # Generic response wrapper
└── exception/
    ├── TaskNotFoundException.java    # Custom 404 exception
    ├── ErrorResponse.java            # Error payload structure
    └── GlobalExceptionHandler.java   # @ControllerAdvice handler

src/main/resources/
└── application.properties            # DB + app configuration
```

---

## ⚙️ Setup & Run Instructions

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8+
- Git

### Step 1 — Clone the repository
```bash
git clone https://github.com/your-username/smart-task-manager.git
cd smart-task-manager
```

### Step 2 — Create MySQL database
```sql
CREATE DATABASE task_manager_db;
```

### Step 3 — Configure credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/task_manager_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Step 4 — Build the project
```bash
mvn clean install
```

### Step 5 — Run the application
```bash
mvn spring-boot:run
```
The API will be available at: `http://localhost:8080/api/tasks`

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tasks` | Create a new task |
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| PUT | `/api/tasks/{id}` | Update task by ID |
| DELETE | `/api/tasks/{id}` | Delete task by ID |

---

## 📬 Sample Postman Requests

### Create Task
```http
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "Build REST API",
  "description": "Create a Spring Boot task management system",
  "priority": "HIGH",
  "status": "IN_PROGRESS",
  "dueDate": "2025-03-15"
}
```

### Get All Tasks
```http
GET http://localhost:8080/api/tasks
```

### Get Task by ID
```http
GET http://localhost:8080/api/tasks/1
```

### Update Task
```http
PUT http://localhost:8080/api/tasks/1
Content-Type: application/json

{
  "title": "Build REST API - Updated",
  "description": "Updated description",
  "priority": "MEDIUM",
  "status": "COMPLETED",
  "dueDate": "2025-03-20"
}
```

### Delete Task
```http
DELETE http://localhost:8080/api/tasks/1
```

---

## 🗄️ Database Schema

```sql
CREATE TABLE tasks (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(150)  NOT NULL,
    description TEXT,
    priority    VARCHAR(20)   NOT NULL,   -- HIGH | MEDIUM | LOW
    status      VARCHAR(20)   NOT NULL,   -- PENDING | IN_PROGRESS | COMPLETED
    due_date    DATE,
    created_at  DATETIME(6)   NOT NULL,
    updated_at  DATETIME(6)   NOT NULL
);
```
> Hibernate auto-creates this table on startup via `spring.jpa.hibernate.ddl-auto=update`

---

## 🔮 Optional Extensions

### JWT Authentication
- Add `spring-boot-starter-security` + `jjwt`
- Implement `JwtAuthFilter`, `UserDetailsService`, login/register endpoints
- Protect task endpoints with `@PreAuthorize`

### Swagger / OpenAPI Documentation
- Add `springdoc-openapi-starter-webmvc-ui` dependency
- Access UI at: `http://localhost:8080/swagger-ui/index.html`

### React Frontend
- Scaffold with `create-react-app` or Vite
- Use `axios` for API calls
- Implement task list, create form, edit modal components

---

## 🏆 Key Design Decisions

- **Constructor Injection** — avoids field injection, promotes immutability
- **DTO Pattern** — decouples domain model from API contract
- **Interface-first Service** — `TaskService` interface + `TaskServiceImpl` for testability
- **Global Exception Handling** — `@ControllerAdvice` for consistent error responses
- **JPA Auditing** — `createdAt` and `updatedAt` auto-managed
- **Lombok** — reduces boilerplate while keeping code readable

---

## 👨‍💻 Author

Built as a portfolio project demonstrating production-ready Spring Boot architecture.

> ⭐ Star this repo if you found it useful!
