package com.institute.main;

import com.institute.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Task 4a — XML Configuration Main Class
 * Task 6  — Load the Spring IoC container
 * Task 7  — Retrieve beans and print injected values
 * ─────────────────────────────────────────────────────────────────────────
 * HOW XML-BASED IoC WORKS:
 *
 *  1. ClassPathXmlApplicationContext reads applicationContext.xml
 *  2. Spring parses every <bean> definition in the file
 *  3. For <constructor-arg>: Spring calls the matching constructor
 *  4. For <property>:        Spring calls no-arg constructor, then setters
 *  5. Beans are stored in the container (IoC container / BeanFactory)
 *  6. context.getBean("beanId") retrieves the fully-wired object
 *
 *  This is the Inversion of Control principle:
 *    - OLD WAY: new Student(1001, "Alice", "Java", 2)   ← developer controls
 *    - SPRING:  context.getBean("studentConstructor")   ← container controls
 */
public class XMLConfigMain {

    private static final String LINE  = "─".repeat(65);
    private static final String DLINE = "═".repeat(65);

    public static void main(String[] args) {

        System.out.println(DLINE);
        System.out.println("  SKILL 4 — Spring DI: XML Configuration Demo");
        System.out.println(DLINE);

        // ── TASK 6: Load the Spring IoC Container ────────────────────────
        //
        //  ClassPathXmlApplicationContext:
        //    - Reads the XML file from src/main/resources/
        //    - Parses bean definitions
        //    - Creates and wires all beans
        //    - Stores them in the container

        System.out.println("\n  Loading Spring IoC Container from: applicationContext.xml ...");

        ApplicationContext context =
            new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("  Container loaded successfully!\n");
        System.out.println(LINE);

        // ── TASK 7: Retrieve Beans and Print Injected Values ──────────────

        // ── Bean 1: Constructor Injection ─────────────────────────────────
        System.out.println("  [1] CONSTRUCTOR INJECTION (XML)");
        System.out.println("      Bean ID: studentConstructor");
        System.out.println("      Config:  <constructor-arg name=... value=...>\n");

        Student s1 = (Student) context.getBean("studentConstructor");
        s1.display("Constructor Injected Student");

        System.out.println();

        // ── Bean 2: Setter Injection ───────────────────────────────────────
        System.out.println("  [2] SETTER INJECTION (XML)");
        System.out.println("      Bean ID: studentSetter");
        System.out.println("      Config:  <property name=... value=...>\n");

        Student s2 = context.getBean("studentSetter", Student.class);
        s2.display("Setter Injected Student");

        System.out.println();

        // ── Bean 3: Mixed Injection ────────────────────────────────────────
        System.out.println("  [3] MIXED INJECTION — Constructor + Setter (XML)");
        System.out.println("      Bean ID: studentMixed");
        System.out.println("      Config:  <constructor-arg> + <property>\n");

        Student s3 = context.getBean("studentMixed", Student.class);
        s3.display("Mixed Injected Student");

        System.out.println();

        // ── Summary Table ──────────────────────────────────────────────────
        System.out.println(LINE);
        System.out.println("  SUMMARY: All Students Retrieved from XML Container");
        System.out.println(LINE);
        System.out.printf("  %-6s %-20s %-25s %-6s  %-20s%n",
            "ID", "Name", "Course", "Year", "Injection Type");
        System.out.println("  " + "-".repeat(83));
        System.out.printf("  %-6d %-20s %-25s %-6d  %-20s%n",
            s1.getStudentId(), s1.getName(), s1.getCourse(), s1.getYear(), "Constructor (XML)");
        System.out.printf("  %-6d %-20s %-25s %-6d  %-20s%n",
            s2.getStudentId(), s2.getName(), s2.getCourse(), s2.getYear(), "Setter (XML)");
        System.out.printf("  %-6d %-20s %-25s %-6d  %-20s%n",
            s3.getStudentId(), s3.getName(), s3.getCourse(), s3.getYear(), "Mixed (XML)");

        System.out.println();

        // ── IoC Concept Note ───────────────────────────────────────────────
        System.out.println(LINE);
        System.out.println("  IoC CONCEPT DEMONSTRATED:");
        System.out.println("  ● Without Spring: developer writes 'new Student(...)' manually");
        System.out.println("  ● With Spring:    container reads XML and creates objects");
        System.out.println("  ● DI (Constructor): values passed through constructor args");
        System.out.println("  ● DI (Setter):      values passed through setter methods");
        System.out.println("  ● Bean scope:       singleton by default (same object each time)");

        // Verify singleton — same bean retrieved twice should be same object
        Student s1Again = context.getBean("studentConstructor", Student.class);
        System.out.println("\n  Singleton check (same bean retrieved twice):");
        System.out.println("  s1 == s1Again → " + (s1 == s1Again)
            + "  (Spring returns the SAME instance)");

        // ── Close the container ────────────────────────────────────────────
        ((ClassPathXmlApplicationContext) context).close();
        System.out.println("\n  Container closed.");
        System.out.println(DLINE);
    }
}
