package com.college.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Task 5b — Java Configuration class with @Configuration and @ComponentScan
 * ─────────────────────────────────────────────────────────────────────────
 * This class is the Java-based alternative to applicationContext.xml.
 * It tells Spring exactly where to scan for @Component classes.
 *
 * ┌─────────────────────┬────────────────────────────────────────────────────┐
 * │ Annotation          │ XML Equivalent                                     │
 * ├─────────────────────┼────────────────────────────────────────────────────┤
 * │ @Configuration      │ <beans> root element in XML                        │
 * │ @ComponentScan(...) │ <context:component-scan base-package="..."/>       │
 * └─────────────────────┴────────────────────────────────────────────────────┘
 *
 * HOW IT WORKS:
 *  1. AnnotationConfigApplicationContext reads this class
 *  2. Sees @ComponentScan → scans "com.college.model"
 *  3. Finds @Component on Student and Certification
 *  4. Creates both beans and stores them in the IoC container
 *  5. Processes @Autowired on Student → injects Certification
 *  6. Processes @Value on each field  → injects literal values
 */
@Configuration
@ComponentScan(basePackages = "com.college.model")
public class AppConfig {
    /*
     * No @Bean methods needed here!
     *
     * @ComponentScan handles discovery automatically.
     * Spring finds Student and Certification via @Component,
     * creates them, and wires them via @Autowired — all without
     * a single manual bean declaration in this file.
     *
     * You would add @Bean methods here ONLY if:
     *   - The class is a third-party class (cannot add @Component)
     *   - You need custom initialization logic
     *   - You want multiple instances of the same type
     */
}
