# Hibernate Retail Inventory System

> **Skill 2 + Skill 3 — Hibernate CRUD & Advanced HQL Queries**

## Project Structure

```
hibernate-inventory/
├── pom.xml
└── src/main/
    ├── java/com/inventory/
    │   ├── entity/Product.java            ← Entity + ID strategies
    │   ├── dao/ProductDAO.java            ← Skill 2: CRUD
    │   ├── dao/ProductHQLDao.java         ← Skill 3: Advanced HQL
    │   ├── util/HibernateUtil.java        ← SessionFactory
    │   └── main/
    │       ├── MainApp.java               ← Skill 2 runner
    │       └── HQLDemoApp.java            ← Skill 3 runner
    └── resources/hibernate.cfg.xml
```

## Skill 3 — HQL Tasks

| Task | Feature | HQL Example |
|------|---------|-------------|
| 3a | Sort price ASC | `FROM Product ORDER BY price ASC` |
| 3b | Sort price DESC | `FROM Product ORDER BY price DESC` |
| 4 | Sort qty DESC | `FROM Product ORDER BY quantity DESC` |
| 5a | Page 1 (first 3) | `setFirstResult(0); setMaxResults(3)` |
| 5b | Page 2 (next 3) | `setFirstResult(3); setMaxResults(3)` |
| 6a | COUNT all | `SELECT COUNT(p) FROM Product p` |
| 6b | COUNT in stock | `WHERE p.quantity > 0` |
| 6c | COUNT by group | `GROUP BY p.description` |
| 6d | MIN/MAX price | `SELECT MIN(p.price), MAX(p.price)` |
| 7 | GROUP BY | `GROUP BY p.description` |
| 8 | Price range | `WHERE p.price BETWEEN :min AND :max` |
| 9a | LIKE starts | `LIKE 'La%'` |
| 9b | LIKE ends | `LIKE '%er'` |
| 9c | LIKE contains | `LIKE '%key%'` |
| 9d | LIKE exact len | `LIKE '_________'` (9 chars) |

## How to Run

```bash
mvn clean package

# Skill 2 - CRUD
java -cp target/hibernate-inventory-1.0-SNAPSHOT.jar com.inventory.main.MainApp

# Skill 3 - HQL Demo
java -cp target/hibernate-inventory-1.0-SNAPSHOT.jar com.inventory.main.HQLDemoApp
```

## Push to GitHub

```bash
git init
git add .
git commit -m "Add Skill 3: Advanced HQL — sorting, pagination, aggregates, LIKE"
git branch -M main
git remote add origin https://github.com/YourUsername/hibernate-inventory.git
git push -u origin main
```
