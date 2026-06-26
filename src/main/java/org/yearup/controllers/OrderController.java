package org.yearup.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Order;
import org.yearup.models.User;
import org.yearup.service.OrderService;
import org.yearup.service.UserService;

import java.security.Principal;
import java.util.List;

// ============================================================
// ORDER CONTROLLER
// ============================================================
// Manages all order-related API endpoints.
// Base URL: /orders
// Allows users to view their order history and create new orders.
// All endpoints require authentication.
// ============================================================
@RestController
@RequestMapping("/orders")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class OrderController
{
    private final OrderService orderService;
    private final UserService userService;

    // ============================================================
    // CONSTRUCTOR - Dependency Injection
    // ============================================================
    public OrderController(OrderService orderService, UserService userService)
    {
        this.orderService = orderService;
        this.userService = userService;
    }

    // ============================================================
    // GET ALL ORDERS FOR CURRENT USER
    // ============================================================
    // Endpoint: GET /orders
    // Returns a list of all orders for the logged-in user.
    // Requires authentication.
    // ============================================================
    @GetMapping("")
    public List<Order> getOrders(Principal principal)
    {
        // Get the logged-in user's username
        String userName = principal.getName();
        // Find the user in the database
        User user = userService.getByUserName(userName);
        // Return all orders for this user
        return orderService.getOrdersByUserId(user.getId());
    }

    // ============================================================
    // CREATE NEW ORDER FROM CART
    // ============================================================
    // Endpoint: POST /orders
    // Creates a new order from the user's current cart items.
    // After order is created, the cart is automatically cleared.
    // Requires authentication.
    // ============================================================
    @PostMapping("")
    public Order createOrder(Principal principal)
    {
        // Get the logged-in user's username
        String userName = principal.getName();
        // Find the user in the database
        User user = userService.getByUserName(userName);
        // Create order from cart and return it
        return orderService.createOrder(user.getId());
    }
}