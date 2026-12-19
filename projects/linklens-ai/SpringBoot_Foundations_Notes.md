# Day 54 — Spring Boot Foundations (Beginner Notebook Guide)

## 1. Core Java vs Spring Boot
- **Core Java (`main()`)**: Runs in terminal, finishes, and exits.
- **Spring Boot**: Runs an embedded **Tomcat** web server 24/7 on port `8080`, converting HTTP requests & JSON automatically.
- **Maven (`pom.xml`)**: Shopping list that downloads external libraries (like `spring-boot-starter-web`) from the internet so we can `import` them.

## 2. The 3-Layer Restaurant Architecture
| Restaurant Role | Spring Boot Layer | Annotation | Responsibility |
| :--- | :--- | :--- | :--- |
| **Waiter** | Controller | `@RestController` | Receives HTTP URLs (`@GetMapping`, `@PostMapping`), returns JSON & status codes |
| **Chef** | Service | `@Service` | Business logic & decisions |
| **Storekeeper** | Repository | `@Repository` | Reads/writes to Database (SQL) |

## 3. Dependency Injection (DI) Without Magic
- Instead of manually writing `new HealthService()` inside the Controller, we put `@Service` on `HealthService`.
- Spring creates the object once at startup and passes it into `HealthController(HealthService healthService)` automatically via **Constructor Injection**.

## 4. Key Annotations Learned Today (Day 54)
- `@SpringBootApplication`: Starts Tomcat + scans packages for `@RestController` and `@Service`.
- `@RestController`: Marks a Waiter class that returns JSON directly.
- `@RequestMapping("/api")`: Base URL prefix for all endpoints in that controller.
- `@GetMapping("/health")`: Runs when someone sends an HTTP GET to `/api/health`.
- Java `record`: Immutable DTO automatically converted to JSON by Jackson (e.g., `{"status":"UP","message":"..."}`).

---

## 5. Day 55 — Reading Inputs & HTTP Status Codes (Notebook Page 3)
- **`@PostMapping`**: Handles HTTP POST requests (used to create new resources).
- **`@RequestBody`**: Reads JSON from the HTTP request body and converts it into a Java `record`/DTO.
- **`@PathVariable`**: Extracts a dynamic placeholder from the URL path (e.g., `@GetMapping("/{code}")` $\rightarrow$ `@PathVariable String code`).
- **`ResponseEntity<T>`**: Envelope holding BOTH an HTTP Status Code and a JSON response body:
  - `200 OK`: Data found and returned (`ResponseEntity.ok(...)`)
  - `201 Created`: New resource created (`ResponseEntity.status(HttpStatus.CREATED).body(...)`)
  - `400 Bad Request`: Invalid/empty client input (`ResponseEntity.badRequest().body(...)`)
  - `404 Not Found`: Requested short code does not exist (`ResponseEntity.status(HttpStatus.NOT_FOUND)...`)

---

## 6. Day 56 — Persistence Layer: Connecting Java to SQL (Notebook Page 4)
- **JPA / ORM**: Translates between Java `@Entity` objects and SQL database rows automatically.
- **`@Entity` + `@Table(name = "links")`**: Maps a Java class to a SQL table.
- **`@Id` + `@GeneratedValue(strategy = GenerationType.IDENTITY)`**: Auto-incrementing Primary Key (`1, 2, 3...`).
- **`@Column(unique = true)`**: Enforces SQL uniqueness and indexes `short_code`.
- **`JpaRepository<Link, Long>`**: Storekeeper interface — gives built-in `save()`, `findById()`, plus derived SQL queries from method names like `findByShortCode(...)`.
- **`@Transactional`**: Ensures multi-step DB updates succeed or roll back together (ACID Atomicity from Week 4!).
- **H2 Console (`spring.h2.console.enabled=true`)**: View live SQL tables at `http://localhost:8080/h2-console`.

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
