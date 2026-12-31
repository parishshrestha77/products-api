# Design notes

Modularity: I applied the Dependency Inversion Principle in `ProductService.java`, which depends on the `ProductRepository` interface and not on `InMemoryProductRepository`.

Testability: because `ProductService` now receives its repository through its constructor, a test can create it with a fake `ProductRepository`, which was not possible when the service built its own list.

Swap test: moving to a database would mean writing a new `ProductRepository` implementation and mapping the product classes to tables, while the business logic in `ProductService.java` and the endpoints in `ProductController.java` would stay the same.