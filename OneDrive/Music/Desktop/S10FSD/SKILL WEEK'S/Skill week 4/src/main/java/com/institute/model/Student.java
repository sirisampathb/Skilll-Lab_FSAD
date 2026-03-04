package com.institute.model;

/**
 * Task 1 — Student POJO
 * ─────────────────────────────────────────────────────────────────────
 * Plain Old Java Object representing a student at the training institute.
 *
 * Fields  : studentId, name, course, year
 * Task 2  : Constructor that accepts all four fields
 * Task 3  : Setter methods for course and year
 *
 * This single class is shared by BOTH the XML and Annotation configs —
 * the Spring IoC container injects values either via constructor or setter.
 */
public class Student {

    // ── FIELDS ──────────────────────────────────────────────────────────────

    private int    studentId;
    private String name;
    private String course;
    private int    year;

    // ── TASK 2: CONSTRUCTOR INJECTION ───────────────────────────────────────
    //
    //  Spring uses this constructor when <constructor-arg> tags are defined
    //  in XML  OR  when @Value annotations are placed on constructor params.
    //
    //  IoC wires:  studentId → 1001
    //              name      → "Alice Johnson"
    //              course    → "Java Full Stack"
    //              year      → 2

    public Student(int studentId, String name, String course, int year) {
        this.studentId = studentId;
        this.name      = name;
        this.course    = course;
        this.year      = year;
    }

    // ── DEFAULT CONSTRUCTOR (required for Setter Injection) ─────────────────
    //
    //  Spring calls the no-arg constructor first, then calls setters.
    //  Without this, setter injection would fail.

    public Student() {
        // Spring needs this for setter-based DI
    }

    // ── TASK 3: SETTER INJECTION ─────────────────────────────────────────────
    //
    //  At minimum two setters are required (course and year).
    //  Spring calls these after object creation when <property> tags
    //  are defined in XML  OR  when @Value is placed on setters.

    public void setCourse(String course) {
        this.course = course;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Additional setters for full setter-injection support
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    // ── GETTERS ──────────────────────────────────────────────────────────────

    public int    getStudentId() { return studentId; }
    public String getName()      { return name; }
    public String getCourse()    { return course; }
    public int    getYear()      { return year; }

    // ── DISPLAY ──────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format(
            "Student { studentId=%-6d | name=%-20s | course=%-20s | year=%d }",
            studentId, name, course, year
        );
    }

    /** Pretty-print for console output */
    public void display(String label) {
        System.out.println("  ┌─ " + label);
        System.out.println("  │  Student ID  : " + studentId);
        System.out.println("  │  Name        : " + name);
        System.out.println("  │  Course      : " + course);
        System.out.println("  │  Year        : " + year);
        System.out.println("  └─────────────────────────────────────");
    }
}
