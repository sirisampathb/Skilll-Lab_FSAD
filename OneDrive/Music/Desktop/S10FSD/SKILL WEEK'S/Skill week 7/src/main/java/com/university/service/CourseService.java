package com.university.service;

import com.university.exception.CourseNotFoundException;
import com.university.model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Task 2 — CourseService: Business Logic & In-Memory CRUD
 * ─────────────────────────────────────────────────────────────────────────
 * @Service marks this class as a Spring service component.
 * It is auto-detected by @ComponentScan and injected into the controller
 * via @Autowired (or constructor injection).
 *
 * All data is stored in an in-memory List<Course> — pre-loaded with
 * sample courses for immediate testing.
 *
 * CRUD methods:
 *   CREATE  → addCourse()
 *   READ    → getAllCourses(), getCourseById(), searchByTitle()
 *   UPDATE  → updateCourse()
 *   DELETE  → deleteCourse()
 */
@Service
public class CourseService {

    // ── In-Memory Data Store ─────────────────────────────────────────────────
    private final List<Course> courseStore = new ArrayList<>(Arrays.asList(
        new Course("CS101", "Introduction to Java",          "3 months",  15000.00),
        new Course("CS102", "Python for Data Science",       "4 months",  18000.00),
        new Course("CS103", "Web Development with React",    "3 months",  20000.00),
        new Course("CS104", "Spring Boot Microservices",     "5 months",  25000.00),
        new Course("CS105", "Database Design with MySQL",    "2 months",  12000.00),
        new Course("CS106", "Cloud Computing with AWS",      "6 months",  35000.00),
        new Course("CS107", "Machine Learning Fundamentals", "4 months",  22000.00),
        new Course("CS108", "DevOps and CI/CD Pipelines",    "3 months",  19000.00)
    ));

    // ── CREATE ───────────────────────────────────────────────────────────────

    /**
     * Add a new course to the store.
     *
     * Validates:
     *   - courseId must not be null or blank
     *   - courseId must be unique (no duplicate IDs)
     *   - fee must be non-negative
     *
     * @throws IllegalArgumentException if validation fails
     */
    public Course addCourse(Course course) {
        // Validate required fields
        if (course.getCourseId() == null || course.getCourseId().isBlank()) {
            throw new IllegalArgumentException("Course ID must not be empty.");
        }
        if (course.getTitle() == null || course.getTitle().isBlank()) {
            throw new IllegalArgumentException("Course title must not be empty.");
        }
        if (course.getFee() < 0) {
            throw new IllegalArgumentException("Course fee must not be negative.");
        }

        // Check for duplicate ID
        boolean exists = courseStore.stream()
                .anyMatch(c -> c.getCourseId().equalsIgnoreCase(course.getCourseId()));
        if (exists) {
            throw new IllegalArgumentException(
                "Course with ID '" + course.getCourseId() + "' already exists.");
        }

        courseStore.add(course);
        return course;
    }

    // ── READ ALL ─────────────────────────────────────────────────────────────

    /**
     * Retrieve all courses in the store.
     * Returns an empty list if no courses have been added.
     */
    public List<Course> getAllCourses() {
        return new ArrayList<>(courseStore);
    }

    // ── READ BY ID ───────────────────────────────────────────────────────────

    /**
     * Retrieve a single course by its courseId (case-insensitive).
     *
     * @throws CourseNotFoundException if no course matches the given ID
     */
    public Course getCourseById(String courseId) {
        return courseStore.stream()
                .filter(c -> c.getCourseId().equalsIgnoreCase(courseId))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException(courseId));
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────

    /**
     * Update an existing course identified by courseId.
     * Only non-null / non-blank fields in the incoming object are applied.
     *
     * @throws CourseNotFoundException  if the courseId does not exist
     * @throws IllegalArgumentException if the new fee is negative
     */
    public Course updateCourse(String courseId, Course updated) {
        Course existing = getCourseById(courseId);  // throws if not found

        if (updated.getTitle() != null && !updated.getTitle().isBlank()) {
            existing.setTitle(updated.getTitle());
        }
        if (updated.getDuration() != null && !updated.getDuration().isBlank()) {
            existing.setDuration(updated.getDuration());
        }
        if (updated.getFee() > 0) {
            existing.setFee(updated.getFee());
        } else if (updated.getFee() < 0) {
            throw new IllegalArgumentException("Fee must not be negative.");
        }

        return existing;
    }

    // ── DELETE ───────────────────────────────────────────────────────────────

    /**
     * Delete a course by courseId.
     *
     * @throws CourseNotFoundException if the courseId does not exist
     */
    public void deleteCourse(String courseId) {
        Course course = getCourseById(courseId);   // throws if not found
        courseStore.remove(course);
    }

    // ── SEARCH BY TITLE — Task 5 ─────────────────────────────────────────────

    /**
     * Filter courses whose title contains the given keyword (case-insensitive).
     * Returns an empty list if no matches found.
     *
     * @param title keyword to search within course titles
     */
    public List<Course> searchByTitle(String title) {
        if (title == null || title.isBlank()) {
            return new ArrayList<>(courseStore);
        }
        return courseStore.stream()
                .filter(c -> c.getTitle().toLowerCase()
                              .contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    // ── HELPER ───────────────────────────────────────────────────────────────

    public int getTotalCount() {
        return courseStore.size();
    }
}
