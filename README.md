
# 🧠 Smart Automation Platform

A modern and intelligent REST API built with **Java 17** and **Spring Boot**, designed for task management and automation logic.  
Developed with clean architecture, validation, and scalability in mind.

---

## 🚀 Features
- ✅ RESTful API with full CRUD operations
- 🧩 In-memory data storage (ready for future database integration)
- ⚙️ Built with layered architecture (Controller → Service → Repository → Model)
- 🕒 Includes timestamps and validation for all entities
- 🔍 Health check endpoint to monitor API status

---

## 🧠 Tech Stack
- **Java 17**
- **Spring Boot 3.3.4**
- **Maven**
- **Jakarta Validation**
- **Tomcat Embedded Server**

---

## 📡 API Endpoints

### 🩺 Health

GET /api/health

**Response:**
```json
{"status": "UP", "service": "smart-automation-platform"}

📋 Tasks
Method

| Method   | Endpoint                                   | Description        |
| -------- | ------------------------------------------ | ------------------ |
| `POST`   | `/api/tasks`                               | Create new task    |
| `GET`    | `/api/tasks`                               | Get all tasks      |
| `GET`    | `/api/tasks/{id}`                          | Get task by ID     |
| `PUT`    | `/api/tasks/{id}`                          | Update task        |
| `PATCH`  | `/api/tasks/{id}/status?value=IN_PROGRESS` | Update task status |
| `DELETE` | `/api/tasks/{id}`                          | Delete task        |


🧱 Project Structure
com.rafaelnobre.sap
├─ api/          → REST Controllers
├─ model/        → Entities (Task, TaskStatus)
├─ service/      → Business logic
├─ repository/   → In-memory data storage
└─ config/       → (Future database or security setu

⚡ How to Run
mvn spring-boot:run


Then visit:

http://localhost:8080/api/health

👤 Author

Rafael Nobre
Java Developer | Back-End, Data & AI Automation