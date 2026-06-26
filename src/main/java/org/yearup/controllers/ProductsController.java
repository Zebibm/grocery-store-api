package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Product;
import org.yearup.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("products")
@CrossOrigin
public class ProductsController
{
    private final ProductService productService;

    public ProductsController(ProductService productService)
    {
        this.productService = productService;
    }

    // ============================================================
    // SEARCH / FILTER PRODUCTS
    // ============================================================
    // Endpoint: GET /products
    // All parameters are optional
    //
    // Examples:
    // /products?cat=1                    - Get products in category 1
    // /products?minPrice=10&maxPrice=50  - Get products between $10-$50
    // /products?name=apple               - Search for products with "apple" in name
    // /products?cat=1&name=banana        - Search for "banana" in category 1
    // ============================================================
    @GetMapping("")
    @PreAuthorize("permitAll()")
    public List<Product> search(@RequestParam(name="cat", required = false) Integer categoryId,
                                @RequestParam(name="minPrice", required = false) Double minPrice,
                                @RequestParam(name="maxPrice", required = false) Double maxPrice,
                                @RequestParam(name="subCategory", required = false) String subCategory,
                                @RequestParam(name="name", required = false) String name)   // NEW FEATURE
    {
        return productService.search(categoryId, minPrice, maxPrice, subCategory, name);
    }

    // ============================================================
    // GET PRODUCT BY ID
    // ============================================================
    // Endpoint: GET /products/{id}
    // Returns 404 if product not found
    // ============================================================
    @GetMapping("{id}")
    @PreAuthorize("permitAll()")
    public Product getById(@PathVariable int id)
    {
        Product product = productService.getById(id);

        if (product == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        return product;
    }

    // ============================================================
    // CREATE NEW PRODUCT
    // ============================================================
    // Endpoint: POST /products
    // Only ADMIN users can access this endpoint
    // ============================================================
    @PostMapping()
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Product> addProduct(@RequestBody Product product)
    {
        Product saved = productService.create(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ============================================================
    // UPDATE EXISTING PRODUCT
    // ============================================================
    // Endpoint: PUT /products/{id}
    // Only ADMIN users can access this endpoint
    // Returns 404 if product not found
    // ============================================================
    @PutMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Product updateProduct(@PathVariable int id, @RequestBody Product product)
    {
        if (productService.getById(id) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        return productService.update(id, product);
    }

    // ============================================================
    // DELETE PRODUCT
    // ============================================================
    // Endpoint: DELETE /products/{id}
    // Only ADMIN users can access this endpoint
    // Returns 204 No Content on success
    // ============================================================
    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id)
    {
        if (productService.getById(id) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ============================================================
    // NEW FEATURE: GET TOTAL PRODUCT COUNT
    // ============================================================
    // Endpoint: GET /products/count
    // Returns the total number of products in the database
    // Anyone can access this endpoint
    //
    // Example: GET /products/count
    // Returns: 62
    // ============================================================
    @GetMapping("/count")
    @PreAuthorize("permitAll()")
    public long getProductCount()
    {
        return productService.getProductCount();
    }
}