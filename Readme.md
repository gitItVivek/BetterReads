## **1️⃣ Core Entities for a Starter GoodReads App**

For a basic starter, ** 4 main entities**:

| Entity     | Description                                   | Relations                                                                        |
| ---------- | --------------------------------------------- | -------------------------------------------------------------------------------- |
| **User**   | Represents a reader who can rate/review books | One-to-Many with `Review`                                                        |
| **Book**   | The book itself                               | One-to-Many with `Review`, Many-to-Many with `Author`, Many-to-Many with `Genre` |
| **Author** | Author(s) of books                            | Many-to-Many with `Book`                                                         |
| **Review** | User’s review/rating of a book                | Many-to-One with `User` & `Book`                                                 |

Optional but useful later:

* **Genre** → categorize books (Many-to-Many with Book)
* **Shelf** → “Read / Want to Read / Currently Reading” (can be added later)

---

### **Decision for starter**

* Let’s keep **User, Book, Author, Review** only — this is enough to get **CRUD + basic relationships** working.
* Later we can add **Genre / Shelf / Tags** as enhancements.

---


### **3️⃣ Notes**

* All entities use **Lombok annotations** (`@Data`, `@Builder`) → no boilerplate getters/setters.
* `CascadeType.ALL` + `orphanRemoval=true` ensures child entities (reviews) are automatically persisted/removed with parent.
* Relationships:

    * Book ↔ Author: Many-to-Many
    * User ↔ Review: One-to-Many
    * Book ↔ Review: One-to-Many

---

### ✅ Next step

Once entities are defined, the **repositories** are very straightforward. We’ll create:

* `UserRepository`
* `BookRepository`
* `AuthorRepository`
* `ReviewRepository`

All extending `JpaRepository` for CRUD.




# **BetterReads Starter App**

## **Overview**

BetterReads is a starter GoodReads clone built with:

* **Spring Boot 4** (backend API)
* **PostgreSQL 15** (database)
* **Docker** (to run PostgreSQL or the full app)
* **Lombok** (reduce boilerplate, logging)

It supports CRUD operations for **Users, Books, Authors, Reviews**, with proper logging and exception handling.

---

## **1️⃣ PostgreSQL Setup in Docker**

We are using Docker to run PostgreSQL. Why?

* Ensures **same DB environment across machines**
* Makes cleanup & upgrades easy
* Enables **persistent storage** outside the container

### **Command to run PostgreSQL:**

```bash
docker run -d \
  --name postgres15 \
  -p 5434:5432 \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -v /home/ubuntu/postgres_data:/var/lib/postgresql/data \
  postgres:15
```

**Explanation:**

* `-d` → run container in background (detached mode)
* `--name postgres15` → name your container for easy reference
* `-p 5434:5432` → map host port 5434 → container port 5432
* `-e POSTGRES_USER` & `-e POSTGRES_PASSWORD` → set credentials
* `-v /home/ubuntu/postgres_data:/var/lib/postgresql/data` → persist data so container removal doesn’t lose your DB
* `postgres:15` → use PostgreSQL version 15 image

---

### **Connecting Spring Boot**

Inside `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5434/postgres
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Explanation:**

* `jdbc:postgresql://localhost:5434/postgres` → connects to Docker container on host port
* `ddl-auto=update` → automatically creates tables from JPA entities
* `show-sql` → see SQL queries in console

---

## **2️⃣ Spring Boot Setup**

We have **two ways to run Spring Boot**:

---

### **Option A: Run Spring Boot on Windows directly**

1. **Install JDK 25** and Maven
2. Clone project → `mvn clean install`
3. Run Spring Boot:

```bash
mvn spring-boot:run
```

**What happens:**

* Spring Boot app starts on `http://localhost:8080`
* Connects to PostgreSQL running in Docker on `localhost:5434`
* Use Postman / frontend to test CRUD operations

**Pros:** easy for development, live reload works with DevTools

**Cons:** Your app depends on Windows environment setup

---

### **Option B: Run Spring Boot inside Docker**

**Why:** containerized app is portable, can run anywhere

1. **Create Dockerfile in project root:**

```dockerfile
# Use official OpenJDK 25
FROM openjdk:25-jdk-alpine

# Set work directory
WORKDIR /app

# Copy jar built by Maven
COPY target/BetterReads-0.0.1-SNAPSHOT.jar app.jar

# Expose port 8080
EXPOSE 8080

# Run jar
ENTRYPOINT ["java","-jar","app.jar"]
```

2. **Build Docker image:**

```bash
docker build -t betterreads:latest .
```

3. **Run Docker container:**

```bash
docker run -d --name betterreads-app \
  -p 8080:8080 \
  --link postgres15:postgres \
  betterreads:latest
```

**Explanation:**

* `--link postgres15:postgres` → allows container to connect to PostgreSQL container by hostname `postgres`
* Port `8080:8080` → expose Spring Boot API outside container

4. **Update `application.properties` for Dockerized app**:

```properties
spring.datasource.url=jdbc:postgresql://postgres:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=postgres
```

* Inside Docker, `localhost` would point to the container itself, not the host
* Use container name `postgres` instead

**Pros:** fully portable, production-like
**Cons:** need to rebuild Docker image for changes

---

### **Optional: Push to Docker Hub**

1. **Login**:

```bash
docker login
```

2. **Tag your image**:

```bash
docker tag betterreads:latest yourdockerhubusername/betterreads:latest
```

3. **Push**:

```bash
docker push yourdockerhubusername/betterreads:latest
```

Now anyone can run your app using:

```bash
docker run -d -p 8080:8080 --link postgres15:postgres yourdockerhubusername/betterreads:latest
```

---

## **3️⃣ Spring Boot Project Notes**

* **Entities:** User, Book, Author, Review
* **Repositories:** Spring Data JPA, CRUD ready
* **Service Layer:** business logic, logging via Lombok `@Slf4j`
* **Controllers:** REST endpoints with `ResponseEntity` and HTTP status codes
* **Exception Handling:** `ResourceNotFoundException` + `GlobalExceptionHandler`
* **Logging:** configurable in `application.properties`

```properties
logging.level.root=INFO
logging.level.com.betterReadsbase=DEBUG
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %logger{36} - %msg%n
```

---

## **4️⃣ Summary**

| Setup                      | Description                          | Notes                       |
| -------------------------- | ------------------------------------ | --------------------------- |
| **Windows Spring Boot**    | App runs on host, Postgres in Docker | Easy dev, live reload works |
| **Spring Boot Dockerized** | App + Postgres in containers         | Portable, production-ready  |
| **Push Image**             | Docker Hub                           | Shareable & reproducible    |

---

This format **explains what, why, and how for every step**, and includes **commands + adjustments** for both setups.

---

If you want, I can **also create a ready-to-use `docker-compose.yml`** that sets up **both Spring Boot + PostgreSQL together**, with proper network and volume setup, so you don’t have to run two `docker run` commands separately. That will make your dev workflow 100% clean.

Do you want me to do that next?


