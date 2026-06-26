package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

// ============================================================
// SHOPPING CART SERVICE
// ============================================================
// Handles all business logic for shopping cart operations.
// Provides CRUD operations for cart items.
// Called by ShoppingCartController.
// ============================================================
@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    // ============================================================
    // CONSTRUCTOR - Dependency Injection
    // ============================================================
    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    // ============================================================
    // GET USER'S CART
    // ============================================================
    // Retrieves all cart items for a specific user.
    // Returns an empty cart if no items exist.
    // Fetches product details for each cart item.
    // ============================================================
    public ShoppingCart getCart(int userId)
    {
        // Get all cart items for the user
        List<CartItem> items = shoppingCartRepository.findByUserId(userId);

        // IMPORTANT: Attach product details to each cart item
        // This is needed for the frontend to display product names, prices, images
        for (CartItem item : items)
        {
            Product product = productService.getById(item.getProductId());
            item.setProduct(product);
        }

        // Create cart and add items
        ShoppingCart cart = new ShoppingCart();
        cart.setItems(items);
        return cart;
    }

    // ============================================================
    // ADD PRODUCT TO CART
    // ============================================================
    // Adds a product to the user's cart.
    // If product already exists, increases quantity by 1.
    // If product doesn't exist, creates new cart item.
    // ============================================================
    public ShoppingCart addProductToCart(int userId, int productId)
    {
        // Check if product already exists in cart
        CartItem existingItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (existingItem != null)
        {
            // Product exists - increase quantity by 1
            existingItem.setQuantity(existingItem.getQuantity() + 1);
            shoppingCartRepository.save(existingItem);
        }
        else
        {
            // Product doesn't exist - create new cart item
            CartItem newItem = new CartItem();
            newItem.setUserId(userId);
            newItem.setProductId(productId);
            newItem.setQuantity(1);
            shoppingCartRepository.save(newItem);
        }

        // Return the updated cart
        return getCart(userId);
    }

    // ============================================================
    // UPDATE CART ITEM QUANTITY
    // ============================================================
    // Updates the quantity of a specific product in the cart.
    // If quantity is 0 or less, removes the item.
    // If item doesn't exist, returns current cart.
    // ============================================================
    public ShoppingCart updateCartItem(int userId, int productId, int quantity)
    {
        // Find the cart item
        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        // If item doesn't exist, return current cart
        if (item == null)
        {
            return getCart(userId);
        }

        // If quantity is 0 or less, delete the item
        if (quantity <= 0)
        {
            shoppingCartRepository.delete(item);
        }
        else
        {
            // Update quantity and save
            item.setQuantity(quantity);
            shoppingCartRepository.save(item);
        }

        // Return the updated cart
        return getCart(userId);
    }

    // ============================================================
    // CLEAR CART
    // ============================================================
    // Removes all items from the user's cart.
    // Returns an empty cart.
    // ============================================================
    public ShoppingCart clearCart(int userId)
    {
        // Get all cart items for the user
        List<CartItem> items = shoppingCartRepository.findByUserId(userId);

        // Delete all items
        shoppingCartRepository.deleteAll(items);

        // Return an empty cart
        return new ShoppingCart();
    }
}