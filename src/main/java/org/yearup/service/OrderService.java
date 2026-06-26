package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.Order;
import org.yearup.models.OrderItem;
import org.yearup.repository.OrderRepository;
import org.yearup.repository.ShoppingCartRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// ============================================================
// ORDER SERVICE
// ============================================================
// Handles all business logic for order operations.
// Creates orders from cart items and retrieves order history.
// Called by OrderController.
// ============================================================
@Service
public class OrderService
{
    private final OrderRepository orderRepository;
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    // ============================================================
    // CONSTRUCTOR - Dependency Injection
    // ============================================================
    public OrderService(OrderRepository orderRepository,
                        ShoppingCartRepository shoppingCartRepository,
                        ProductService productService)
    {
        this.orderRepository = orderRepository;
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    // ============================================================
    // GET ORDERS BY USER ID
    // ============================================================
    // Returns all orders for a specific user.
    // Used to display order history.
    // ============================================================
    public List<Order> getOrdersByUserId(int userId)
    {
        return orderRepository.findByUserId(userId);
    }

    // ============================================================
    // CREATE ORDER FROM CART
    // ============================================================
    // Creates a new order from the user's cart items.
    //
    // Process:
    // 1. Get all cart items for the user
    // 2. Check if cart is empty (throw error if empty)
    // 3. Create a new Order with current date/time
    // 4. Convert each CartItem to an OrderItem
    // 5. Calculate total price for each item and overall total
    // 6. Save the order to the database
    // 7. Clear the user's cart
    // 8. Return the saved order
    // ============================================================
    public Order createOrder(int userId)
    {
        // Step 1: Get all cart items for the user
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);

        // Step 2: Check if cart is empty
        if (cartItems.isEmpty())
        {
            throw new RuntimeException("Cart is empty. Cannot create order.");
        }

        // Step 3: Create new order
        Order order = new Order();
        order.setUserId(userId);
        order.setOrderDate(LocalDateTime.now());

        // Step 4 & 5: Convert cart items to order items and calculate total
        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cartItems)
        {
            // Create order item from cart item
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(cartItem.getProductId());
            orderItem.setQuantity(cartItem.getQuantity());
            // Get product price from ProductService
            orderItem.setPrice(productService.getById(cartItem.getProductId()).getPrice());
            orderItem.setOrder(order);

            // Add to list and calculate running total
            orderItems.add(orderItem);
            total += orderItem.getPrice() * orderItem.getQuantity();
        }

        // Set order items and total
        order.setOrderItems(orderItems);
        order.setTotal(total);

        // Step 6: Save order to database
        Order savedOrder = orderRepository.save(order);

        // Step 7: Clear the user's cart
        shoppingCartRepository.deleteAll(cartItems);

        // Step 8: Return the saved order
        return savedOrder;
    }
}