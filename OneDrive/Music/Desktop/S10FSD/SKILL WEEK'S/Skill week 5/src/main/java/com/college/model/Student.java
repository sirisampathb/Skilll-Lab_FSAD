package com.college.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Task 2 — Student POJO with Certification object
 * Task 3 — @Component registers this bean with Spring
 * Task 4 — @Autowired injects the Certification bean automatically
 * ─────────────────────────────────────────────────────────────────────────
 *
 * HOW @Autowired WORKS:
 * ─────────────────────────────────────────────────────────────────────────
 *  1. Spring scans the package and finds @Component on both Student
 *     and Certification classes.
 *  2. Spring creates a Certification object and stores it in the IoC container.
 *  3. Spring then creates a Student object.
 *  4. When it sees @Autowired, Spring looks inside the container for a bean
 *     that matches the type (Certification).
 *  5. Spring injects that Certification bean into Student automatically —
 *     WITHOUT the developer ever writing: new Certification()
 *
 * THREE WAYS TO USE @Autowired (all shown below):
 * ─────────────────────────────────────────────────────────────────────────
 *  ● Field Injection      → @Autowired directly on the field (simplest)
 *  ● Constructor Injection→ @Autowired on the constructor (recommended)
 *  ● Setter Injection     → @Autowired on the setter method
 *
 * Only ONE mode is active at a time.
 * Switch between them by following the comments below.
 */
@Component
public class Student {

    // ── FIELDS ───────────────────────────────────────────────────────────────

    @Value("S-1001")
    private String id;

    @Value("Riya Sharma")
    private String name;

    @Value("Female")
    private String gender;

    // ── TASK 4: AUTOWIRED — choose ONE of the three modes below ─────────────


    // ════════════════════════════════════════════════════════════════════════
    // MODE A: FIELD INJECTION  (currently ACTIVE)
    // ════════════════════════════════════════════════════════════════════════
    //
    //  @Autowired placed directly on the field.
    //  Spring sets this field via reflection — no setter or constructor needed.
    //
    //  Pros  : Minimal code, easy to read
    //  Cons  : Cannot inject immutable (final) fields; harder to unit test
    //
    @Autowired
    private Certification certification;


    // ════════════════════════════════════════════════════════════════════════
    // MODE B: CONSTRUCTOR INJECTION  (uncomment to activate)
    // ════════════════════════════════════════════════════════════════════════
    //
    //  @Autowired on the constructor — Spring passes the Certification bean
    //  as a parameter when creating the Student object.
    //
    //  Pros  : Best practice; supports immutability (final fields); testable
    //  Cons  : Verbose when many dependencies exist
    //
    //  To activate:
    //    1. Comment out the field @Autowired above
    //    2. Comment out the default constructor
    //    3. Uncomment this block
    //
    /*
    @Autowired
    public Student(Certification certification) {
        this.certification = certification;
    }
    */


    // ════════════════════════════════════════════════════════════════════════
    // MODE C: SETTER INJECTION  (uncomment to activate)
    // ════════════════════════════════════════════════════════════════════════
    //
    //  @Autowired on the setter method — Spring calls setCertification()
    //  after creating the Student object via the no-arg constructor.
    //
    //  Pros  : Allows optional dependencies; can re-inject at runtime
    //  Cons  : Dependency not guaranteed at construction time
    //
    //  To activate:
    //    1. Comment out the field @Autowired above
    //    2. Uncomment this setter block
    //
    /*
    @Autowired
    public void setCertification(Certification certification) {
        this.certification = certification;
    }
    */


    // ── CONSTRUCTORS ─────────────────────────────────────────────────────────

    /** No-arg constructor — required for Field and Setter Injection */
    public Student() {}

    // ── GETTERS & SETTERS ────────────────────────────────────────────────────

    public String        getId()                         { return id; }
    public void          setId(String id)                { this.id = id; }

    public String        getName()                       { return name; }
    public void          setName(String name)            { this.name = name; }

    public String        getGender()                     { return gender; }
    public void          setGender(String gender)        { this.gender = gender; }

    public Certification getCertification()              { return certification; }
    // Setter used by Mode C — also available for manual use
    public void          setCertification(Certification c) { this.certification = c; }

    // ── DISPLAY ──────────────────────────────────────────────────────────────

    /** Task 7 — Print all student details including the Certification object */
    public void display(String label) {
        System.out.println("  ┌─ " + label);
        System.out.println("  │  Student ID   : " + id);
        System.out.println("  │  Name         : " + name);
        System.out.println("  │  Gender       : " + gender);
        System.out.println("  │  Certification:");
        if (certification != null) {
            certification.display();
        } else {
            System.out.println("       [NOT INJECTED]");
        }
        System.out.println("  └─────────────────────────────────────────────");
    }

    @Override
    public String toString() {
        return String.format(
            "Student { id='%s' | name='%s' | gender='%s' | certification=%s }",
            id, name, gender, certification);
    }
}
