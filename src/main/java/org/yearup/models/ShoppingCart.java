package org.yearup.models;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart
{
    private List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems()
    {
        return items;
    }

    public void setItems(List<CartItem> items)
    {
        this.items = items;
    }

    public void addItem(CartItem item)
    {
        this.items.add(item);
    }

    public double getTotal()
    {
        return items.stream()
                .mapToDouble(item -> {
                    // You'll need to get product price from ProductService
                    // For now, return 0
                    return 0;
                })
                .sum();
    }
}