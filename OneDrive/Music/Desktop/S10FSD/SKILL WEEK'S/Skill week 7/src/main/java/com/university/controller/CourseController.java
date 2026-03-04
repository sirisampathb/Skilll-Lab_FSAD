package com.university.controller;

import com.university.exception.CourseNotFoundException;
import com.university.model.Course;
import com.university.response.ApiResponse;
import com.university.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CourseController — Tasks 3, 4, 5
 * ─────────────────────────────────────────────────────────────────────────
 * REST controller exposing all CRUD endpoints for Course management.
 *
 * ResponseEntity<T> allows full control over:
 *   ● Response body  (the ApiResponse<T> payload)
 *   ● HTTP status    (200 OK, 201 CREATED, 404 NOT_FOUND, 400 BAD_REQUEST...)
 *   ● Headers        (optional, e.g. Location header on POST)
 *
 * BASE URL: http://localhost:8080/courses
 *
 * ┌────────────────────────────────┬────────┬────────┬────────────────────┐
 * │ URL                            │ Method │ Status │ Task               │
 * ├────────────────────────────────┼────────┼────────┼────────────────────┤
 * │ /courses                       │ GET    │ 200    │ Task 3 — get all   │
 * │ /courses/{id}                  │ GET    │ 200/404│ Task 3 — get one   │
 * │ /courses                       │ POST   │ 201/400│ Task 3 — create    │
 * │ /courses/{id}                  │ PUT    │ 200/404│ Task 3 — update    │
 * │ /courses/{id}                  │ DELETE │ 200/404│ Task 3 — delete    │
 * │ /courses/search/{title}        │ GET    │ 200/404│ Task 5 — search    │
 * └────────────────────────────────┴────────┴────────┴────────────────────┘
 */
@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    // Constructor injection (best practice over field @Autowired)
    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // ════════════════════════════════════════════════════════════════════════
    // Task 3 — GET ALL COURSES
    // GET /courses
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Retrieve all courses in the system.
     *
     * ResponseEntity.ok() → HTTP 200 OK with body
     *
     * SUCCESS (200 OK):
     * {
     *   "success": true,
     *   "message": "8 course(s) found.",
     *   "data": [ { ... }, { ... } ]
     * }
     *
     * EMPTY (200 OK):
     * {
     *   "success": true,
     *   "message": "No courses available in the system.",
     *   "data": []
     * }
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            return ResponseEntity.ok(
                ApiResponse.success("No courses available in the system.", courses));
        }

        return ResponseEntity.ok(
            ApiResponse.success(courses.size() + " course(s) found.", courses));
    }

    // ════════════════════════════════════════════════════════════════════════
    // Task 3 — GET COURSE BY ID
    // GET /courses/{id}
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Retrieve a single course by its courseId.
     *
     * SUCCESS (200 OK):
     * { "success": true, "message": "Course found.", "data": { ... } }
     *
     * INVALID — Task 4c (404 NOT_FOUND):
     * { "success": false, "message": "Course with ID 'CS999' not found." }
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable String id) {
        try {
            Course course = courseService.getCourseById(id);
            return ResponseEntity.ok(
                ApiResponse.success("Course found.", course));

        } catch (CourseNotFoundException e) {
            // Task 4c — 404 NOT_FOUND
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // Task 3 — CREATE COURSE
    // POST /courses
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Add a new course. Accepts a JSON body and validates all fields.
     *
     * Request body:
     * {
     *   "courseId":  "CS109",
     *   "title":     "Kotlin for Android",
     *   "duration":  "3 months",
     *   "fee":       17000
     * }
     *
     * SUCCESS — Task 4a (201 CREATED):
     * {
     *   "success": true,
     *   "message": "Course 'Kotlin for Android' added successfully.",
     *   "data": { ... }
     * }
     *
     * INVALID — Task 4b (400 BAD_REQUEST):
     * {
     *   "success": false,
     *   "message": "Course with ID 'CS109' already exists."
     * }
     */
    @PostMapping
    public ResponseEntity<ApiResponse<Course>> addCourse(@RequestBody Course course) {
        try {
            Course saved = courseService.addCourse(course);
            // Task 4a — 201 CREATED
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(
                        "Course '" + saved.getTitle() + "' added successfully.", saved));

        } catch (IllegalArgumentException e) {
            // Task 4b — 400 BAD_REQUEST
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // Task 3 — UPDATE COURSE
    // PUT /courses/{id}
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Update an existing course. Only provided (non-null) fields are changed.
     *
     * Request body (partial update is supported):
     * {
     *   "title":    "Java SE 17 Advanced",
     *   "fee":      17500
     * }
     *
     * SUCCESS (200 OK):
     * {
     *   "success": true,
     *   "message": "Course 'CS101' updated successfully.",
     *   "data": { ... updated course ... }
     * }
     *
     * NOT FOUND (404):
     * { "success": false, "message": "Course with ID 'CS999' not found." }
     *
     * BAD REQUEST (400):
     * { "success": false, "message": "Fee must not be negative." }
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(
            @PathVariable String id,
            @RequestBody Course updatedCourse) {
        try {
            Course updated = courseService.updateCourse(id, updatedCourse);
            return ResponseEntity.ok(
                ApiResponse.success("Course '" + id + "' updated successfully.", updated));

        } catch (CourseNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // Task 3 — DELETE COURSE
    // DELETE /courses/{id}
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Delete a course by courseId. Removes it permanently from the store.
     *
     * SUCCESS (200 OK):
     * { "success": true, "message": "Course 'CS101' deleted successfully." }
     *
     * NOT FOUND (404):
     * { "success": false, "message": "Course with ID 'CS999' not found." }
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCourse(@PathVariable String id) {
        try {
            courseService.deleteCourse(id);
            return ResponseEntity.ok(
                ApiResponse.success("Course '" + id + "' deleted successfully."));

        } catch (CourseNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // Task 5 — SEARCH BY TITLE
    // GET /courses/search/{title}
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Search courses whose title contains the given keyword (case-insensitive).
     *
     * Example: GET /courses/search/java
     * Matches: "Introduction to Java", "Head First Java", ...
     *
     * FOUND (200 OK):
     * {
     *   "success": true,
     *   "message": "2 course(s) found matching 'java'.",
     *   "data": [ { ... }, { ... } ]
     * }
     *
     * NOT FOUND (404):
     * {
     *   "success": false,
     *   "message": "No courses found matching title: 'blockchain'."
     * }
     */
    @GetMapping("/search/{title}")
    public ResponseEntity<ApiResponse<List<Course>>> searchByTitle(
            @PathVariable String title) {

        List<Course> results = courseService.searchByTitle(title);

        if (results.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(
                        "No courses found matching title: '" + title + "'."));
        }

        return ResponseEntity.ok(
            ApiResponse.success(
                results.size() + " course(s) found matching '" + title + "'.",
                results));
    }

    // ════════════════════════════════════════════════════════════════════════
    // BONUS — COUNT ENDPOINT
    // GET /courses/count
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Returns the total number of courses currently in the system.
     * Useful for dashboard or pagination metadata.
     */
    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Integer>> getCourseCount() {
        int count = courseService.getTotalCount();
        return ResponseEntity.ok(
            ApiResponse.success("Total courses in system: " + count, count));
    }
}
