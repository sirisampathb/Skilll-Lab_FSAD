package com.institute.annotation;

import com.institute.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Task 4b — Annotation Configuration: POJO class with Spring Annotations
 * ─────────────────────────────────────────────────────────────────────────
 * This class uses Spring annotations to inject values without any XML.
 *
 * Key Annotations Used:
 * ┌──────────────────────┬──────────────────────────────────────────────────┐
 * │ @Component           │ Marks class as a Spring-managed bean.            │
 * │                      │ Spring auto-detects it during component scan.    │
 * ├──────────────────────┼──────────────────────────────────────────────────┤
 * │ @Value("...")        │ Injects a literal value into a field or param.   │
 * │                      │ Supports Spring Expression Language (SpEL).      │
 * └──────────────────────┴──────────────────────────────────────────────────┘
 *
 * Constructor Injection with @Value:
 *   - @Value placed on each constructor parameter
 *   - Spring calls this constructor and injects the values directly
 *
 * Setter Injection with @Value:
 *   - @Value placed on the setter method parameter
 *   - Spring calls the setter after object creation
 */
@Component("studentAnnotation")
public class StudentAnnotated {

    private int    studentId;
    private String name;
    private String course;
    private int    year;

    // ── CONSTRUCTOR INJECTION via @Value ────────────────────────────────────
    //
    //  Spring calls this constructor and injects each @Value literal.
    //  The bean id is "studentAnnotation" (set in @Component above).

    public StudentAnnotated(
            @Value("2001") int    studentId,
            @Value("Diana Patel") String name,
            @Value("Spring Framework") String course,
            @Value("2") int    year) {

        this.studentId = studentId;
        this.name      = name;
        this.course    = course;
        this.year      = year;
    }

    // ── SETTER INJECTION via @Value ─────────────────────────────────────────
    //
    //  These setters are called by Spring after construction.
    //  @Value on the setter parameter overrides the constructor value.
    //  (Uncomment @Value lines to enable setter injection for those fields.)

    // @Value("Spring Boot Advanced")       // ← uncomment to override via setter
    public void setCourse(String course) {
        this.course = course;
    }

    // @Value("3")                           // ← uncomment to override via setter
    public void setYear(int year) {
        this.year = year;
    }

    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setName(String name)        { this.name = name; }

    // ── GETTERS ──────────────────────────────────────────────────────────────

    public int    getStudentId() { return studentId; }
    public String getName()      { return name; }
    public String getCourse()    { return course; }
    public int    getYear()      { return year; }

    /** Convert to shared Student model for uniform display */
    public Student toStudent() {
        return new Student(studentId, name, course, year);
    }

    @Override
    public String toString() {
        return String.format(
            "StudentAnnotated { id=%-6d | name=%-20s | course=%-22s | year=%d }",
            studentId, name, course, year
        );
    }
}
