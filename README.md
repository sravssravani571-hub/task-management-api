# Task Management REST API

A simple RESTful Todo Tracker application built using Spring Boot. This project demonstrates CRUD (Create, Read, Update, Delete) operations using Spring Data JPA and an H2 database.

## Features

- Create a new task
- View all tasks
- View a task by ID
- Update an existing task
- Delete a task

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/tasks` | Get all tasks |
| GET | `/tasks/{id}` | Get task by ID |
| POST | `/tasks` | Create a new task |
| PUT | `/tasks/{id}` | Update an existing task |
| DELETE | `/tasks/{id}` | Delete a task |

## Sample Request

```json
{
  "title": "Learn Spring Boot",
  "description": "Build a Todo Tracker API",
  "status": "Pending"
}
