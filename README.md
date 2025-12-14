# Task Manager API

Task Manager API is a RESTful backend application built using **Spring Boot** that provides basic **CRUD (Create, Read, Update, Delete)** operations for managing tasks.

The project follows a clean **layered architecture (Controller → Service → Repository)** and demonstrates integration with **MySQL** using **Spring Data JPA**.

---

## Features

- Create a new task
- Retrieve all tasks
- Retrieve a task by ID
- Update an existing task
- Delete a task
- RESTful API design
- Automatic table creation using Hibernate
- Clean and maintainable code structure

---

## Tech Stack

### Backend
- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate

### Database
- MySQL

### Tools
- Maven
- Eclipse IDE
- Postman


## Architecture
Controller → Service → Repository → Database


## Project Structure

src/main/java/com/abhi/taskmanager
│
├── controller
│ └── TaskController.java
│
├── service
│ ├── TaskService.java
│ └── TaskServiceImpl.java
│
├── repository
│ └── TaskRepository.java
│
├── model
│ └── Task.java
│
└── TaskManagerApiApplication.java



## 🔗 API Endpoints

### Create Task
POST /api/tasks

### Get All Tasks
GET /api/tasks

### Get Task by ID
GET /api/tasks/{id}

### Update Task
PUT /api/tasks/{id}

### Delete Task
DELETE /api/tasks/{id}


## Sample Request (Create Task)

```json
{
  "title": "Learn Spring Boot",
  "description": "Build Task Manager API",
  "completed": false
}



