package com.inventory.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

/**
 * HibernateUtil
 * ─────────────────────────────────────────────────────────────────────
 * Provides a single shared SessionFactory for the entire application.
 * SessionFactory is thread-safe and expensive to create — build once.
 * Session objects are lightweight and opened per operation.
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    // Static block runs once when the class is first loaded
    static {
        try {
            // Load configuration from hibernate.cfg.xml
            Configuration configuration = new Configuration().configure("hibernate.cfg.xml");

            // Build the service registry from the configuration
            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties())
                    .build();

            // Build the SessionFactory
            sessionFactory = configuration.buildSessionFactory(serviceRegistry);

            System.out.println("=================================================");
            System.out.println("  Hibernate SessionFactory initialized.");
            System.out.println("=================================================");

        } catch (Exception e) {
            System.err.println("ERROR: Failed to initialize Hibernate SessionFactory!");
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }

    /**
     * Returns the shared SessionFactory instance.
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    /**
     * Closes the SessionFactory — call once on application shutdown.
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("Hibernate SessionFactory closed.");
        }
    }
}
