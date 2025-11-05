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

    // Calculation methods

    /**
     * Calculates the subtotal (sum of all item subtotals).
     * 
     * @return Sum of all item.getSubtotal()
     */
    public double getSubtotal() {
        double subtotal = 0.0;
        for (OrderItem item : items) {
            subtotal += item.getSubtotal();
        }
        return subtotal;
    }

    /**
     * Calculates the tax (10% of subtotal).
     * 
     * @return Subtotal * 0.10
     */
    public double getTax() {
        return getSubtotal() * TAX_RATE;
    }

    /**
     * Calculates the discount (based on customer loyalty points).
     * 
     * @return Subtotal * (customer.getLoyaltyDiscount() / 100.0)
     */
    public double getDiscount() {
        return getSubtotal() * (customer.getLoyaltyDiscount() / 100.0);
    }

    /**
     * Calculates the total (subtotal + tax - discount).
     * 
     * @return Subtotal + Tax - Discount
     */
    public double getTotal() {
        return getSubtotal() + getTax() - getDiscount();
    }

    /**
     * Checks if the order is empty (no items).
     * 
     * @return true if order has no items, false otherwise
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Gets the number of items in the order.
     * Bonus method for convenience.
     * 
     * @return Number of items
     */
    public int getItemCount() {
        return items.size();
    }
    
    /**
     * Gets the total quantity of all products in the order.
     * Bonus method for reporting.
     * 
     * @return Total quantity across all items
     */
    public int getTotalQuantity() {
        int total = 0;
        for (OrderItem item : items) {
            total += item.getQuantity();
        }
        return total;
    }

    /**
     * Gets formatted order date string.
     * Bonus method for display.
     * 
     * @return Formatted date string
     */
    public String getFormattedOrderDate() {
        DateTimeFormatter formatter = 
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return orderDate.format(formatter);
    }
    
    /**
     * Removes an item by product ID.
     * Bonus method for convenience.
     * 
     * @param productId ID of product to remove
     * @return true if item was removed, false if not found
     */
    public boolean removeItemByProductId(String productId) {
        for (OrderItem item : items) {
            if (item.getProduct().getProductId().equals(productId)) {
                items.remove(item);
                return true;
            }
        }
        return false;
    }

    // Validation methods
    private void validateOrderId(String orderId) {
        if (orderId == null || orderId.isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be null or empty");
        }
    }

    private void validateCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
    }

    @Override
    public String toString() {
        return String.format(
            "Order{id='%s', customer='%s', items=%d, status=%s, date='%s', total=%.2f}",
            orderId, customer.getName(), items.size(), status,
            getFormattedOrderDate(), getTotal());
    }
}
