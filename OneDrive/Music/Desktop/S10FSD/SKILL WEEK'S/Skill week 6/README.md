# Spring Library System

> **Skill 6 — Spring Boot MVC: @RestController, @GetMapping, @PostMapping, @PathVariable, @RequestParam, @RequestBody**

---

## Project Structure

```
spring-library/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/library/
    │   │   ├── LibraryApplication.java          ← Spring Boot entry point
    │   │   ├── model/
    │   │   │   └── Book.java                    ← Book POJO (JSON model)
    │   │   └── controller/
    │   │       └── LibraryController.java        ← All 10 tasks (Tasks 1–10)
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/library/
            └── LibraryControllerTest.java        ← Unit tests (MockMvc)
```

---

## Task → Endpoint Mapping

| Task | Method | URL | Annotation | Returns |
|------|--------|-----|------------|---------|
| 1 | — | — | `@RestController` | Controller class |
| 2 | GET | `/api/library/welcome` | `@GetMapping` | String |
| 3 | GET | `/api/library/count` | `@GetMapping` | int |
| 4 | GET | `/api/library/price` | `@GetMapping` | double |
| 5 | GET | `/api/library/books` | `@GetMapping` | List\<String\> |
| 6 | GET | `/api/library/books/{id}` | `@PathVariable` | Book JSON |
| 7 | GET | `/api/library/search?title=...` | `@RequestParam` | String |
| 8 | GET | `/api/library/author/{name}` | `@PathVariable` | String |
| 9 | POST | `/api/library/addbook` | `@RequestBody` | String |
| 10 | GET | `/api/library/viewbooks` | `@GetMapping` | List\<Book\> |

---

## How to Run

```bash
git clone https://github.com/YourUsername/spring-library.git
cd spring-library
mvn spring-boot:run
```

Server starts at: **http://localhost:8080**

---

## Testing All Endpoints

### Task 2 — Welcome Message
```
GET http://localhost:8080/api/library/welcome
```
```
Welcome to the Online Library System! ...
```

### Task 3 — Total Book Count (int)
```
GET http://localhost:8080/api/library/count
```
```
8
```

### Task 4 — Sample Book Price (double)
```
GET http://localhost:8080/api/library/price
```
```
47.15
```

### Task 5 — All Book Titles (List)
```
GET http://localhost:8080/api/library/books
```
```json
["Clean Code","The Pragmatic Programmer","Design Patterns", ...]
```

### Task 6 — Book by ID (@PathVariable)
```
GET http://localhost:8080/api/library/books/1
```
```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "price": 45.99
}
```

### Task 7 — Search by Title (@RequestParam)
```
GET http://localhost:8080/api/library/search?title=java
```
```
Search results for: 'java' — Found 2 matching book(s).
```

### Task 8 — Author Message (@PathVariable)
```
GET http://localhost:8080/api/library/author/Joshua Bloch
```
```
Showing all books by author: Joshua Bloch. Total books: 1.
```

### Task 9 — Add Book (@PostMapping + @RequestBody)
```
POST http://localhost:8080/api/library/addbook
Content-Type: application/json

{
  "id": 9,
  "title": "Refactoring",
  "author": "Martin Fowler",
  "price": 47.00
}
```
```
Book added successfully! Title: 'Refactoring' by Martin Fowler (ID: 9, Price: ₹47.00). Total: 9.
```

**curl command:**
```bash
curl -X POST http://localhost:8080/api/library/addbook \
     -H "Content-Type: application/json" \
     -d '{"id":9,"title":"Refactoring","author":"Martin Fowler","price":47.00}'
```

### Task 10 — View All Books (@GetMapping)
```
GET http://localhost:8080/api/library/viewbooks
```
```json
[
  { "id": 1, "title": "Clean Code", "author": "Robert C. Martin", "price": 45.99 },
  ...
]
```

---

## Annotation Reference

| Annotation | Purpose |
|-----------|---------|
| `@RestController` | Marks class as REST controller; all methods return response body |
| `@RequestMapping("/api/library")` | Base URL prefix for all endpoints in this controller |
| `@GetMapping("/path")` | Maps HTTP GET to method |
| `@PostMapping("/path")` | Maps HTTP POST to method |
| `@PathVariable` | Extracts `{variable}` from URL path |
| `@RequestParam` | Extracts `?key=value` from query string |
| `@RequestBody` | Converts JSON body → Java object (Jackson) |

---

## Technologies

| Technology | Version |
|-----------|---------|
| Java | 17 |
| Spring Boot | 3.2.3 |
| Embedded Tomcat | Included |
| Jackson | Included |
| Maven | 3.6+ |

---

## Push to GitHub

```bash
git init
git add .
git commit -m "Skill 6: Spring Boot MVC — LibraryController with REST endpoints"
git branch -M main
git remote add origin https://github.com/YourUsername/spring-library.git
git push -u origin main
```
