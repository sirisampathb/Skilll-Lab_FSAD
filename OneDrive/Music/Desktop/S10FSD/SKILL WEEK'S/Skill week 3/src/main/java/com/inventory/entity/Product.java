package com.inventory.entity;

import javax.persistence.*;

/**
 * Product Entity — mapped to the "products" table in the database.
 *
 * ID Generation Strategies (Task 7):
 * ─────────────────────────────────────────────────────────────────
 *  Strategy      | Annotation                          | Behaviour
 * ───────────────┼─────────────────────────────────────┼──────────────────────────────────────
 *  AUTO          | @GeneratedValue(strategy=AUTO)       | Hibernate picks best strategy for DB
 *  IDENTITY      | @GeneratedValue(strategy=IDENTITY)   | DB auto-increment column (MySQL, H2)
 *  SEQUENCE      | @GeneratedValue(strategy=SEQUENCE,   | DB sequence object (PostgreSQL, Oracle)
 *                |   generator="product_seq")           |
 *  TABLE         | @GeneratedValue(strategy=TABLE)      | Hibernate-managed table for IDs
 *  MANUAL        | No @GeneratedValue                   | Developer sets ID explicitly
 * ─────────────────────────────────────────────────────────────────
 *
 * Currently using: IDENTITY  (change as needed to observe different key values)
 */
@Entity
@Table(name = "products")
public class Product {

    // ── PRIMARY KEY ─────────────────────────────────────────────────────────

    @Id
    @Column(name = "product_id")

    // ── STRATEGY 1: IDENTITY (active) ──────────────────────────────────────
    //  DB generates the ID using auto-increment. Works with H2 and MySQL.
    //  IDs: 1, 2, 3, 4 ...
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    // ── STRATEGY 2: AUTO ───────────────────────────────────────────────────
    //  Hibernate auto-selects the best strategy based on the database.
    //  IDs may start high (e.g., 1, 2, 3) or use a sequence table.
    //  @GeneratedValue(strategy = GenerationType.AUTO)

    // ── STRATEGY 3: SEQUENCE ───────────────────────────────────────────────
    //  Uses a DB sequence object. Best for PostgreSQL and Oracle.
    //  IDs: 1, 2, 3 ... (increment defined in SequenceGenerator)
    //  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    //  @SequenceGenerator(name = "product_seq", sequenceName = "PRODUCT_SEQUENCE",
    //                     initialValue = 100, allocationSize = 1)

    // ── STRATEGY 4: MANUAL ─────────────────────────────────────────────────
    //  No @GeneratedValue — you set the ID yourself: product.setId(101)
    //  Remove both @GeneratedValue and @SequenceGenerator lines above.

    private int id;

    // ── FIELDS ──────────────────────────────────────────────────────────────

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    // ── CONSTRUCTORS ─────────────────────────────────────────────────────────

    /** Default constructor required by Hibernate */
    public Product() {}

    /** Full constructor (id excluded — auto-generated) */
    public Product(String name, String description, double price, int quantity) {
        this.name        = name;
        this.description = description;
        this.price       = price;
        this.quantity    = quantity;
    }

    // ── GETTERS & SETTERS ────────────────────────────────────────────────────

    public int getId()                   { return id; }
    public void setId(int id)            { this.id = id; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public String getDescription()              { return description; }
    public void setDescription(String desc)     { this.description = desc; }

    public double getPrice()                    { return price; }
    public void setPrice(double price)          { this.price = price; }

    public int getQuantity()                    { return quantity; }
    public void setQuantity(int quantity)       { this.quantity = quantity; }

    // ── toString ─────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format(
            "Product { id=%-3d | name=%-25s | price=%8.2f | qty=%-4d | desc=%s }",
            id, name, price, quantity, description
        );
    }
}
