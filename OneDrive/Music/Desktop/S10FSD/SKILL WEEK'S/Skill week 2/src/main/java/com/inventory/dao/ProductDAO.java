package com.inventory.dao;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * ProductDAO — Data Access Object
 * ─────────────────────────────────────────────────────────────────────
 * Implements all CRUD operations for the Product entity.
 *
 * Pattern: Open Session → Begin Transaction → Perform Operation
 *          → Commit → Close Session
 *          (On error → Rollback → Log → Rethrow)
 */
public class ProductDAO {

    // ── CREATE ───────────────────────────────────────────────────────────────

    /**
     * Task 3: Insert a single Product into the database.
     *
     * @param product the Product object to persist
     * @return generated product ID
     */
    public int addProduct(Product product) {
        Transaction transaction = null;
        int generatedId = 0;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // session.save() persists the object and returns the generated ID
            generatedId = (int) session.save(product);

            transaction.commit();
            System.out.println("  [INSERT] Product saved with ID: " + generatedId);

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  [ERROR] Failed to add product: " + e.getMessage());
            throw e;
        }

        return generatedId;
    }

    /**
     * Task 3: Insert multiple products in a single session for efficiency.
     *
     * @param products list of Product objects
     */
    public void addMultipleProducts(List<Product> products) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            for (int i = 0; i < products.size(); i++) {
                session.save(products.get(i));

                // Flush and clear every 20 records to avoid memory issues (batch processing)
                if (i % 20 == 0 && i > 0) {
                    session.flush();
                    session.clear();
                }
            }

            transaction.commit();
            System.out.println("  [INSERT] " + products.size() + " products inserted successfully.");

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  [ERROR] Bulk insert failed: " + e.getMessage());
            throw e;
        }
    }

    // ── READ ─────────────────────────────────────────────────────────────────

    /**
     * Task 4: Retrieve a product by its primary key (id).
     *
     * session.get() returns null if not found (safe — no exception).
     * session.load() throws ObjectNotFoundException if not found.
     *
     * @param id product ID to look up
     * @return Product object or null
     */
    public Product getProductById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Product product = session.get(Product.class, id);

            if (product != null) {
                System.out.println("  [SELECT] Found: " + product);
            } else {
                System.out.println("  [SELECT] No product found with ID: " + id);
            }

            return product;
        } catch (Exception e) {
            System.err.println("  [ERROR] Retrieve failed: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Retrieve all products in the database using HQL (Hibernate Query Language).
     *
     * @return list of all Product objects
     */
    public List<Product> getAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // HQL uses class name (Product), not table name (products)
            Query<Product> query = session.createQuery("FROM Product ORDER BY id", Product.class);
            List<Product> products = query.getResultList();

            System.out.println("  [SELECT ALL] Total products found: " + products.size());
            return products;

        } catch (Exception e) {
            System.err.println("  [ERROR] Retrieve all failed: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Search products by name (partial match, case-insensitive).
     *
     * @param keyword search term
     * @return list of matching products
     */
    public List<Product> searchByName(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Product> query = session.createQuery(
                "FROM Product WHERE LOWER(name) LIKE LOWER(:kw) ORDER BY name", Product.class);
            query.setParameter("kw", "%" + keyword + "%");

            List<Product> results = query.getResultList();
            System.out.println("  [SEARCH] '" + keyword + "' matched " + results.size() + " product(s).");
            return results;

        } catch (Exception e) {
            System.err.println("  [ERROR] Search failed: " + e.getMessage());
            throw e;
        }
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────

    /**
     * Task 5: Update the price of a product identified by id.
     *
     * @param id       product ID
     * @param newPrice new price value
     */
    public void updatePrice(int id, double newPrice) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Product product = session.get(Product.class, id);

            if (product != null) {
                double oldPrice = product.getPrice();
                product.setPrice(newPrice);

                // session.update() or simply modifying the object within a transaction
                // is enough — Hibernate detects dirty state and issues UPDATE SQL
                session.update(product);
                transaction.commit();

                System.out.printf("  [UPDATE] Product ID %d price: %.2f → %.2f%n",
                        id, oldPrice, newPrice);
            } else {
                transaction.rollback();
                System.out.println("  [UPDATE] Product ID " + id + " not found.");
            }

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  [ERROR] Update price failed: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Task 5: Update the quantity of a product identified by id.
     *
     * @param id          product ID
     * @param newQuantity new stock quantity
     */
    public void updateQuantity(int id, int newQuantity) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Product product = session.get(Product.class, id);

            if (product != null) {
                int oldQty = product.getQuantity();
                product.setQuantity(newQuantity);
                session.update(product);
                transaction.commit();

                System.out.printf("  [UPDATE] Product ID %d quantity: %d → %d%n",
                        id, oldQty, newQuantity);
            } else {
                transaction.rollback();
                System.out.println("  [UPDATE] Product ID " + id + " not found.");
            }

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  [ERROR] Update quantity failed: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Update both price AND quantity using HQL UPDATE query (efficient — no SELECT needed).
     *
     * @param id          product ID
     * @param newPrice    updated price
     * @param newQuantity updated quantity
     * @return number of rows affected
     */
    public int updatePriceAndQuantity(int id, double newPrice, int newQuantity) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // HQL bulk update — directly runs UPDATE SQL without loading the entity
            Query<?> query = session.createQuery(
                "UPDATE Product SET price = :price, quantity = :qty WHERE id = :id");
            query.setParameter("price", newPrice);
            query.setParameter("qty", newQuantity);
            query.setParameter("id", id);

            int rowsUpdated = query.executeUpdate();
            transaction.commit();

            System.out.printf("  [UPDATE HQL] Product ID %d → price=%.2f, qty=%d (%d row(s) updated)%n",
                    id, newPrice, newQuantity, rowsUpdated);
            return rowsUpdated;

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  [ERROR] HQL update failed: " + e.getMessage());
            throw e;
        }
    }

    // ── DELETE ───────────────────────────────────────────────────────────────

    /**
     * Task 6: Delete a discontinued product by its id.
     *
     * @param id product ID to remove
     */
    public void deleteProduct(int id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Product product = session.get(Product.class, id);

            if (product != null) {
                session.delete(product);
                transaction.commit();
                System.out.println("  [DELETE] Product ID " + id
                        + " ('" + product.getName() + "') deleted successfully.");
            } else {
                transaction.rollback();
                System.out.println("  [DELETE] Product ID " + id
                        + " not found — nothing deleted.");
            }

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  [ERROR] Delete failed: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Delete using HQL DELETE query (bulk delete without loading entity).
     *
     * @param id product ID
     * @return rows deleted
     */
    public int deleteByIdHQL(int id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Query<?> query = session.createQuery("DELETE FROM Product WHERE id = :id");
            query.setParameter("id", id);
            int rows = query.executeUpdate();

            transaction.commit();
            System.out.println("  [DELETE HQL] Rows deleted: " + rows);
            return rows;

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  [ERROR] HQL delete failed: " + e.getMessage());
            throw e;
        }
    }
}
