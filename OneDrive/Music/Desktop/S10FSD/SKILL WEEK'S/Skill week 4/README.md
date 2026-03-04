# Spring Student DI Project

> **Skill 4 — Spring Core: Constructor Injection & Setter Injection**  
> XML Configuration + Annotation-based Configuration

---

## Project Structure

```
spring-student/
├── pom.xml
└── src/main/
    ├── java/com/institute/
    │   ├── model/
    │   │   └── Student.java                  ← Task 1, 2, 3: POJO + Constructor + Setters
    │   ├── annotation/
    │   │   └── StudentAnnotated.java         ← Task 4b: @Component + @Value
    │   ├── config/
    │   │   └── AppConfig.java                ← Task 4b, 5: @Configuration + @Bean
    │   └── main/
    │       ├── XMLConfigMain.java            ← Task 4a, 6, 7: XML container runner
    │       ├── AnnotationConfigMain.java     ← Task 4b, 6, 7: Annotation container runner
    │       └── CombinedMain.java             ← Runs both demos together
    └── resources/
        └── applicationContext.xml            ← Task 4a, 5: XML bean definitions
```

---

## Task Mapping

| Task | Description | File(s) |
|------|-------------|---------|
| 1 | Student class with all 4 fields | `Student.java` |
| 2 | Constructor accepting all fields | `Student.java` |
| 3 | Setter methods for course and year | `Student.java` |
| 4a | XML config — POJO + XML + Main | `Student.java`, `applicationContext.xml`, `XMLConfigMain.java` |
| 4b | Annotation config — POJO + Config + Main | `StudentAnnotated.java`, `AppConfig.java`, `AnnotationConfigMain.java` |
| 5 | Spring configuration file | `applicationContext.xml` + `AppConfig.java` |
| 6 | Load Spring IoC container | `XMLConfigMain.java`, `AnnotationConfigMain.java` |
| 7 | Retrieve bean and print values | Both Main classes |
| 8 | Push to GitHub | This repo |

---

## Injection Types Demonstrated

### XML Configuration (`applicationContext.xml`)

```xml
<!-- Constructor Injection -->
<bean id="studentConstructor" class="com.institute.model.Student">
    <constructor-arg name="studentId" value="1001" type="int"/>
    <constructor-arg name="name"      value="Alice Johnson"/>
    <constructor-arg name="course"    value="Java Full Stack"/>
    <constructor-arg name="year"      value="2" type="int"/>
</bean>

<!-- Setter Injection -->
<bean id="studentSetter" class="com.institute.model.Student">
    <property name="studentId" value="1002"/>
    <property name="name"      value="Bob Martinez"/>
    <property name="course"    value="Python Data Science"/>
    <property name="year"      value="3"/>
</bean>
```

### Annotation Configuration (`AppConfig.java` + `StudentAnnotated.java`)

```java
// @Component + @Value (Constructor Injection)
@Component("studentAnnotation")
public class StudentAnnotated {
    public StudentAnnotated(
        @Value("2001") int studentId,
        @Value("Diana Patel") String name,
        @Value("Spring Framework") String course,
        @Value("2") int year) { ... }
}

// @Bean + Constructor Injection
@Bean
public Student studentByConstructor() {
    return new Student(3001, "Ethan Clark", "Microservices", 3);
}

// @Bean + Setter Injection
@Bean
public Student studentBySetter() {
    Student s = new Student();
    s.setCourse("React & Node.js");   // Task 3 setter
    s.setYear(1);                     // Task 3 setter
    return s;
}
```

---

## XML vs Annotation Comparison

| Feature | XML Configuration | Annotation Configuration |
|---------|------------------|--------------------------|
| Container | `ClassPathXmlApplicationContext` | `AnnotationConfigApplicationContext` |
| Bean definition | `<bean id="..." class="...">` | `@Component` or `@Bean` |
| Constructor DI | `<constructor-arg>` | `@Value` on constructor param |
| Setter DI | `<property>` | `@Value` on setter / setter method |
| Config scan | `<context:component-scan>` | `@ComponentScan` |
| Config file | `applicationContext.xml` | `AppConfig.java` |

---

## How to Run

```bash
# Clone
git clone https://github.com/YourUsername/spring-student.git
cd spring-student

# Build
mvn clean package

# Run XML Demo
java -cp target/spring-student-1.0-SNAPSHOT.jar com.institute.main.XMLConfigMain

# Run Annotation Demo  
java -cp target/spring-student-1.0-SNAPSHOT.jar com.institute.main.AnnotationConfigMain

# Run Both Together
java -cp target/spring-student-1.0-SNAPSHOT.jar com.institute.main.CombinedMain
```

---

## Technologies

| Technology | Version |
|-----------|---------|
| Java | 11 |
| Spring Core | 5.3.30 |
| Spring Context | 5.3.30 |
| Spring Beans | 5.3.30 |
| Maven | 3.6+ |

---

## Push to GitHub

```bash
git init
git add .
git commit -m "Skill 4: Spring Core DI — Constructor + Setter, XML + Annotation config"
git branch -M main
git remote add origin https://github.com/YourUsername/spring-student.git
git push -u origin main
```
