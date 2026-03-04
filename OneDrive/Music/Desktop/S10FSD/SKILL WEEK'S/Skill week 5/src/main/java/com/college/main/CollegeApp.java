package com.college.main;

import com.college.config.AppConfig;
import com.college.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Task 6 — Load the Spring IoC Container
 * Task 7 — Retrieve the Student bean and print all details
 * ─────────────────────────────────────────────────────────────────────────
 *
 * This class demonstrates both configuration approaches:
 *   ► Part A — XML config    (applicationContext.xml)
 *   ► Part B — Java config   (AppConfig.java with @ComponentScan)
 *
 * In both cases:
 *   - Spring finds @Component on Student and Certification
 *   - Spring creates both objects and places them in the IoC container
 *   - Spring sees @Autowired on Student.certification
 *   - Spring injects the Certification bean into Student AUTOMATICALLY
 *   - Developer never writes: new Certification()
 *
 * This is Dependency Injection + Inversion of Control in action.
 */
public class CollegeApp {

    private static final String LINE  = "─".repeat(60);
    private static final String DLINE = "═".repeat(60);

    public static void main(String[] args) {

        System.out.println(DLINE);
        System.out.println("  SKILL 5 — Spring @Autowired: DI with Component Scan");
        System.out.println(DLINE);

        // ════════════════════════════════════════════════════════════════
        // PART A: XML-BASED COMPONENT SCAN
        // Task 5a, Task 6 — ClassPathXmlApplicationContext
        // ════════════════════════════════════════════════════════════════

        System.out.println("\n  PART A — XML Configuration (applicationContext.xml)");
        System.out.println(LINE);
        System.out.println("  Container: ClassPathXmlApplicationContext");
        System.out.println("  Scan tag:  <context:component-scan base-package='com.college.model'/>\n");

        // Task 6 — Load the IoC container from XML
        ApplicationContext xmlContext =
            new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("  IoC container loaded from XML.\n");

        // Task 7 — Retrieve the Student bean and print all details
        Student studentFromXml = xmlContext.getBean("student", Student.class);
        studentFromXml.display("Student (from XML Container)");

        // Show that Certification was autowired — NOT created manually
        System.out.println("\n  @Autowired verification:");
        System.out.println("  certification != null → "
            + (studentFromXml.getCertification() != null));
        System.out.println("  Injected by Spring, NOT by 'new Certification()'");

        ((ClassPathXmlApplicationContext) xmlContext).close();
        System.out.println("\n  XML container closed.");

        // ════════════════════════════════════════════════════════════════
        // PART B: JAVA-BASED @ComponentScan
        // Task 5b, Task 6 — AnnotationConfigApplicationContext
        // ════════════════════════════════════════════════════════════════

        System.out.println("\n\n  PART B — Java Configuration (@Configuration + @ComponentScan)");
        System.out.println(LINE);
        System.out.println("  Container: AnnotationConfigApplicationContext");
        System.out.println("  Scan ann:  @ComponentScan(basePackages = 'com.college.model')\n");

        // Task 6 — Load the IoC container from Java config class
        AnnotationConfigApplicationContext javaContext =
            new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("  IoC container loaded from AppConfig.class.\n");

        // Task 7 — Retrieve the Student bean and print all details
        Student studentFromJava = javaContext.getBean("student", Student.class);
        studentFromJava.display("Student (from Java @ComponentScan Container)");

        // Show Certification was autowired
        System.out.println("\n  @Autowired verification:");
        System.out.println("  certification != null → "
            + (studentFromJava.getCertification() != null));
        System.out.println("  Injected by Spring, NOT by 'new Certification()'");

        javaContext.close();
        System.out.println("\n  Java container closed.");

        // ════════════════════════════════════════════════════════════════
        // CONCEPT SUMMARY
        // ════════════════════════════════════════════════════════════════

        System.out.println("\n" + DLINE);
        System.out.println("  @Autowired INJECTION MODES — Quick Reference");
        System.out.println(DLINE);
        System.out.println();
        System.out.printf("  %-22s %-16s %-20s%n", "Mode", "Where Placed", "Status");
        System.out.println("  " + "-".repeat(60));
        System.out.printf("  %-22s %-16s %-20s%n",
            "Field Injection",       "on the field",    "ACTIVE (current)");
        System.out.printf("  %-22s %-16s %-20s%n",
            "Constructor Injection", "on constructor",  "Uncomment in Student.java");
        System.out.printf("  %-22s %-16s %-20s%n",
            "Setter Injection",      "on setter method","Uncomment in Student.java");
        System.out.println();
        System.out.println("  XML vs Java Config:");
        System.out.println("  ● XML:  <context:component-scan base-package='...'>");
        System.out.println("  ● Java: @ComponentScan(basePackages = '...')");
        System.out.println("  ● Both produce identical results in the container");
        System.out.println();
        System.out.println("  IoC Principle:");
        System.out.println("  ● OLD: Student s = new Student(); s.cert = new Certification();");
        System.out.println("  ● NEW: Student s = context.getBean(Student.class);");
        System.out.println("         // Spring created AND wired everything automatically");

        System.out.println(DLINE);
    }
}
