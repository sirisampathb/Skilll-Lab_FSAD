package com.college.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Task 1 — Certification POJO
 * Task 3 — @Component marks this class for Spring auto-detection
 * ─────────────────────────────────────────────────────────────────────────
 *
 * @Component tells Spring:
 *   "Create an instance of this class and manage it inside the IoC container."
 *
 * Spring auto-detects this class during component scanning and registers it
 * as a bean with the default id "certification" (lowercase class name).
 *
 * @Value injects literal values into fields without XML <property> tags.
 */
@Component
public class Certification {

    // ── FIELDS ───────────────────────────────────────────────────────────────

    @Value("CERT-2024-001")
    private String id;

    @Value("Java SE 11 Developer Certification")
    private String name;

    @Value("15-March-2024")
    private String dateOfCompletion;

    // ── CONSTRUCTORS ─────────────────────────────────────────────────────────

    /** No-arg constructor — required by Spring for @Component scanning */
    public Certification() {}

    /** Full constructor — used when creating manually in @Bean config */
    public Certification(String id, String name, String dateOfCompletion) {
        this.id               = id;
        this.name             = name;
        this.dateOfCompletion = dateOfCompletion;
    }

    // ── GETTERS & SETTERS ────────────────────────────────────────────────────

    public String getId()                          { return id; }
    public void   setId(String id)                 { this.id = id; }

    public String getName()                        { return name; }
    public void   setName(String name)             { this.name = name; }

    public String getDateOfCompletion()            { return dateOfCompletion; }
    public void   setDateOfCompletion(String date) { this.dateOfCompletion = date; }

    // ── DISPLAY ──────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format("Certification { id='%s' | name='%s' | date='%s' }",
                id, name, dateOfCompletion);
    }

    public void display() {
        System.out.println("       Certification ID   : " + id);
        System.out.println("       Certification Name : " + name);
        System.out.println("       Date of Completion : " + dateOfCompletion);
    }
}
