# Architecture notes

## Layer audit

- A: Pass. No controller references a repository.
- B: Pass. No service uses HTTP classes.
- C: Fixed. `CustomerController` built the `Customer` and `Address` itself; that code moved to `CustomerService.getCustomerById`.
- D: Pass. `ProductService` throws `ProductNotFoundException`, and `GlobalExceptionHandler` turns it into a 404.
- E: Pass. `ProductService` depends on the `ProductRepository` interface.
- F: Pass. Constructor injection is used; there is no field `@Autowired` in `src/main/java`.
- G: Pass. Controllers, services and the exception handler hold no per-request data.

## Architecture rationale

### 1. Architecture

The application has three layers. `ProductController` handles HTTP, `ProductService` applies the application logic, and `InMemoryProductRepository` stores products behind the `ProductRepository` interface (Figure 1). Requests move downwards through these layers, and `GlobalExceptionHandler` converts a missing product into a 404 response.

### 2. Quality

Each class has one main job, giving high cohesion. `ProductService` receives a `ProductRepository` through its constructor (Dependency Injection), so coupling between logic and storage is low. This Repository pattern allows storage to change without rewriting the service, which makes the code easier to maintain and to test.

### 3. Evidence

Figure 2 traces `POST /products` through all three layers. `ProductServiceTest` replaces the repository with a Mockito mock, testing the service without real storage, and its line coverage is 100%. The layer audit in `ARCHITECTURE-NOTES.md` found one violation, in `CustomerController`, which was fixed by adding `CustomerService`.

### 4. Trade-off

In-memory storage keeps the design simple, but data is lost on restart, cannot be shared between several running copies, and the `HashMap` is not safe for simultaneous writes. A database would solve persistence, but would need a new repository implementation and mapping of the product classes, adding set-up and complexity that this project does not currently require.

## Coursework self-audit

| LO | Evidence | Status |
|----|----------|--------|
| LO1 | `Product` hierarchy, price validation, `getSummary()` overrides, `Discountable` | Done |
| LO2 | Status codes 200, 201, 204 and 404, `GlobalExceptionHandler`, constructor injection | Done |
| LO3 | Three layers, `ProductRepository`, tests in `src/test/java` including `@WebMvcTest` | Done |
| LO4 | This rationale and `TESTING-NOTES.md`; sustainability and ethics not yet written | Missing |
| LO5 | `docs/diagrams`, `docs/images`, Git history; AI-use notes not yet written | Missing |

## Still to do

1. Check this table against the assessment specification on Blackboard (by 2 January 2027).
2. Write the sustainability and ethics points (by 4 January 2027).
3. Write AI-use notes: what I used Claude for (code, diagrams and draft notes in Tutorials 5, 7, 8 and 9) and what I changed (by 4 January 2027).