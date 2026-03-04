package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.dao.ProductHQLDao;
import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

import java.util.Arrays;
import java.util.List;

/**
 * HQLDemoApp — Skill 3: Advanced HQL Queries Demo
 * ─────────────────────────────────────────────────────────────────────
 * Extends the Skill 2 project by demonstrating:
 *   Task 2  : Insert 5–8 additional products
 *   Task 3  : Sort by price ASC / DESC
 *   Task 4  : Sort by quantity DESC
 *   Task 5  : Pagination (page 1 and page 2)
 *   Task 6  : COUNT, MIN, MAX, AVG, GROUP BY
 *   Task 7  : GROUP BY description
 *   Task 8  : WHERE price range filter
 *   Task 9  : LIKE patterns (starts, ends, contains, exact length)
 */
public class HQLDemoApp {

    private static final String SEP  = "\n" + "─".repeat(70);
    private static final String SEP2 = "═".repeat(70);

    public static void main(String[] args) {

        ProductDAO    basicDao = new ProductDAO();
        ProductHQLDao hqlDao   = new ProductHQLDao();

        System.out.println(SEP2);
        System.out.println("   SKILL 3 — Advanced HQL Queries: Sorting, Pagination & Aggregates");
        System.out.println(SEP2);

        // ── TASK 2: INSERT ADDITIONAL PRODUCTS ───────────────────────────
        section("TASK 2 — INSERT 8 ADDITIONAL PRODUCTS");

        List<Product> newProducts = Arrays.asList(
            // Original Skill 2 products (re-inserted for standalone demo)
            new Product("Laptop Pro 15",       "Electronics",   89999.00, 25),
            new Product("Wireless Mouse",       "Accessories",    1299.00, 150),
            new Product("USB-C Hub 7-in-1",     "Accessories",    2499.00, 80),
            new Product("Mechanical Keyboard",  "Accessories",    4599.00, 45),
            new Product("27\" Monitor",         "Electronics",   34999.00, 12),
            new Product("Webcam 1080p",         "Electronics",    3799.00, 60),
            // New products for Skill 3
            new Product("Gaming Headset",       "Accessories",    5999.00, 35),
            new Product("Laptop Bag 15\"",      "Accessories",    2199.00, 70),
            new Product("Portable SSD 1TB",     "Storage",        8499.00, 40),
            new Product("Bluetooth Speaker",    "Electronics",    3499.00, 55),
            new Product("Smart Watch",          "Electronics",   14999.00, 20),
            new Product("USB Flash Drive 64GB", "Storage",         599.00, 200),
            new Product("Mouse Pad XL",         "Accessories",     799.00, 120),
            new Product("Laptop Cooler",        "Accessories",    1599.00, 65)
        );

        basicDao.addMultipleProducts(newProducts);

        // Show all inserted products
        System.out.println("\n  All Products in Inventory:");
        printHeader();
        basicDao.getAllProducts().forEach(HQLDemoApp::printRow);

        // ── TASK 3a: SORT BY PRICE ASC ───────────────────────────────────
        section("TASK 3a — ALL PRODUCTS SORTED BY PRICE (LOW TO HIGH)");
        System.out.println("  HQL: FROM Product ORDER BY price ASC\n");
        printHeader();
        hqlDao.getAllSortedByPriceAsc().forEach(HQLDemoApp::printRow);

        // ── TASK 3b: SORT BY PRICE DESC ──────────────────────────────────
        section("TASK 3b — ALL PRODUCTS SORTED BY PRICE (HIGH TO LOW)");
        System.out.println("  HQL: FROM Product ORDER BY price DESC\n");
        printHeader();
        hqlDao.getAllSortedByPriceDesc().forEach(HQLDemoApp::printRow);

        // ── TASK 4: SORT BY QUANTITY DESC ────────────────────────────────
        section("TASK 4 — PRODUCTS SORTED BY QUANTITY (HIGHEST FIRST)");
        System.out.println("  HQL: FROM Product ORDER BY quantity DESC\n");
        printHeader();
        hqlDao.getAllSortedByQuantityDesc().forEach(HQLDemoApp::printRow);

        // ── TASK 5a: PAGINATION PAGE 1 ───────────────────────────────────
        section("TASK 5a — PAGINATION: FIRST 3 PRODUCTS (Page 1)");
        System.out.println("  HQL: FROM Product ORDER BY id");
        System.out.println("  setFirstResult(0) | setMaxResults(3)\n");
        printHeader();
        hqlDao.getFirstPage().forEach(HQLDemoApp::printRow);

        // ── TASK 5b: PAGINATION PAGE 2 ───────────────────────────────────
        section("TASK 5b — PAGINATION: NEXT 3 PRODUCTS (Page 2)");
        System.out.println("  HQL: FROM Product ORDER BY id");
        System.out.println("  setFirstResult(3) | setMaxResults(3)\n");
        printHeader();
        hqlDao.getSecondPage().forEach(HQLDemoApp::printRow);

        // Dynamic pages
        System.out.println("\n  Page 3 (records 7–9):");
        printHeader();
        hqlDao.getPage(3, 3).forEach(HQLDemoApp::printRow);

        // ── TASK 6a: COUNT ALL ────────────────────────────────────────────
        section("TASK 6 — AGGREGATE FUNCTIONS");
        System.out.println("  HQL: SELECT COUNT(p) FROM Product p");
        long totalProducts = hqlDao.countAllProducts();
        System.out.println("  Total products in database : " + totalProducts);

        // ── TASK 6b: COUNT IN STOCK ───────────────────────────────────────
        System.out.println(SEP);
        System.out.println("  HQL: SELECT COUNT(p) FROM Product p WHERE p.quantity > 0");
        long inStock = hqlDao.countInStockProducts();
        System.out.println("  Products with quantity > 0 : " + inStock);

        // ── TASK 6c: COUNT GROUPED BY DESCRIPTION ─────────────────────────
        System.out.println(SEP);
        System.out.println("  HQL: SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description\n");
        System.out.printf("  %-20s  %s%n", "Description", "Count");
        System.out.println("  " + "-".repeat(35));
        hqlDao.countByDescription().forEach(row ->
            System.out.printf("  %-20s  %d%n", row[0], (Long) row[1])
        );

        // ── TASK 6d: MIN / MAX PRICE ──────────────────────────────────────
        System.out.println(SEP);
        System.out.println("  HQL: SELECT MIN(p.price), MAX(p.price), AVG(p.price), SUM(p.price) FROM Product p\n");
        Object[] stats = hqlDao.getPriceStats();
        System.out.printf("  Minimum Price  : ₹ %10.2f%n", (Double) stats[0]);
        System.out.printf("  Maximum Price  : ₹ %10.2f%n", (Double) stats[1]);
        System.out.printf("  Average Price  : ₹ %10.2f%n", (Double) stats[2]);
        System.out.printf("  Total Value    : ₹ %10.2f%n", (Double) stats[3]);

        // ── TASK 7: GROUP BY DESCRIPTION ─────────────────────────────────
        section("TASK 7 — GROUP BY DESCRIPTION");
        System.out.println("  HQL: SELECT p.description, COUNT(p), AVG(p.price) FROM Product p");
        System.out.println("       GROUP BY p.description ORDER BY COUNT(p) DESC\n");
        System.out.printf("  %-20s  %-8s  %s%n", "Description", "Count", "Avg Price");
        System.out.println("  " + "-".repeat(45));
        hqlDao.groupByDescription().forEach(row ->
            System.out.printf("  %-20s  %-8d  ₹ %.2f%n",
                row[0], (Long) row[1], (Double) row[2])
        );

        // ── TASK 8: WHERE PRICE RANGE ─────────────────────────────────────
        section("TASK 8 — WHERE: FILTER BY PRICE RANGE");

        System.out.println("  HQL: FROM Product p WHERE p.price BETWEEN :min AND :max ORDER BY p.price");
        System.out.println("  Range: ₹1,000 – ₹5,000\n");
        printHeader();
        hqlDao.getProductsByPriceRange(1000, 5000).forEach(HQLDemoApp::printRow);

        System.out.println("\n  Products above ₹10,000:");
        printHeader();
        hqlDao.getProductsAbovePrice(10000).forEach(HQLDemoApp::printRow);

        // ── TASK 9: LIKE PATTERNS ─────────────────────────────────────────
        section("TASK 9 — LIKE PATTERNS");

        // 9a: Starts with
        System.out.println("  9a. STARTS WITH 'La'");
        System.out.println("      HQL: WHERE LOWER(p.name) LIKE LOWER('La%')\n");
        hqlDao.getProductsNameStartsWith("La").forEach(p ->
            System.out.println("      → " + p.getName()));

        System.out.println();
        System.out.println("  9a. STARTS WITH 'Wire'");
        hqlDao.getProductsNameStartsWith("Wire").forEach(p ->
            System.out.println("      → " + p.getName()));

        // 9b: Ends with
        System.out.println(SEP);
        System.out.println("  9b. ENDS WITH 'er'");
        System.out.println("      HQL: WHERE LOWER(p.name) LIKE LOWER('%er')\n");
        hqlDao.getProductsNameEndsWith("er").forEach(p ->
            System.out.println("      → " + p.getName()));

        System.out.println();
        System.out.println("  9b. ENDS WITH 'GB'");
        hqlDao.getProductsNameEndsWith("GB").forEach(p ->
            System.out.println("      → " + p.getName()));

        // 9c: Contains
        System.out.println(SEP);
        System.out.println("  9c. CONTAINS 'key' (case-insensitive)");
        System.out.println("      HQL: WHERE LOWER(p.name) LIKE LOWER('%key%')\n");
        hqlDao.getProductsNameContains("key").forEach(p ->
            System.out.println("      → " + p.getName()));

        System.out.println();
        System.out.println("  9c. CONTAINS 'top'");
        hqlDao.getProductsNameContains("top").forEach(p ->
            System.out.println("      → " + p.getName()));

        System.out.println();
        System.out.println("  9c. CONTAINS 'S' (broad match)");
        hqlDao.getProductsNameContains("S").forEach(p ->
            System.out.println("      → " + p.getName()));

        // 9d: Exact length
        System.out.println(SEP);
        System.out.println("  9d. EXACT NAME LENGTH = 9 characters");
        System.out.println("      HQL: WHERE p.name LIKE '_________' (9 underscores)\n");
        List<Product> exactLen9 = hqlDao.getProductsNameExactLength(9);
        if (exactLen9.isEmpty()) {
            System.out.println("      (no products with exactly 9-char names)");
        } else {
            exactLen9.forEach(p -> System.out.println("      → '" + p.getName() + "' (" + p.getName().length() + " chars)"));
        }

        System.out.println();
        System.out.println("  9d. EXACT NAME LENGTH = 12 characters");
        List<Product> exactLen12 = hqlDao.getProductsNameExactLength(12);
        if (exactLen12.isEmpty()) {
            System.out.println("      (no products with exactly 12-char names)");
        } else {
            exactLen12.forEach(p -> System.out.println("      → '" + p.getName() + "' (" + p.getName().length() + " chars)"));
        }

        // Bonus: combined filter
        System.out.println(SEP);
        System.out.println("  BONUS — Name contains 'a', price ≤ ₹3,000:");
        System.out.println("          HQL: WHERE LOWER(name) LIKE '%a%' AND price <= :maxPrice\n");
        hqlDao.searchByNameAndMaxPrice("a", 3000).forEach(p ->
            System.out.printf("      → %-26s ₹ %.2f%n", p.getName(), p.getPrice()));

        // Shutdown
        System.out.println(SEP);
        HibernateUtil.shutdown();
        System.out.println(SEP2);
        System.out.println("   Skill 3 Demo Complete.");
        System.out.println(SEP2);
    }

    // ── Helpers ─────────────────────────────────────────────────────────────

    private static void section(String title) {
        System.out.println(SEP);
        System.out.println("  " + title);
        System.out.println(SEP);
    }

    private static void printHeader() {
        System.out.printf("  %-4s %-25s %11s %6s   %-20s%n",
                "ID", "Name", "Price (₹)", "Qty", "Description");
        System.out.println("  " + "-".repeat(72));
    }

    private static void printRow(Product p) {
        System.out.printf("  %-4d %-25s %11.2f %6d   %-20s%n",
                p.getId(), p.getName(), p.getPrice(),
                p.getQuantity(), p.getDescription());
    }
}
