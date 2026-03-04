package com.institute.main;

import com.institute.annotation.StudentAnnotated;
import com.institute.config.AppConfig;
import com.institute.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Task 4b — Annotation Configuration Main Class
 * Task 6  — Load the Spring IoC container
 * Task 7  — Retrieve beans and print injected values
 * ─────────────────────────────────────────────────────────────────────────
 * HOW ANNOTATION-BASED IoC WORKS:
 *
 *  1. AnnotationConfigApplicationContext reads AppConfig.class
 *  2. Spring scans the package specified in @ComponentScan
 *  3. Finds all classes annotated with @Component, @Service, @Repository
 *  4. Reads @Value annotations for literal injection
 *  5. Reads @Bean methods in @Configuration classes
 *  6. Wires and stores all beans in the container
 *  7. getBean() retrieves the fully-configured object
 *
 *  XML vs Annotation comparison:
 * ┌──────────────────────┬────────────────────┬────────────────────────────┐
 * │ Feature              │ XML Config         │ Annotation Config          │
 * ├──────────────────────┼────────────────────┼────────────────────────────┤
 * │ Container class      │ ClassPathXmlAC     │ AnnotationConfigAC         │
 * │ Bean definition      │ <bean>             │ @Component / @Bean         │
 * │ Constructor DI       │ <constructor-arg>  │ @Value on constructor param│
 * │ Setter DI            │ <property>         │ @Value on setter param     │
 * │ Component scan       │ <context:scan>     │ @ComponentScan             │
 * │ Config file          │ applicationContext │ AppConfig.java             │
 * └──────────────────────┴────────────────────┴────────────────────────────┘
 */
public class AnnotationConfigMain {

    private static final String LINE  = "─".repeat(65);
    private static final String DLINE = "═".repeat(65);

    public static void main(String[] args) {

        System.out.println(DLINE);
        System.out.println("  SKILL 4 — Spring DI: Annotation Configuration Demo");
        System.out.println(DLINE);

        // ── TASK 6: Load the Spring IoC Container ────────────────────────
        //
        //  AnnotationConfigApplicationContext:
        //    - Reads AppConfig.class (marked with @Configuration)
        //    - Scans packages for @Component classes
        //    - Builds and wires all beans

        System.out.println("\n  Loading Spring IoC Container from: AppConfig.class ...");

        ApplicationContext context =
            new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("  Container loaded successfully!\n");
        System.out.println(LINE);

        // ── TASK 7: Retrieve Beans and Print Injected Values ──────────────

        // ── Bean 1: @Component + @Value Constructor Injection ─────────────
        System.out.println("  [1] CONSTRUCTOR INJECTION (@Component + @Value)");
        System.out.println("      Bean ID: studentAnnotation");
        System.out.println("      Defined: @Component(\"studentAnnotation\") in StudentAnnotated.java");
        System.out.println("      Values:  @Value(\"2001\"), @Value(\"Diana Patel\"), ...\n");

        StudentAnnotated sa = context.getBean("studentAnnotation", StudentAnnotated.class);
        sa.toStudent().display("@Component + @Value Constructor Injected");

        System.out.println();

        // ── Bean 2: @Bean + Constructor Injection ─────────────────────────
        System.out.println("  [2] CONSTRUCTOR INJECTION (@Bean in @Configuration)");
        System.out.println("      Bean ID: studentByConstructor");
        System.out.println("      Defined: @Bean in AppConfig.java → new Student(3001, ...)\n");

        Student s2 = context.getBean("studentByConstructor", Student.class);
        s2.display("@Bean Constructor Injected Student");

        System.out.println();

        // ── Bean 3: @Bean + Setter Injection ──────────────────────────────
        System.out.println("  [3] SETTER INJECTION (@Bean in @Configuration)");
        System.out.println("      Bean ID: studentBySetter");
        System.out.println("      Defined: @Bean in AppConfig.java → student.setCourse(), setYear()\n");

        Student s3 = context.getBean("studentBySetter", Student.class);
        s3.display("@Bean Setter Injected Student");

        System.out.println();

        // ── Bean 4: @Bean + Mixed Injection ───────────────────────────────
        System.out.println("  [4] MIXED INJECTION (@Bean — Constructor + Setter)");
        System.out.println("      Bean ID: studentMixedAnnotation");
        System.out.println("      Defined: @Bean in AppConfig.java → constructor then setters\n");

        Student s4 = context.getBean("studentMixedAnnotation", Student.class);
        s4.display("@Bean Mixed Injected Student");

        System.out.println();

        // ── Summary Table ──────────────────────────────────────────────────
        System.out.println(LINE);
        System.out.println("  SUMMARY: All Students from Annotation Container");
        System.out.println(LINE);
        System.out.printf("  %-6s %-20s %-28s %-4s  %-25s%n",
            "ID", "Name", "Course", "Yr", "Injection Type");
        System.out.println("  " + "-".repeat(89));

        Student[] all = { sa.toStudent(), s2, s3, s4 };
        String[]  types = {
            "@Value Constructor",
            "@Bean Constructor",
            "@Bean Setter",
            "@Bean Mixed"
        };
        for (int i = 0; i < all.length; i++) {
            System.out.printf("  %-6d %-20s %-28s %-4d  %-25s%n",
                all[i].getStudentId(), all[i].getName(),
                all[i].getCourse(), all[i].getYear(), types[i]);
        }

        System.out.println();

        // ── Annotation Summary ─────────────────────────────────────────────
        System.out.println(LINE);
        System.out.println("  ANNOTATION SUMMARY:");
        System.out.println("  ● @Configuration   → marks class as Spring bean config file");
        System.out.println("  ● @ComponentScan   → tells Spring which package to scan");
        System.out.println("  ● @Component       → marks class as auto-detected Spring bean");
        System.out.println("  ● @Bean            → declares a method's return value as a bean");
        System.out.println("  ● @Value(\"...\")    → injects literal value into field / param");

        // ── Close ──────────────────────────────────────────────────────────
        ((AnnotationConfigApplicationContext) context).close();
        System.out.println("\n  Container closed.");
        System.out.println(DLINE);
    }
}
