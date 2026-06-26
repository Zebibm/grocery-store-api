package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

// ============================================================
// CATEGORIES CONTROLLER
// ============================================================
// Manages all category-related API endpoints.
// Base URL: /categories
// Only ADMIN users can create, update, or delete categories.
// Regular users can view categories and products.
// ============================================================
@RestController
@RequestMapping("/categories")
@CrossOrigin
public class CategoriesController
{
    private CategoryService categoryService;
    private ProductService productService;

    // ============================================================
    // CONSTRUCTOR - Dependency Injection
    // ============================================================
    public CategoriesController(CategoryService categoryService, ProductService productService)
    {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // ============================================================
    // GET ALL CATEGORIES
    // ============================================================
    // Endpoint: GET /categories
    // Returns a list of all categories.
    // Anyone can access this endpoint.
    // ============================================================
    @GetMapping("")
    public List<Category> getAll()
    {
        return categoryService.getAllCategories();
    }

    // ============================================================
    // GET CATEGORY BY ID
    // ============================================================
    // Endpoint: GET /categories/{id}
    // Returns a single category by its ID.
    // Throws 404 if category not found.
    // Anyone can access this endpoint.
    // ============================================================
    @GetMapping("{id}")
    public Category getById(@PathVariable int id)
    {
        return categoryService.getById(id);
    }

    // ============================================================
    // GET PRODUCTS BY CATEGORY
    // ============================================================
    // Endpoint: GET /categories/{categoryId}/products
    // Returns all products belonging to a specific category.
    // Anyone can access this endpoint.
    // ============================================================
    @GetMapping("{categoryId}/products")
    public List<Product> getProductsById(@PathVariable int categoryId)
    {
        return productService.listByCategoryId(categoryId);
    }

    // ============================================================
    // CREATE NEW CATEGORY
    // ============================================================
    // Endpoint: POST /categories
    // Creates a new category.
    // Only ADMIN users can access this endpoint.
    // Returns 201 Created with the new category.
    // ============================================================
    @PostMapping("")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category)
    {
        Category saved = categoryService.create(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ============================================================
    // UPDATE CATEGORY
    // ============================================================
    // Endpoint: PUT /categories/{id}
    // Updates an existing category.
    // Only ADMIN users can access this endpoint.
    // Returns the updated category.
    // ============================================================
    @PutMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Category updateCategory(@PathVariable int id, @RequestBody Category category)
    {
        return categoryService.update(id, category);
    }

    // ============================================================
    // DELETE CATEGORY
    // ============================================================
    // Endpoint: DELETE /categories/{id}
    // Deletes a category by its ID.
    // Only ADMIN users can access this endpoint.
    // Returns 204 No Content on success.
    // ============================================================
    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}