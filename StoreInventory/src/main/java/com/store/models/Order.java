package com.store.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;

/**
 * Represents a customer order in the store system.
 * Manages order items, status, and calculations.
 * 
 * @author Baron
 * @version 1.0
 */
public class Order {  
    // Tax rate constant
    private static final double TAX_RATE = 0.10;

    /**
     * Enum representing the possible states of an order.
     */
    public enum OrderStatus {
        PENDING,
        COMPLETED,
        CANCELLED
    }

    // Private fields
    private String orderId;
    private Customer customer;
    private List<OrderItem> items;
    private OrderStatus status;
    private LocalDateTime orderDate;

    /**
     * Constructs a new Order with specified ID and customer.
     * Initializes with empty items list, PENDING status, and current timestamp.
     * 
     * @param orderId Unique identifier for the order (e.g., "O001")
     * @param customer Customer who placed the order (cannot be null)
     * @throws IllegalArgumentException if validation fails
     */
    public Order(String orderId, Customer customer) {
        validateOrderId(orderId);
        validateCustomer(customer);

        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.orderDate = LocalDateTime.now();
    }

    // Getters

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Returns a copy of the items list to preserve encapsulation.
     * 
     * @return New ArrayList containing the order items
     */
    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    // Order management methods

    /**
     * Adds an item to the order.
     * 
     * @param item OrderItem to add (cannot be null)
     * @throws IllegalArgumentException if item is null
     */
    public void addItem(OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be null");
        }

        // Check if product already exists in the order
        for (OrderItem existingItem : items) {
            if (existingItem.getProduct().getProductId()
                    .equals(item.getProduct().getProductId())) {
                // Update the quantity instead of adding duplicates
                existingItem.setQuantity(
                    existingItem.getQuantity() + item.getQuantity());
                return;
            }
        }

        items.add(item);
    }

    /**
     * Removes an item from the order.
     * 
     * @param item OrderItem to remove
     * @throws IllegalArgumentException if item doesn't exist
     */
    public void removeItem(OrderItem item) {
        if (!items.contains(item)) {
            throw new IllegalArgumentException("Items does not exist in this order");
        }

        items.remove(item);
    }

    /**
     * Sets the order status.
     * 
     * @param status New status (cannot be null)
     * @throws IllegalArgumentException if status is null
     */
    public void setStatus(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        this.status = status;
    }
}
