package com.institute.main;

/**
 * CombinedMain — Runs Both XML and Annotation Demos Together
 * ─────────────────────────────────────────────────────────────────────────
 * Entry point that demonstrates the full Skill 4 lab:
 *   ► Part A: XML Configuration   (ClassPathXmlApplicationContext)
 *   ► Part B: Annotation Config   (AnnotationConfigApplicationContext)
 */
public class CombinedMain {

    public static void main(String[] args) throws Exception {

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║      SKILL 4 — Spring Core: DI & IoC Complete Demo          ║");
        System.out.println("║      Constructor Injection + Setter Injection                ║");
        System.out.println("║      XML Config  +  Annotation Config                       ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println();

        System.out.println("  ▶ Running PART A: XML-Based Configuration...\n");
        XMLConfigMain.main(args);

        System.out.println("\n");

        System.out.println("  ▶ Running PART B: Annotation-Based Configuration...\n");
        AnnotationConfigMain.main(args);

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║  All tasks complete. Both IoC containers demonstrated.      ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }
}
