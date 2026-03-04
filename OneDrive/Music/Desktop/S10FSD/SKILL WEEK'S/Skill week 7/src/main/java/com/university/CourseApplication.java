package com.university;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CourseApplication — Spring Boot Entry Point
 *
 * Starts the embedded Tomcat server on port 8080.
 * All endpoints are available at http://localhost:8080/courses
 */
@SpringBootApplication
public class CourseApplication {

    public static void main(String[] args) {
        SpringApplication.run(CourseApplication.class, args);
        System.out.println("""

        ╔═══════════════════════════════════════════════════════════════╗
        ║      University Course Management System — STARTED            ║
        ╠═══════════════════════════════════════════════════════════════╣
        ║  Base URL: http://localhost:8080/courses                      ║
        ╠═══════════════════════════════════════════════════════════════╣
        ║  GET    /courses               → All courses (200)            ║
        ║  GET    /courses/{id}          → Course by ID (200/404)       ║
        ║  POST   /courses               → Add course (201/400)         ║
        ║  PUT    /courses/{id}          → Update course (200/404/400)  ║
        ║  DELETE /courses/{id}          → Delete course (200/404)      ║
        ║  GET    /courses/search/{title}→ Search by title (200/404)    ║
        ║  GET    /courses/count         → Total count (200)            ║
        ╚═══════════════════════════════════════════════════════════════╝
        """);
    }
}
