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
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
