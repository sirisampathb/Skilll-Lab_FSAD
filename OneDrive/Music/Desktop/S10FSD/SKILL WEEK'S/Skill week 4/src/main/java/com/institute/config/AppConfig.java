package com.institute.config;

import com.institute.model.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Task 4b — Annotation Configuration: Java-based Spring Config
 * ─────────────────────────────────────────────────────────────────────────
 * Replaces applicationContext.xml entirely using Java annotations.
 *
 * Key Annotations:
 * ┌─────────────────────┬───────────────────────────────────────────────────┐
 * │ @Configuration      │ Tells Spring: "This class defines beans."         │
 * │                     │ Equivalent to <beans> root tag in XML.            │
 * ├─────────────────────┼───────────────────────────────────────────────────┤
 * │ @ComponentScan      │ Tells Spring where to scan for @Component classes.│
 * │                     │ Equivalent to <context:component-scan> in XML.    │
 * ├─────────────────────┼───────────────────────────────────────────────────┤
 * │ @Bean               │ Declares a bean — Spring manages the returned     │
 * │                     │ object. Equivalent to <bean id="..." class="..."> │
 * └─────────────────────┴───────────────────────────────────────────────────┘
 */
@Configuration
@ComponentScan(basePackages = "com.institute.annotation")
public class AppConfig {

    // ── BEAN 1: Constructor Injection ────────────────────────────────────────
    //
    //  Method name "studentByConstructor" becomes the bean ID.
    //  Values are passed directly to the constructor — this is
    //  the Java-config equivalent of <constructor-arg> in XML.

    @Bean
    public Student studentByConstructor() {
        // Spring calls new Student(id, name, course, year)
        return new Student(3001, "Ethan Clark", "Microservices with Spring Boot", 3);
    }


    // ── BEAN 2: Setter Injection ──────────────────────────────────────────────
    //
    //  Create the object with the no-arg constructor,
    //  then explicitly call setters — equivalent to <property> tags in XML.

    @Bean
    public Student studentBySetter() {
        Student student = new Student();           // no-arg constructor
        student.setStudentId(3002);                // setter injection
        student.setName("Fatima Noor");
        student.setCourse("React & Node.js");      // Task 3 setter
        student.setYear(1);                        // Task 3 setter
        return student;
    }


    // ── BEAN 3: Mixed Injection ───────────────────────────────────────────────
    //
    //  Constructor sets id and name; setters override course and year.

    @Bean
    public Student studentMixedAnnotation() {
        Student student = new Student(3003, "Grace Kim", "Placeholder", 0);
        student.setCourse("Cybersecurity Fundamentals");   // setter overrides
        student.setYear(2);
        return student;
    }
}
