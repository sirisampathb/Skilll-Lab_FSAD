package com.university.model;

/**
 * Task 1 — Course Entity
 * ─────────────────────────────────────────────────────────────────────────
 * Represents a university course with all required fields.
 * Stored in-memory as a List<Course> managed by CourseService.
 *
 * Jackson automatically serializes/deserializes this to/from JSON:
 * {
 *   "courseId": "CS101",
 *   "title":    "Introduction to Java",
 *   "duration": "3 months",
 *   "fee":      15000.00
 * }
 */
public class Course {

    private String courseId;
    private String title;
    private String duration;
    private double fee;

    // ── Constructors ─────────────────────────────────────────────────────────

    public Course() {}

    public Course(String courseId, String title, String duration, double fee) {
        this.courseId = courseId;
        this.title    = title;
        this.duration = duration;
        this.fee      = fee;
    }

    // ── Getters & Setters ────────────────────────────────────────────────────

    public String getCourseId()               { return courseId; }
    public void   setCourseId(String courseId){ this.courseId = courseId; }

    public String getTitle()                  { return title; }
    public void   setTitle(String title)      { this.title = title; }

    public String getDuration()               { return duration; }
    public void   setDuration(String duration){ this.duration = duration; }

    public double getFee()                    { return fee; }
    public void   setFee(double fee)          { this.fee = fee; }

    @Override
    public String toString() {
        return String.format(
            "Course { id='%s', title='%s', duration='%s', fee=%.2f }",
            courseId, title, duration, fee);
    }
}
