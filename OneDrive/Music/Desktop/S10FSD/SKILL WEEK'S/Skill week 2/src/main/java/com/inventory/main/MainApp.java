package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

import java.util.Arrays;
import java.util.List;

/**
 * MainApp — Retail Inventory System Demo
 * ─────────────────────────────────────────────────────────────────────
 * Demonstrates all CRUD operations (Tasks 1–8):
 *   Task 1: Product entity (see Product.java)
 *   Task 2: Hibernate config (see hibernate.cfg.xml)
 *   Task 3: Insert multiple products
 *   Task 4: Retrieve product by ID
 *   Task 5: Update price and quantity
 *   Task 6: Delete discontinued product
 *   Task 7: ID generation strategies (see Product.java comments)
 */
public class MainApp {

    // Separator line for clean console output
    private static final String SEP  = "\n" + "─".repeat(65);
    private static final String SEP2 = "═".repeat(65);

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        System.out.println(SEP2);
        System.out.println("   RETAIL INVENTORY SYSTEM — Hibernate CRUD Demo");
        System.out.println(SEP2);

        // ── TASK 3: INSERT MULTIPLE PRODUCTS ─────────────────────────────
        section("TASK 3 — INSERT MULTIPLE PRODUCTS");

        List<Product> products = Arrays.asList(
            new Product("Laptop Pro 15",      "15-inch laptop, 16GB RAM, 512GB SSD",  89999.00, 25),
            new Product("Wireless Mouse",     "Ergonomic, 2.4GHz, 3-year battery",     1299.00, 150),
            new Product("USB-C Hub 7-in-1",   "HDMI, USB3, SD card, PD charging",      2499.00, 80),
            new Product("Mechanical Keyboard","TKL, Cherry MX Blue, RGB backlit",      4599.00, 45),
            new Product("27\" Monitor",       "4K IPS, 144Hz, HDR400, USB-C",        34999.00, 12),
            new Product("Webcam 1080p",       "Full HD, built-in mic, auto-focus",     3799.00, 60),
            new Product("Laptop Stand",       "Aluminium, adjustable height",          1899.00, 90),
            new Product("HDMI Cable 2m",      "HDMI 2.1, 8K@60Hz support",              599.00, 200)
        );

        dao.addMultipleProducts(products);

        // ── TASK 4: RETRIEVE PRODUCT BY ID ───────────────────────────────
        section("TASK 4 — RETRIEVE PRODUCT BY ID");

        System.out.println("  Fetching product with ID = 1:");
        Product p1 = dao.getProductById(1);

        System.out.println("\n  Fetching product with ID = 4:");
        Product p4 = dao.getProductById(4);

        System.out.println("\n  Fetching product with ID = 99 (does not exist):");
        dao.getProductById(99);

        // Show all products
        System.out.println(SEP);
        System.out.println("  ALL PRODUCTS IN INVENTORY:");
        System.out.println(SEP);
        List<Product> all = dao.getAllProducts();
        all.forEach(p -> System.out.println("  " + p));

        // ── TASK 5: UPDATE PRICE AND QUANTITY ────────────────────────────
        section("TASK 5 — UPDATE PRICE & QUANTITY");

        System.out.println("  5a. Update price of 'Laptop Pro 15' (ID=1) to 84999.00:");
        dao.updatePrice(1, 84999.00);

        System.out.println("\n  5b. Update quantity of 'Wireless Mouse' (ID=2) to 200:");
        dao.updateQuantity(2, 200);

        System.out.println("\n  5c. Update BOTH price and quantity of 'USB-C Hub' (ID=3) using HQL:");
        dao.updatePriceAndQuantity(3, 2199.00, 100);

        System.out.println("\n  Verifying updates:");
        dao.getProductById(1);
        dao.getProductById(2);
        dao.getProductById(3);

        // ── TASK 6: DELETE DISCONTINUED PRODUCT ──────────────────────────
        section("TASK 6 — DELETE DISCONTINUED PRODUCT");

        System.out.println("  Deleting 'HDMI Cable 2m' (ID=8) — discontinued:");
        dao.deleteProduct(8);

        System.out.println("\n  Attempting to delete ID=99 (non-existent):");
        dao.deleteProduct(99);

        System.out.println("\n  Deleting 'Laptop Stand' (ID=7) using HQL DELETE:");
        dao.deleteByIdHQL(7);

        // Show final inventory
        System.out.println(SEP);
        System.out.println("  FINAL INVENTORY AFTER UPDATES & DELETIONS:");
        System.out.println(SEP);
        List<Product> finalList = dao.getAllProducts();
        System.out.printf("  %-4s %-26s %10s %6s   %s%n",
                "ID", "Name", "Price", "Qty", "Description");
        System.out.println("  " + "-".repeat(75));
        finalList.forEach(p -> System.out.printf(
                "  %-4d %-26s %10.2f %6d   %s%n",
                p.getId(), p.getName(), p.getPrice(),
                p.getQuantity(), p.getDescription()));

        // ── TASK 7: ID GENERATION STRATEGY NOTE ──────────────────────────
        section("TASK 7 — ID GENERATION STRATEGIES");
        System.out.println("  Current strategy: IDENTITY (auto-increment by DB)");
        System.out.println("  IDs assigned: 1, 2, 3, 4, 5, 6, 7, 8");
        System.out.println();
        System.out.println("  To try other strategies, open Product.java and:");
        System.out.println("  ● Comment out @GeneratedValue(strategy = IDENTITY)");
        System.out.println("  ● Uncomment AUTO, SEQUENCE, or MANUAL section");
        System.out.println("  ● Rebuild: mvn clean package && java -jar target/*.jar");
        System.out.println();
        System.out.println("  Observed difference:");
        System.out.println("  ● IDENTITY  → IDs: 1, 2, 3 (set by DB column)");
        System.out.println("  ● AUTO      → IDs may use a hibernate_sequence table");
        System.out.println("  ● SEQUENCE  → IDs start at initialValue (e.g., 100, 101)");
        System.out.println("  ● MANUAL    → You control: product.setId(501)");

        // ── SEARCH DEMO ───────────────────────────────────────────────────
        section("BONUS — SEARCH BY NAME");
        System.out.println("  Searching for products matching 'wire':");
        dao.searchByName("wire");

        // Shutdown Hibernate
        System.out.println(SEP);
        HibernateUtil.shutdown();
        System.out.println(SEP2);
        System.out.println("  Application complete.");
        System.out.println(SEP2);
    }

    private static void section(String title) {
        System.out.println(SEP);
        System.out.println("  " + title);
        System.out.println(SEP);
    }
}
