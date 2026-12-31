# Testing notes

What and why: `DigitalProductTest` checks the price and discount boundaries, `ProductServiceTest` checks the service methods including the not-found cases, `InMemoryProductRepositoryTest` checks storage, and `ProductControllerTest` checks the 200 and 404 responses.

Mocking: `ProductServiceTest` replaces `ProductRepository` with a Mockito mock, so a failing test there points at the service logic and not at storage.

Coverage and gaps: line coverage of `ProductService` is 100%, the boundary tests exposed missing range checks in `Product.setPrice` and `DigitalProduct.applyDiscount` which I then added, and `PhysicalProduct` discounts and the POST, DELETE and search endpoints are not directly tested.