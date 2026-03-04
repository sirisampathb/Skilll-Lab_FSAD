package com.university.exception;

/**
 * CourseNotFoundException
 * ─────────────────────────────────────────────────────────────────────────
 * Thrown by CourseService when a requested course ID does not exist.
 * Caught by CourseController to return 404 NOT_FOUND ResponseEntity.
 */
public class CourseNotFoundException extends RuntimeException {

    private final String courseId;

    public CourseNotFoundException(String courseId) {
        super("Course with ID '" + courseId + "' not found.");
        this.courseId = courseId;
    }

    public String getCourseId() {
        return courseId;
    }
}
