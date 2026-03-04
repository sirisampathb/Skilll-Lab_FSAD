# Spring Autowiring — College Student System

> **Skill 5 — Spring @Autowired: Field, Constructor & Setter Injection**  
> XML ComponentScan + Java @ComponentScan configuration

---

## Project Structure

```
spring-autowire/
├── pom.xml
└── src/main/
    ├── java/com/college/
    │   ├── model/
    │   │   ├── Certification.java       ← Task 1, 3: @Component + @Value
    │   │   └── Student.java             ← Task 2, 3, 4: @Component + @Autowired
    │   ├── config/
    │   │   └── AppConfig.java           ← Task 5b: @Configuration + @ComponentScan
    │   └── main/
    │       └── CollegeApp.java          ← Task 6, 7: Load container + print beans
    └── resources/
        └── applicationContext.xml       ← Task 5a: XML component-scan config
```

---

## Task Mapping

| Task | Description | File |
|------|-------------|------|
| 1 | Certification class (id, name, dateOfCompletion) | `Certification.java` |
| 2 | Student class with Certification object field | `Student.java` |
| 3 | @Component on both classes | `Student.java`, `Certification.java` |
| 4 | @Autowired (Field / Constructor / Setter) | `Student.java` |
| 5a | XML component scan config | `applicationContext.xml` |
| 5b | Java @Configuration + @ComponentScan | `AppConfig.java` |
| 6 | Load ApplicationContext (both types) | `CollegeApp.java` |
| 7 | Retrieve Student bean, print all details | `CollegeApp.java` |
| 8 | GitHub repository | This repo |

---

## @Autowired — Three Injection Modes

Open `Student.java` and switch between the three modes:

### Mode A — Field Injection (currently active)
```java
@Autowired
private Certification certification;
```

### Mode B — Constructor Injection (recommended)
```java
@Autowired
public Student(Certification certification) {
    this.certification = certification;
}
```

### Mode C — Setter Injection
```java
@Autowired
public void setCertification(Certification certification) {
    this.certification = certification;
}
```

---

## Configuration: XML vs Java

### Task 5a — XML (`applicationContext.xml`)
```xml
<context:annotation-config/>
<context:component-scan base-package="com.college.model"/>
```

### Task 5b — Java (`AppConfig.java`)
```java
@Configuration
@ComponentScan(basePackages = "com.college.model")
public class AppConfig { }
```

Both produce the same result — Spring discovers `@Component` classes,
creates objects, and wires `@Autowired` dependencies automatically.

---

## How Spring Resolves @Autowired

```
1. Scan com.college.model
2. Find @Component on Certification → create Certification bean
3. Find @Component on Student       → create Student bean
4. See @Autowired on certification field
5. Look for bean of type Certification in container
6. Found → inject into Student.certification
7. Developer never writes: new Certification()
```

---

## How to Run

```bash
# Clone & build
git clone https://github.com/YourUsername/spring-autowire.git
cd spring-autowire
mvn clean package

# Run
java -cp target/spring-autowire-1.0-SNAPSHOT.jar com.college.main.CollegeApp
```

---

## Technologies

| Technology | Version |
|-----------|---------|
| Java | 11 |
| Spring Core / Context / Beans | 5.3.30 |
| Maven | 3.6+ |

---

## Push to GitHub

```bash
git init
git add .
git commit -m "Skill 5: Spring @Autowired — Field, Constructor, Setter injection"
git branch -M main
git remote add origin https://github.com/YourUsername/spring-autowire.git
git push -u origin main
```
