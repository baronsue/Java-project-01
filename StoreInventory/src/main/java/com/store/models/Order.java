package com.store.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;
import com.store.utils.ValidationUtils;
import com.store.utils.PriceCalculator;

/**
 * Represents a customer order in the store system.
 * Manages order items, status, and calculations.
 * 
 * @author Baron
 * @version 1.0
 */
public class Order {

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
    private boolean totalsFrozen;
    private double frozenSubtotal;
    private double frozenTax;
    private double frozenDiscount;
    private double frozenTotal;
    private double frozenDiscountRate;
    private int frozenEarnedPoints;
    private LocalDateTime completionDate;

    /**
     * Constructs a new Order with specified ID and customer.
     * Initializes with empty items list, PENDING status, and current timestamp.
     * 
     * @param orderId  Unique identifier for the order (e.g., "O001")
     * @param customer Customer who placed the order (cannot be null)
     * @throws IllegalArgumentException if validation fails
     */
    public Order(String orderId, Customer customer) {
        // Validate inputs using ValidationUtils
        if (!ValidationUtils.isValidId(orderId)) {
            throw new IllegalArgumentException("Order ID cannot be null or empty");
        }
        if (!ValidationUtils.isNotNull(customer)) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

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
            throw new IllegalArgumentException("Item does not exist in this order");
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
        if (totalsFrozen) {
            return frozenSubtotal;
        }

        double subtotal = 0.0;
        for (OrderItem item : items) {
            subtotal += item.getSubtotal();
        }
        return subtotal;
    }

    /**
     * Calculates the tax (10% of subtotal).
     * Uses PriceCalculator for consistent tax calculation.
     * 
     * @return Subtotal * 0.10
     */
    public double getTax() {
        return totalsFrozen ? frozenTax : PriceCalculator.calculateTax(getSubtotal());
    }

    /**
     * Calculates the discount (based on customer loyalty points).
     * Uses PriceCalculator for consistent discount calculation.
     * 
     * @return Subtotal * (customer.getLoyaltyDiscount() / 100.0)
     */
    public double getDiscount() {
        if (totalsFrozen) {
            return frozenDiscount;
        }

        return PriceCalculator.calculateDiscount(getSubtotal(), customer.getLoyaltyDiscount());
    }

    /**
     * Calculates the total (subtotal + tax - discount).
     * Uses PriceCalculator for consistent total calculation.
     * 
     * @return Subtotal + Tax - Discount
     */
    public double getTotal() {
        if (totalsFrozen) {
            return frozenTotal;
        }

        return PriceCalculator.calculateTotal(getSubtotal(), getTax(), getDiscount());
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
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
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

    /**
     * Freezes monetary values for completed orders to ensure historic accuracy.
     *
     * @param subtotal       subtotal at completion time
     * @param tax            tax at completion time
     * @param discount       discount at completion time
     * @param total          total at completion time
     * @param discountRate   applied discount rate at completion time
     * @param earnedPoints   loyalty points earned for this order
     * @param completionTime timestamp when the order was completed
     */
    public void freezeTotals(double subtotal, double tax, double discount, double total,
            double discountRate, int earnedPoints, LocalDateTime completionTime) {
        if (totalsFrozen) {
            throw new IllegalStateException("Order totals are already frozen");
        }

        this.frozenSubtotal = subtotal;
        this.frozenTax = tax;
        this.frozenDiscount = discount;
        this.frozenTotal = total;
        this.frozenDiscountRate = discountRate;
        this.frozenEarnedPoints = earnedPoints;
        this.completionDate = completionTime;
        this.totalsFrozen = true;
    }

    /**
     * Indicates whether pricing totals have been frozen.
     *
     * @return true if totals are frozen, false otherwise
     */
    public boolean isTotalsFrozen() {
        return totalsFrozen;
    }

    /**
     * Gets the discount rate applied when the order was completed.
     *
     * @return discount rate percentage
     */
    public double getAppliedDiscountRate() {
        return totalsFrozen ? frozenDiscountRate : customer.getLoyaltyDiscount();
    }

    /**
     * Gets the loyalty points earned from this order.
     *
     * @return earned loyalty points
     */
    public int getEarnedPoints() {
        if (totalsFrozen) {
            return frozenEarnedPoints;
        }
        return PriceCalculator.calculateLoyaltyPoints(getTotal());
    }

    /**
     * Gets the completion timestamp for completed orders.
     *
     * @return completion timestamp, or null if order not completed
     */
    public LocalDateTime getCompletionDate() {
        return completionDate;
    }

    @Override
    public String toString() {
        return String.format(
                "Order{id='%s', customer='%s', items=%d, status=%s, date='%s', total=%.2f}",
                orderId, customer.getName(), items.size(), status,
                getFormattedOrderDate(), getTotal());
    }
}
