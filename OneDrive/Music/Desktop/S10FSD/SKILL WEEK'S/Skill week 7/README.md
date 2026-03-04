# University Course Management System

> **Skill 7 — Spring Boot REST CRUD with ResponseEntity**  
> `@PostMapping` · `@PutMapping` · `@DeleteMapping` · `@GetMapping` · `HttpStatus`

---

## Project Structure

```
spring-course/
├── pom.xml
└── src/main/java/com/university/
    ├── CourseApplication.java           ← Spring Boot entry point
    ├── model/Course.java                ← Task 1: courseId, title, duration, fee
    ├── response/ApiResponse.java        ← Task 4: Structured JSON response wrapper
    ├── exception/CourseNotFoundException← Custom 404 exception
    ├── service/CourseService.java       ← Task 2: CRUD business logic
    └── controller/CourseController.java ← Task 3, 4, 5: REST endpoints
```

---

## Task Mapping

| Task | Description | Implementation |
|------|-------------|----------------|
| 1 | Course entity | `Course.java` |
| 2 | Service layer CRUD | `CourseService.java` |
| 3 | REST endpoints (POST, PUT, DELETE, GET) | `CourseController.java` |
| 4a | Success responses | `ResponseEntity.ok(...)` / `HttpStatus.CREATED` |
| 4b | Error responses | `HttpStatus.BAD_REQUEST` |
| 4c | Status codes | `HttpStatus.NOT_FOUND` |
| 5 | Search `/courses/search/{title}` | `CourseController.searchByTitle()` |
| 6 | Postman tests | See `Skill7_Postman_Testing_Guide.docx` |
| 7 | GitHub push | This repo |

---

## Endpoints

| Method | URL | Status Codes | Description |
|--------|-----|-------------|-------------|
| GET | `/courses` | 200 | All courses |
| GET | `/courses/{id}` | 200 / 404 | Course by ID |
| POST | `/courses` | 201 / 400 | Add new course |
| PUT | `/courses/{id}` | 200 / 404 / 400 | Update course |
| DELETE | `/courses/{id}` | 200 / 404 | Delete course |
| GET | `/courses/search/{title}` | 200 / 404 | Search by title |
| GET | `/courses/count` | 200 | Total course count |

---

## ApiResponse JSON Format

Every endpoint returns this consistent wrapper:

```json
// Success
{ "success": true,  "message": "Course found.", "data": { ... } }

// Error
{ "success": false, "message": "Course with ID 'CS999' not found." }
```

---

## How to Run

```bash
git clone https://github.com/YourUsername/spring-course.git
cd spring-course
mvn spring-boot:run
```

Server: **http://localhost:8080**

---

## Quick Test with curl

```bash
# GET all
curl http://localhost:8080/courses

# POST add
curl -X POST http://localhost:8080/courses \
     -H "Content-Type: application/json" \
     -d '{"courseId":"CS109","title":"Kotlin","duration":"3 months","fee":17000}'

# PUT update
curl -X PUT http://localhost:8080/courses/CS101 \
     -H "Content-Type: application/json" \
     -d '{"fee":17500}'

# DELETE
curl -X DELETE http://localhost:8080/courses/CS108

# Search
curl http://localhost:8080/courses/search/java
```
