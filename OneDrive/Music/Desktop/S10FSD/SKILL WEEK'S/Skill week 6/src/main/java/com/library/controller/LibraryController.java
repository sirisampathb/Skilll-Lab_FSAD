package com.library.controller;

import com.library.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LibraryController — Task 1
 * ─────────────────────────────────────────────────────────────────────────
 * Central REST controller for the Online Library System.
 *
 * Key Annotations:
 * ┌──────────────────────┬──────────────────────────────────────────────────┐
 * │ @RestController      │ = @Controller + @ResponseBody                   │
 * │                      │ Every method return value is written directly    │
 * │                      │ to the HTTP response body (as JSON or plain text)│
 * ├──────────────────────┼──────────────────────────────────────────────────┤
 * │ @RequestMapping(...) │ Sets the base URL prefix for all methods         │
 * │                      │ All endpoints below are under /api/library       │
 * ├──────────────────────┼──────────────────────────────────────────────────┤
 * │ @GetMapping          │ Handles HTTP GET requests                        │
 * │ @PostMapping         │ Handles HTTP POST requests                       │
 * │ @PathVariable        │ Extracts value from the URL path  /books/{id}    │
 * │ @RequestParam        │ Extracts value from query string  ?title=...     │
 * │ @RequestBody         │ Deserializes JSON body into a Java object        │
 * └──────────────────────┴──────────────────────────────────────────────────┘
 *
 * BASE URL: http://localhost:8080/api/library
 *
 * FULL ENDPOINT LIST:
 * ┌────────────────────────────────┬────────┬──────────────────────────────┐
 * │ URL                            │ Method │ Task                         │
 * ├────────────────────────────────┼────────┼──────────────────────────────┤
 * │ /api/library/welcome           │ GET    │ Task 2 — welcome message     │
 * │ /api/library/count             │ GET    │ Task 3 — total books (int)   │
 * │ /api/library/price             │ GET    │ Task 4 — book price (double) │
 * │ /api/library/books             │ GET    │ Task 5 — list of titles      │
 * │ /api/library/books/{id}        │ GET    │ Task 6 — book by @PathVar    │
 * │ /api/library/search?title=...  │ GET    │ Task 7 — search @RequestParam│
 * │ /api/library/author/{name}     │ GET    │ Task 8 — author message      │
 * │ /api/library/addbook           │ POST   │ Task 9 — add book @ReqBody   │
 * │ /api/library/viewbooks         │ GET    │ Task 10 — view all books     │
 * └────────────────────────────────┴────────┴──────────────────────────────┘
 */
@RestController
@RequestMapping("/api/library")
public class LibraryController {

    // ── In-memory book store (Tasks 9 & 10) ─────────────────────────────────
    // Pre-loaded with sample books; new books added via POST /addbook
    private final List<Book> bookStore = new ArrayList<>(Arrays.asList(
        new Book(1, "Clean Code",                   "Robert C. Martin", 45.99),
        new Book(2, "The Pragmatic Programmer",     "Andrew Hunt",      42.50),
        new Book(3, "Design Patterns",              "Gang of Four",     55.00),
        new Book(4, "Effective Java",               "Joshua Bloch",     48.75),
        new Book(5, "Spring in Action",             "Craig Walls",      39.99),
        new Book(6, "Head First Java",              "Kathy Sierra",     35.00),
        new Book(7, "You Don't Know JS",            "Kyle Simpson",     29.95),
        new Book(8, "Introduction to Algorithms",  "CLRS",             79.99)
    ));

