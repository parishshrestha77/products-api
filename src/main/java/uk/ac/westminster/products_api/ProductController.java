package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;

    // One constructor, so Spring uses it without @Autowired.
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Get all products",
            description = "Returns every product in the catalogue.")
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @Operation(summary = "Get a product by ID",
            description = "Returns one product. Responds 404 Not Found if no product has this id.")
    @ApiResponse(responseCode = "200", description = "Product found")
    @ApiResponse(responseCode = "404", description = "No product with this id")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Temporary: Product is abstract, so Jackson needs a concrete class to build.
    @Operation(summary = "Create a digital product",
            description = "Returns the saved product with its new id. Responds 201 Created, "
                    + "or 400 Bad Request if the price is negative.")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    @Operation(summary = "Delete a product by ID",
            description = "Responds 204 No Content, or 404 Not Found if no product has this id.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @Operation(summary = "Search products by name",
            description = "Returns products whose name contains the text. The search is case-sensitive.")
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @Operation(summary = "Get all product summaries",
            description = "Returns one summary line for each product.")
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }
}