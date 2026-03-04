package com.library.model;

/**
 * Book — Model class representing a library book.
 *
 * Used as the request body in POST /addbook (Task 9)
 * and returned as JSON in GET /viewbooks (Task 10).
 *
 * Jackson (bundled with Spring Boot Web) automatically:
 *   ● Converts incoming JSON  → Book object  (@RequestBody)
 *   ● Converts Book object    → outgoing JSON (@ResponseBody via @RestController)
 *
 * Required JSON format for POST /addbook:
 * {
 *   "id":     101,
 *   "title":  "Clean Code",
 *   "author": "Robert C. Martin",
 *   "price":  45.99
 * }
 */
public class Book {

    private int    id;
    private String title;
    private String author;
    private double price;

    // ── Constructors ─────────────────────────────────────────────────────────

    /** No-arg constructor — required by Jackson for JSON deserialization */
    public Book() {}

    public Book(int id, String title, String author, double price) {
        this.id     = id;
        this.title  = title;
        this.author = author;
        this.price  = price;
    }

    // ── Getters & Setters ────────────────────────────────────────────────────

    public int    getId()                { return id; }
    public void   setId(int id)          { this.id = id; }

    public String getTitle()             { return title; }
    public void   setTitle(String title) { this.title = title; }

    public String getAuthor()              { return author; }
    public void   setAuthor(String author) { this.author = author; }

    public double getPrice()               { return price; }
    public void   setPrice(double price)   { this.price = price; }

    @Override
    public String toString() {
        return String.format("Book { id=%d, title='%s', author='%s', price=%.2f }",
                id, title, author, price);
    }
}