    // ── TASK 2 ───────────────────────────────────────────────────────────────
    /**
     * GET /api/library/welcome
     *
     * Returns a plain-text welcome message.
     * Return type: String → sent as text/plain in the response body.
     *
     * Test: GET http://localhost:8080/api/library/welcome
     */
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System! " +
               "Explore our collection of books and resources.";
    }

    // ── TASK 3 ───────────────────────────────────────────────────────────────
    /**
     * GET /api/library/count
     *
     * Returns the total number of books as an integer.
     * Return type: int → Jackson serializes it as a JSON number.
     *
     * Test: GET http://localhost:8080/api/library/count
     * Response: 8
     */
    @GetMapping("/count")
    public int getTotalBooks() {
        return bookStore.size();
    }

    // ── TASK 4 ───────────────────────────────────────────────────────────────
    /**
     * GET /api/library/price
     *
     * Returns a sample average book price as a double.
     * Return type: double → sent as a JSON decimal number.
     *
     * Test: GET http://localhost:8080/api/library/price
     * Response: 47.15 (or current average)
     */
    @GetMapping("/price")
    public double getSamplePrice() {
        // Calculate average price of all books in the store
        return bookStore.stream()
                .mapToDouble(Book::getPrice)
                .average()
                .orElse(0.0);
    }

    // ── TASK 5 ───────────────────────────────────────────────────────────────
    /**
     * GET /api/library/books
     *
     * Returns a list of all book titles as a JSON array of strings.
     * Return type: List<String> → Jackson serializes as ["title1", "title2", ...]
     *
     * Test: GET http://localhost:8080/api/library/books
     * Response: ["Clean Code", "The Pragmatic Programmer", ...]
     */
    @GetMapping("/books")
    public List<String> getAllBookTitles() {
        List<String> titles = new ArrayList<>();
        for (Book book : bookStore) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    // ── TASK 6 ───────────────────────────────────────────────────────────────
    /**
     * GET /api/library/books/{id}
     *
     * @PathVariable — extracts the {id} segment from the URL path.
     * Returns full Book details as JSON, or a "not found" message.
     *
     * How @PathVariable works:
     *   URL: /api/library/books/3
     *   Spring extracts "3" from the path → int id = 3
     *
     * Test: GET http://localhost:8080/api/library/books/1
     * Response: { "id": 1, "title": "Clean Code", "author": "Robert C. Martin", "price": 45.99 }
     */
    @GetMapping("/books/{id}")
    public Object getBookById(@PathVariable int id) {
        return bookStore.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .<Object>map(book -> book)
                .orElse("No book found with ID: " + id);
    }

    // ── TASK 7 ───────────────────────────────────────────────────────────────
    /**
     * GET /api/library/search?title=...
     *
     * @RequestParam — extracts the "title" query parameter from the URL.
     * Searches for books whose title contains the keyword (case-insensitive).
     *
     * How @RequestParam works:
     *   URL: /api/library/search?title=java
     *   Spring extracts "java" → String title = "java"
     *
     * Test: GET http://localhost:8080/api/library/search?title=java
     * Response: "Search results for: 'java' — Found 2 matching book(s)."
     */
    @GetMapping("/search")
    public String searchByTitle(@RequestParam String title) {
        long count = bookStore.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .count();
        return String.format(
            "Search results for: '%s' — Found %d matching book(s).", title, count);
    }

    // ── TASK 8 ───────────────────────────────────────────────────────────────
    /**
     * GET /api/library/author/{name}
     *
     * @PathVariable extracts the author name from the URL.
     * Returns a formatted greeting message with the author's name.
     *
     * Test: GET http://localhost:8080/api/library/author/Joshua%20Bloch
     * Response: "Showing all books by author: Joshua Bloch. Thank you for your contributions!"
     */
    @GetMapping("/author/{name}")
    public String getByAuthor(@PathVariable String name) {
        long count = bookStore.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(name))
                .count();
        return String.format(
            "Showing all books by author: %s. " +
            "Total books in our library by this author: %d.",
            name, count);
    }

    // ── TASK 9 ───────────────────────────────────────────────────────────────
    /**
     * POST /api/library/addbook
     *
     * @RequestBody — deserializes the incoming JSON body into a Book object.
     * Adds the book to the in-memory list and returns a confirmation message.
     *
     * How @RequestBody works:
     *   Client sends JSON:  { "id": 9, "title": "...", "author": "...", "price": 29.99 }
     *   Jackson converts it → Book object
     *   Spring passes the Book to this method
     *
     * Test with curl:
     *   curl -X POST http://localhost:8080/api/library/addbook \
     *        -H "Content-Type: application/json" \
     *        -d '{"id":9,"title":"Refactoring","author":"Martin Fowler","price":47.00}'
     *
     * Test with Postman:
     *   Method: POST
     *   URL:    http://localhost:8080/api/library/addbook
     *   Body:   raw → JSON
     *   {
     *     "id": 9,
     *     "title": "Refactoring",
     *     "author": "Martin Fowler",
     *     "price": 47.00
     *   }
     */
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookStore.add(book);
        return String.format(
            "Book added successfully! " +
            "Title: '%s' by %s (ID: %d, Price: ₹%.2f). " +
            "Total books in library: %d.",
            book.getTitle(), book.getAuthor(),
            book.getId(), book.getPrice(), bookStore.size());
    }

    // ── TASK 10 ──────────────────────────────────────────────────────────────
    /**
     * GET /api/library/viewbooks
     *
     * Returns all Book objects in the in-memory list as a JSON array.
     * Includes pre-loaded books AND any books added via POST /addbook.
     *
     * Return type: List<Book> → Jackson serializes each Book as a JSON object.
     *
     * Test: GET http://localhost:8080/api/library/viewbooks
     * Response: [ { "id":1, "title":"Clean Code", ... }, { ... }, ... ]
     */
    @GetMapping("/viewbooks")
    public List<Book> viewAllBooks() {
        return bookStore;
    }
}
