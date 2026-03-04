# Hibernate Retail Inventory System

> **Skill #2 — Hibernate CRUD with JPA Annotations**

A complete Java project implementing **Create, Read, Update, Delete** operations on a retail product inventory using **Hibernate ORM** and **JPA annotations**.

---

## Project Structure

```
hibernate-inventory/
├── pom.xml                                          ← Maven dependencies
└── src/
    └── main/
        ├── java/com/inventory/
        │   ├── entity/
        │   │   └── Product.java                     ← Task 1: Entity + ID strategies
        │   ├── dao/
        │   │   └── ProductDAO.java                  ← Tasks 3–6: CRUD operations
        │   ├── util/
        │   │   └── HibernateUtil.java               ← Task 2: SessionFactory
        │   └── main/
        │       └── MainApp.java                     ← Full demo runner
        └── resources/
            └── hibernate.cfg.xml                    ← Task 2: Hibernate config
```

---

## Tasks Implemented

| Task | Description | File |
|------|-------------|------|
| 1 | Product entity with JPA annotations | `Product.java` |
| 2 | Hibernate config + SessionFactory | `hibernate.cfg.xml`, `HibernateUtil.java` |
| 3 | Insert multiple product records | `ProductDAO.addMultipleProducts()` |
| 4 | Retrieve product by ID | `ProductDAO.getProductById()` |
| 5 | Update price and quantity | `ProductDAO.updatePrice()`, `updateQuantity()` |
| 6 | Delete discontinued product | `ProductDAO.deleteProduct()` |
| 7 | ID generation strategies | Comments in `Product.java` |
| 8 | GitHub repository | This repo |

---

## ID Generation Strategies (Task 7)

Open `Product.java` and switch between strategies:

| Strategy | Annotation | Observed IDs |
|----------|-----------|--------------|
| **IDENTITY** ✅ (default) | `@GeneratedValue(strategy = GenerationType.IDENTITY)` | 1, 2, 3, 4... |
| **AUTO** | `@GeneratedValue(strategy = GenerationType.AUTO)` | Uses hibernate_sequence |
| **SEQUENCE** | `@GeneratedValue(strategy = GenerationType.SEQUENCE, generator="product_seq")` | Starts at 100 (configurable) |
| **MANUAL** | Remove `@GeneratedValue` | Set with `product.setId(501)` |

---

## How to Run

### Prerequisites

- Java 11+
- Maven 3.6+
- No database installation needed (uses H2 in-memory DB)

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/YourUsername/hibernate-inventory.git
cd hibernate-inventory

# 2. Build the project
mvn clean package

# 3. Run the application
java -jar target/hibernate-inventory-1.0-SNAPSHOT.jar
```

### Switch to MySQL (Optional)

1. Create a database: `CREATE DATABASE inventorydb;`
2. Open `hibernate.cfg.xml`
3. Comment out the H2 block, uncomment the MySQL block
4. Set your `username` and `password`
5. In `pom.xml`, uncomment the MySQL dependency
6. Rebuild and run

---

## CRUD Operations Summary

```java
ProductDAO dao = new ProductDAO();

// INSERT
dao.addProduct(new Product("Laptop", "16GB RAM", 89999.00, 25));
dao.addMultipleProducts(productList);

// SELECT
Product p = dao.getProductById(1);
List<Product> all = dao.getAllProducts();
List<Product> results = dao.searchByName("laptop");

// UPDATE
dao.updatePrice(1, 84999.00);
dao.updateQuantity(2, 150);
dao.updatePriceAndQuantity(3, 2199.00, 100);  // HQL

// DELETE
dao.deleteProduct(8);        // by object load
dao.deleteByIdHQL(7);        // HQL bulk delete
```

---

## Technologies Used

| Technology | Version |
|-----------|---------|
| Java | 11 |
| Hibernate ORM | 5.6.15 |
| JPA | 2.2 |
| H2 Database | 2.2.224 |
| Maven | 3.6+ |

---

## Git Commands Used

```bash
git init
git add .
git commit -m "Initial commit: Hibernate Inventory CRUD project"
git branch -M main
git remote add origin https://github.com/YourUsername/hibernate-inventory.git
git push -u origin main
```
