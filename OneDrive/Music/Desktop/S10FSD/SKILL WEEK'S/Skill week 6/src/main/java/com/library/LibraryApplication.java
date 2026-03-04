package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LibraryApplication — Spring Boot Entry Point
 * ─────────────────────────────────────────────────────────────────────────
 *
 * @SpringBootApplication is a convenience annotation that combines:
 * ┌──────────────────────────┬──────────────────────────────────────────────┐
 * │ @Configuration           │ Marks as a Spring configuration class        │
 * │ @EnableAutoConfiguration │ Spring Boot auto-configures Tomcat, Jackson  │
 * │ @ComponentScan           │ Scans com.library package for all @Component │
 * │                          │ @RestController, @Service, @Repository beans │
 * └──────────────────────────┴──────────────────────────────────────────────┘
 *
 * On startup:
 *   1. Embedded Tomcat server starts on port 8080
 *   2. LibraryController is registered and all endpoints are ready
 *   3. Jackson is auto-configured for JSON serialization/deserialization
 *
 * Server URL: http://localhost:8080
 */
@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║       Online Library System — Server Started             ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  Base URL  : http://localhost:8080/api/library           ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  GET  /welcome              → Welcome message            ║");
        System.out.println("║  GET  /count                → Total book count (int)     ║");
        System.out.println("║  GET  /price                → Average price (double)     ║");
        System.out.println("║  GET  /books                → All book titles (list)     ║");
        System.out.println("║  GET  /books/{id}           → Book by ID                 ║");
        System.out.println("║  GET  /search?title=...     → Search by title            ║");
        System.out.println("║  GET  /author/{name}        → Books by author            ║");
        System.out.println("║  POST /addbook              → Add new book (JSON body)   ║");
        System.out.println("║  GET  /viewbooks            → All books (JSON array)     ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }
}
