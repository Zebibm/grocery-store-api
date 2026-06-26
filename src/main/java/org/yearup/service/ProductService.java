package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService
{
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    // ============================================================
    // SEARCH PRODUCTS WITH FILTERS
    // ============================================================
    // Filters: categoryId, minPrice, maxPrice, subCategory, name
    // All filters are optional
    // Name filter does partial matching (case-insensitive)
    // ============================================================
    public List<Product> search(Integer categoryId, Double minPrice, Double maxPrice, String subCategory, String name)
    {
        // Get products either by category or all products
        List<Product> products = categoryId != null
                ? productRepository.findByCategoryId(categoryId)
                : productRepository.findAll();

        // Apply all filters using streams
        return products.stream()
                // Filter by minimum price
                .filter(p -> minPrice == null || p.getPrice() >= minPrice)
                // Filter by maximum price
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)
                // Filter by sub-category (case-insensitive)
                .filter(p -> subCategory == null || subCategory.equalsIgnoreCase(p.getSubCategory()))
                // NEW FEATURE: Filter by product name (partial match, case-insensitive)
                .filter(p -> name == null || p.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    // ============================================================
    // GET PRODUCTS BY CATEGORY ID
    // ============================================================
    public List<Product> listByCategoryId(int categoryId)
    {
        return productRepository.findByCategoryId(categoryId);
    }

    // ============================================================
    // GET PRODUCT BY ID
    // ============================================================
    // Throws exception if product not found
    // ============================================================
    public Product getById(int productId)
    {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
    }

    // ============================================================
    // CREATE NEW PRODUCT
    // ============================================================
    // Set productId to 0 so database auto-generates it
    // ============================================================
    public Product create(Product product)
    {
        product.setProductId(0);
        return productRepository.save(product);
    }

    // ============================================================
    // UPDATE EXISTING PRODUCT
    // ============================================================
    // Updates all fields except productId
    // Stock bug fixed - stock now saves correctly!
    // ============================================================
    public Product update(int productId, Product product)
    {
        // Find existing product or throw exception
        Product existing = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        // Update all fields
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setCategoryId(product.getCategoryId());
        existing.setDescription(product.getDescription());
        existing.setSubCategory(product.getSubCategory());
        existing.setFeatured(product.isFeatured());
        existing.setImageUrl(product.getImageUrl());
        existing.setStock(product.getStock());  // FIXED: Stock now saves correctly!

        return productRepository.save(existing);
    }

    // ============================================================
    // DELETE PRODUCT BY ID
    // ============================================================
    public void delete(int productId)
    {
        productRepository.deleteById(productId);
    }

    // ============================================================
    // GET PRODUCTS BY CATEGORY ID (Alternative method)
    // ============================================================
    public List<Product> getByCategoryId(int categoryId)
    {
        return productRepository.findByCategoryId(categoryId);
    }

    // ============================================================
    // NEW FEATURE: GET TOTAL PRODUCT COUNT
    // ============================================================
    // Returns the total number of products in the database
    // Used for: /products/count endpoint
    // ============================================================
    public long getProductCount()
    {
        return productRepository.count();
    }
}