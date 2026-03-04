package com.inventory.dao;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

/**
 * ProductHQLDao — Advanced HQL Queries (Skill 3)
 * ─────────────────────────────────────────────────────────────────────
 * Covers:
 *   Task 3  : Sorting by price (ASC / DESC)
 *   Task 4  : Sorting by quantity (highest first)
 *   Task 5  : Pagination (first 3, next 3)
 *   Task 6  : Aggregate functions (COUNT, MIN, MAX, GROUP BY)
 *   Task 7  : GROUP BY description
 *   Task 8  : WHERE — price range filter
 *   Task 9  : LIKE patterns (starts-with, ends-with, contains, length)
 */
public class ProductHQLDao {

    // ────────────────────────────────────────────────────────────────────────
    // TASK 3a — Sort by Price ASCENDING
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Retrieves all products ordered by price from lowest to highest.
     * HQL: FROM Product ORDER BY price ASC
     */
    public List<Product> getAllSortedByPriceAsc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 3b — Sort by Price DESCENDING
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Retrieves all products ordered by price from highest to lowest.
     * HQL: FROM Product ORDER BY price DESC
     */
    public List<Product> getAllSortedByPriceDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product ORDER BY price DESC", Product.class);
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 4 — Sort by Quantity (Highest First)
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Retrieves all products ordered by quantity, highest stock first.
     * HQL: FROM Product ORDER BY quantity DESC
     */
    public List<Product> getAllSortedByQuantityDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product ORDER BY quantity DESC", Product.class);
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 5a — Pagination: First 3 Products
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Returns the first page of products (records 1–3).
     *
     * setFirstResult(0)  → start from index 0 (first record)
     * setMaxResults(3)   → return at most 3 records
     *
     * HQL: FROM Product ORDER BY id
     */
    public List<Product> getFirstPage() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product ORDER BY id", Product.class);
            query.setFirstResult(0);   // offset
            query.setMaxResults(3);    // limit
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 5b — Pagination: Next 3 Products (Page 2)
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Returns the second page of products (records 4–6).
     *
     * setFirstResult(3)  → skip first 3 records
     * setMaxResults(3)   → return next 3
     */
    public List<Product> getSecondPage() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product ORDER BY id", Product.class);
            query.setFirstResult(3);
            query.setMaxResults(3);
            return query.getResultList();
        }
    }

    /**
     * Generic pagination — pass any page number and page size.
     *
     * @param pageNumber 1-based page number (1 = first page)
     * @param pageSize   number of records per page
     */
    public List<Product> getPage(int pageNumber, int pageSize) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product ORDER BY id", Product.class);
            query.setFirstResult((pageNumber - 1) * pageSize);
            query.setMaxResults(pageSize);
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 6a — Aggregate: Count ALL Products
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Returns total number of products in the table.
     * HQL: SELECT COUNT(p) FROM Product p
     */
    public long countAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(p) FROM Product p", Long.class);
            return query.uniqueResult();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 6b — Aggregate: Count Products with Quantity > 0
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Counts products that are currently in stock (quantity > 0).
     * HQL: SELECT COUNT(p) FROM Product p WHERE p.quantity > 0
     */
    public long countInStockProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class);
            return query.uniqueResult();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 6c — Aggregate: Count Products Grouped by Description
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Groups products by their description and counts how many fall in each group.
     * Returns Object[] rows: [description, count]
     *
     * HQL: SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description
     */
    public List<Object[]> countByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT p.description, COUNT(p) FROM Product p " +
                "GROUP BY p.description ORDER BY COUNT(p) DESC",
                Object[].class);
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 6d — Aggregate: MIN and MAX Price
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Finds the minimum (lowest) price across all products.
     * HQL: SELECT MIN(p.price) FROM Product p
     */
    public double getMinPrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Double> query = session.createQuery(
                "SELECT MIN(p.price) FROM Product p", Double.class);
            return query.uniqueResult();
        }
    }

    /**
     * Finds the maximum (highest) price across all products.
     * HQL: SELECT MAX(p.price) FROM Product p
     */
    public double getMaxPrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Double> query = session.createQuery(
                "SELECT MAX(p.price) FROM Product p", Double.class);
            return query.uniqueResult();
        }
    }

    /**
     * Returns min price, max price, avg price, and total sum in one query.
     * HQL: SELECT MIN, MAX, AVG, SUM FROM Product p
     */
    public Object[] getPriceStats() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT MIN(p.price), MAX(p.price), AVG(p.price), SUM(p.price) " +
                "FROM Product p",
                Object[].class);
            return query.uniqueResult();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 7 — GROUP BY Description
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Groups products by description, showing count and average price per group.
     * HQL: SELECT p.description, COUNT(p), AVG(p.price) FROM Product p GROUP BY p.description
     *
     * Returns Object[] rows: [description, count, avgPrice]
     */
    public List<Object[]> groupByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT p.description, COUNT(p), AVG(p.price) " +
                "FROM Product p " +
                "GROUP BY p.description " +
                "ORDER BY COUNT(p) DESC",
                Object[].class);
            return query.getResultList();
        }
    }

    /**
     * GROUP BY with HAVING — only groups with more than 1 product.
     * HQL: ... GROUP BY p.description HAVING COUNT(p) > 1
     */
    public List<Object[]> groupByDescriptionHaving() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT p.description, COUNT(p) " +
                "FROM Product p " +
                "GROUP BY p.description " +
                "HAVING COUNT(p) >= 1 " +
                "ORDER BY COUNT(p) DESC",
                Object[].class);
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 8 — WHERE: Filter by Price Range
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Retrieves products where price is between minPrice and maxPrice (inclusive).
     * Uses named parameters (:min, :max) to prevent SQL injection.
     *
     * HQL: FROM Product p WHERE p.price BETWEEN :min AND :max ORDER BY p.price
     */
    public List<Product> getProductsByPriceRange(double minPrice, double maxPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.price BETWEEN :min AND :max " +
                "ORDER BY p.price ASC",
                Product.class);
            query.setParameter("min", minPrice);
            query.setParameter("max", maxPrice);
            return query.getResultList();
        }
    }

    /**
     * Retrieves products above a minimum price threshold.
     * HQL: FROM Product p WHERE p.price > :minPrice ORDER BY p.price
     */
    public List<Product> getProductsAbovePrice(double minPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.price > :minPrice ORDER BY p.price ASC",
                Product.class);
            query.setParameter("minPrice", minPrice);
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 9a — LIKE: Names Starting With a Prefix
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Finds products whose name starts with the given prefix.
     * Pattern: 'prefix%'
     *
     * HQL: FROM Product p WHERE p.name LIKE :pattern
     * Example: prefix="Lap" matches "Laptop Pro 15", "Laptop Stand"
     */
    public List<Product> getProductsNameStartsWith(String prefix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product p WHERE LOWER(p.name) LIKE LOWER(:pattern) ORDER BY p.name",
                Product.class);
            query.setParameter("pattern", prefix + "%");
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 9b — LIKE: Names Ending With a Suffix
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Finds products whose name ends with the given suffix.
     * Pattern: '%suffix'
     *
     * Example: suffix="Mouse" matches "Wireless Mouse", "Gaming Mouse"
     */
    public List<Product> getProductsNameEndsWith(String suffix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product p WHERE LOWER(p.name) LIKE LOWER(:pattern) ORDER BY p.name",
                Product.class);
            query.setParameter("pattern", "%" + suffix);
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 9c — LIKE: Names Containing a Substring
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Finds products whose name contains the given keyword anywhere.
     * Pattern: '%keyword%'
     *
     * Example: keyword="key" matches "Mechanical Keyboard", "Keypad Mini"
     */
    public List<Product> getProductsNameContains(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product p WHERE LOWER(p.name) LIKE LOWER(:pattern) ORDER BY p.name",
                Product.class);
            query.setParameter("pattern", "%" + keyword + "%");
            return query.getResultList();
        }
    }

    // ────────────────────────────────────────────────────────────────────────
    // TASK 9d — LIKE: Names With Exact Character Length
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Finds products whose name has exactly the specified number of characters.
     * Uses underscore '_' wildcards — each '_' represents exactly one character.
     *
     * Example: length=5 → pattern "_ _ _ _ _" matches "Mouse", "Cable"
     * HQL: FROM Product p WHERE p.name LIKE :pattern
     */
    public List<Product> getProductsNameExactLength(int length) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Build a pattern of exactly 'length' underscores: e.g., "_____" for 5
            String pattern = "_".repeat(length);

            Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern ORDER BY p.name",
                Product.class);
            query.setParameter("pattern", pattern);
            return query.getResultList();
        }
    }

    /**
     * Bonus: Combined LIKE + WHERE — filter by price AND name pattern.
     *
     * @param keyword  substring to search in name
     * @param maxPrice upper price limit
     */
    public List<Product> searchByNameAndMaxPrice(String keyword, double maxPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                "FROM Product p WHERE LOWER(p.name) LIKE LOWER(:kw) " +
                "AND p.price <= :maxPrice ORDER BY p.price",
                Product.class);
            query.setParameter("kw", "%" + keyword + "%");
            query.setParameter("maxPrice", maxPrice);
            return query.getResultList();
        }
    }
}
