# 📚 Library Management System
### Spring Boot + JPA + MySQL + JSP

---

## 📌 Project Overview
A Spring Boot web application to manage **Books** and **Authors** with full CRUD operations (Create, Read, Update, Delete) using JPA, JSP views, and MySQL.

---

## 🏗️ Project Structure
```
bookapp/
├── src/main/java/com/example/bookapp/
│   ├── entity/
│   │   ├── Author.java          ← @Entity with @OneToMany
│   │   └── Book.java            ← @Entity with @ManyToOne
│   ├── repository/
│   │   ├── AuthorRepository.java ← extends JpaRepository + custom queries
│   │   └── BookRepository.java   ← extends JpaRepository + INNER JOIN query
│   ├── service/
│   │   ├── AuthorService.java    ← Business logic for Authors
│   │   └── BookService.java      ← Business logic for Books
│   ├── controller/
│   │   ├── AuthorController.java ← HTTP endpoints for Authors
│   │   ├── BookController.java   ← HTTP endpoints for Books
│   │   └── HomeController.java   ← Redirects "/" to /books
│   ├── DataInitializer.java      ← Populates 10 Authors + 10 Books
│   └── BookappApplication.java   ← Main class
├── src/main/resources/
│   └── application.properties    ← DB config, JSP config
├── src/main/webapp/WEB-INF/views/
│   ├── book-list.jsp             ← Lists all books
│   ├── book-form.jsp             ← Add/Edit book form
│   ├── author-list.jsp           ← Lists all authors
│   ├── author-form.jsp           ← Add/Edit author form
│   └── error.jsp                 ← Error page
├── src/test/java/com/example/bookapp/
│   ├── AuthorServiceTest.java    ← JUnit + Mockito tests
│   └── BookServiceTest.java      ← JUnit + Mockito tests
└── pom.xml                       ← Maven dependencies
```

---

## ⚙️ Setup Instructions

### Step 1: Install Requirements
- Java 17 or 21
- Maven 3.8+
- MySQL 8.0+
- IntelliJ IDEA (recommended) or Eclipse

### Step 2: Create MySQL Database
Open MySQL Workbench or terminal and run:
```sql
CREATE DATABASE bookdb;
```

### Step 3: Update Database Password
Open `src/main/resources/application.properties` and update:
```properties
spring.datasource.password=YOUR_MYSQL_PASSWORD
```
(default is set to `root`)

### Step 4: Open in IntelliJ IDEA
1. Open IntelliJ IDEA
2. File → Open → Select the `bookapp` folder
3. Wait for Maven to download dependencies

### Step 5: Run the Application
- Right-click `BookappApplication.java` → Run
- Or run in terminal: `mvn spring-boot:run`

### Step 6: Access the App
Open browser and go to:
```
http://localhost:8080
```

---

## 🌐 Application URLs

| URL | Description |
|-----|-------------|
| `http://localhost:8080/` | Home (redirects to Books) |
| `http://localhost:8080/books` | View all Books |
| `http://localhost:8080/books/new` | Add new Book |
| `http://localhost:8080/books/edit/{id}` | Edit a Book |
| `http://localhost:8080/books/delete/{id}` | Delete a Book |
| `http://localhost:8080/authors` | View all Authors |
| `http://localhost:8080/authors/new` | Add new Author |
| `http://localhost:8080/authors/edit/{id}` | Edit an Author |
| `http://localhost:8080/authors/delete/{id}` | Delete an Author |

---

## 🧪 Running Tests
```bash
mvn test
```
Tests use **JUnit 5** and **Mockito** to test service layer methods.

---

## 📊 Entity Relationship Diagram

```
┌──────────────────┐          ┌──────────────────┐
│     Author       │          │      Book         │
├──────────────────┤          ├──────────────────┤
│ id (PK)          │◄────┐    │ id (PK)           │
│ name             │     │    │ title             │
│ email (unique)   │     └────│ author_id (FK)    │
│ nationality      │          │ genre             │
│ bio              │          │ price             │
└──────────────────┘          │ publishedYear     │
    ONE                       └──────────────────┘
    ↕                               MANY
  One Author can have many Books
```

---

## ✅ Assignment Checklist
- [x] Two entities: Author and Book with JPA annotations
- [x] @Entity, @Id, @OneToMany, @ManyToOne, @JoinColumn
- [x] Repository layer extending JpaRepository
- [x] Custom query methods (findByEmail, searchByName)
- [x] INNER JOIN custom query in BookRepository
- [x] Service layer with business logic
- [x] Controller layer with Spring MVC
- [x] JSP pages with JSTL/EL
- [x] CSS styling on all JSP pages
- [x] Create operation with form submission
- [x] Read operation with list view
- [x] Update operation with pre-filled form
- [x] Exception handling in controllers
- [x] Sample data: 10 Authors + 10 Books
- [x] Unit tests with JUnit and Mockito
