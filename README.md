# Student Management System

A basic Spring Boot REST API project built for Java Fundamentals Session 2 Assignment.

## Tech Used

* Java 17
* Spring Boot
* Maven
* Postman

## Features

* Get all students
* Get student by ID
* Create student
* Trigger notification
* Format messages as SHORT or LONG

## API Endpoints

### Student APIs

* `GET /students`
* `GET /students/{id}`
* `POST /students`

### Notification API

* `POST /notifications/trigger`

### Message Formatter API

* `GET /message?type=SHORT`
* `GET /message?type=LONG`

## Project Structure

```java
src/main/java
└── com/training/studentmanagement
    ├── StudentManagementApplication.java    # Main application entry
    │
    ├── controller
    │   ├── StudentController.java           # Student API endpoints
    │   ├── NotificationController.java      # Notification endpoint handler
    │   ├── MessageController.java           # Message endpoint handler
    │   └── GlobalExceptionHandler.java      # Handles application errors
    │
    ├── service
    │   ├── StudentService.java              # Student business logic
    │   ├── NotificationService.java         # Notification business logic
    │   └── MessageService.java              # Message decision logic
    │
    ├── repository
    │   └── StudentRepository.java           # In-memory student storage
    │
    ├── component
    │   ├── NotificationComponent.java       # Reusable notification helper
    │   ├── ShortMessageFormatter.java       # Formats short messages
    │   └── LongMessageFormatter.java        # Formats long messages
    │
    └── model
        └── Student.java                     # Student data model
```
