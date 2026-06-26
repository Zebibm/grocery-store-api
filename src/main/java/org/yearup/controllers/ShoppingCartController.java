package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

// ============================================================
// SHOPPING CART CONTROLLER
// ============================================================
// Manages all shopping cart API endpoints.
// Base URL: /cart
// All endpoints require authentication (user must be logged in).
// Each user has their own cart.
// ============================================================
@RestController
@RequestMapping("/cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController
{
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    // ============================================================
    // CONSTRUCTOR - Dependency Injection
    // ============================================================
    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
        System.out.println(" ShoppingCartController initialized!");
    }

    // ============================================================
    // GET USER'S CART
    // ============================================================
    // Endpoint: GET /cart
    // Returns the current user's shopping cart with all items.
    // Requires authentication.
    // ============================================================
    @GetMapping("")
    public ShoppingCart getCart(Principal principal)
    {
        // Get the logged-in user's username
        String userName = principal.getName();
        // Find the user in the database
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Return the user's cart
        return shoppingCartService.getCart(userId);
    }

    // ============================================================
    // ADD PRODUCT TO CART
    // ============================================================
    // Endpoint: POST /cart/products/{productId}
    // Adds a product to the user's cart.
    // If product already exists, quantity increases by 1.
    // Returns 201 Created with updated cart.
    // Requires authentication.
    // ============================================================
    @PostMapping("/products/{productId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ShoppingCart addProductToCart(@PathVariable int productId, Principal principal)
    {
        // Get the logged-in user
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Add product to cart and return updated cart
        return shoppingCartService.addProductToCart(userId, productId);
    }

    // ============================================================
    // UPDATE CART ITEM QUANTITY
    // ============================================================
    // Endpoint: PUT /cart/products/{productId}
    // Updates the quantity of a product in the cart.
    // If quantity is 0 or less, the item is removed.
    // Requires authentication.
    // ============================================================
    @PutMapping("/products/{productId}")
    public ShoppingCart updateCartItem(@PathVariable int productId, @RequestBody CartItem item, Principal principal)
    {
        // Get the logged-in user
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Update quantity and return updated cart
        return shoppingCartService.updateCartItem(userId, productId, item.getQuantity());
    }

    // ============================================================
    // CLEAR CART
    // ============================================================
    // Endpoint: DELETE /cart
    // Removes all items from the user's cart.
    // Returns the empty cart.
    // Requires authentication.
    // ============================================================
    @DeleteMapping("")
    public ShoppingCart clearCart(Principal principal)
    {
        // Get the logged-in user
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Clear cart and return empty cart
        return shoppingCartService.clearCart(userId);
    }
}