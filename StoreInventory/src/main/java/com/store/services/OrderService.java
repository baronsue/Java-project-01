package com.store.services;

import com.store.models.Order;
import com.store.models.Customer;
import com.store.models.Product;
import com.store.models.OrderItem;
import com.store.utils.ValidationUtils;
import com.store.utils.PriceCalculator;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/**
 * Service class for managing orders.
 * Coordinates between inventory and customers to process orders.
 * Handles order creation, processing, cancellation, and queries.
 * 
 * @author Student
 * @version 1.0
 */
public class OrderService {

    // Private fields
    private List<Order> orders;
    private InventoryService inventoryService;
    private CustomerService customerService;

    /**
     * Constructs a new OrderService with references to inventory and customer
     * services.
     * 
     * @param inventoryService Service for managing inventory (cannot be null)
     * @param customerService  Service for managing customers (cannot be null)
     * @throws IllegalArgumentException if either service is null
     */
    public OrderService(InventoryService inventoryService, CustomerService customerService) {
        if (!ValidationUtils.isNotNull(inventoryService)) {
            throw new IllegalArgumentException("InventoryService cannot be null");
        }
        if (!ValidationUtils.isNotNull(customerService)) {
            throw new IllegalArgumentException("CustomerService cannot be null");
        }

        this.inventoryService = inventoryService;
        this.customerService = customerService;
        this.orders = new ArrayList<>();
    }

    // Order Creation Methods

    /**
     * Creates a new order for a customer.
     * 
     * @param customer Customer placing the order (must exist in customerService)
     * @return The newly created Order
     * @throws IllegalArgumentException if customer is null or not registered
     */
    public Order createOrder(Customer customer) {
        Customer registeredCustomer = requireRegisteredCustomer(customer);
        Order order = new Order(generateOrderId(), registeredCustomer);
        orders.add(order);
        return order;
    }

    /**
     * Adds a product to an order.
     * 
     * @param order    Order to add product to (must exist and be PENDING)
     * @param product  Product to add (must exist in inventory)
     * @param quantity Quantity to add (must be > 0 and available in stock)
     * @throws IllegalArgumentException if validation fails
     */
    public void addProductToOrder(Order order, Product product, int quantity) {
        Order pendingOrder = requirePendingOrder(order, "add products to");
        Product inventoryProduct = requireInventoryProduct(product);
        validateQuantityAvailability(inventoryProduct, quantity);
        pendingOrder.addItem(new OrderItem(inventoryProduct, quantity));
    }

    // Order Processing Methods

    /**
     * Processes an order (completes payment).
     * Deducts stock, awards loyalty points, and changes status to COMPLETED.
     * 
     * @param order Order to process (must be PENDING with items)
     * @throws IllegalArgumentException if validation fails
     */
    public void processOrder(Order order) {
        Order pendingOrder = requirePendingOrder(order, "process");
        ensureOrderHasItems(pendingOrder);
        ensureSufficientStock(pendingOrder);

        double subtotal = pendingOrder.getSubtotal();
        double tax = pendingOrder.getTax();
        double discount = pendingOrder.getDiscount();
        double total = pendingOrder.getTotal();
        double discountRate = pendingOrder.getAppliedDiscountRate();
        int earnedPoints = PriceCalculator.calculateLoyaltyPoints(total);

        deductStock(pendingOrder);
        pendingOrder.getCustomer().addLoyaltyPoints(earnedPoints);
        pendingOrder.setStatus(Order.OrderStatus.COMPLETED);
        pendingOrder.freezeTotals(subtotal, tax, discount, total, discountRate,
                earnedPoints, LocalDateTime.now());
    }

    /**
     * Cancels an order.
     * Only PENDING orders can be cancelled. Stock is NOT restored.
     * 
     * @param order Order to cancel (must be PENDING)
     * @throws IllegalArgumentException if validation fails
     */
    public void cancelOrder(Order order) {
        Order pendingOrder = requirePendingOrder(order, "cancel");
        pendingOrder.setStatus(Order.OrderStatus.CANCELLED);
    }

    // Order Query Methods

    /**
     * Finds an order by its ID.
     * 
     * @param orderId ID of the order to find
     * @return Order with matching ID, or null if not found
     */
    public Order findOrderById(String orderId) {
        if (ValidationUtils.isNullOrEmpty(orderId)) {
            return null;
        }

        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    /**
     * Gets all orders for a specific customer.
     * 
     * @param customer Customer whose orders to retrieve
     * @return List of orders for the customer
     */
    public List<Order> getOrdersByCustomer(Customer customer) {
        List<Order> customerOrders = new ArrayList<>();

        if (!ValidationUtils.isNotNull(customer)) {
            return customerOrders;
        }

        for (Order order : orders) {
            if (order.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
                customerOrders.add(order);
            }
        }

        return customerOrders;
    }

    /**
     * Gets all orders with a specific status.
     * 
     * @param status Order status to filter by
     * @return List of orders with matching status
     */
    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        List<Order> statusOrders = new ArrayList<>();

        if (!ValidationUtils.isNotNull(status)) {
            return statusOrders;
        }

        for (Order order : orders) {
            if (order.getStatus() == status) {
                statusOrders.add(order);
            }
        }

        return statusOrders;
    }

    /**
     * Gets a copy of all orders in the system.
     * 
     * @return New ArrayList containing all orders
     */
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    // Statistics Methods

    /**
     * Calculates total revenue from all completed orders.
     * 
     * @return Sum of totals for COMPLETED orders
     */
    public double getTotalRevenue() {
        double totalRevenue = 0.0;

        for (Order order : orders) {
            if (order.getStatus() == Order.OrderStatus.COMPLETED) {
                totalRevenue += order.getTotal();
            }
        }

        return totalRevenue;
    }

    /**
     * Calculates revenue grouped by completion month.
     *
     * @return map of YearMonth to revenue totals
     */
    public Map<YearMonth, Double> getMonthlyRevenueSummary() {
        Map<YearMonth, Double> revenueByMonth = new TreeMap<>();

        for (Order order : orders) {
            if (order.getStatus() != Order.OrderStatus.COMPLETED) {
                continue;
            }

            LocalDateTime completionDate = order.getCompletionDate();
            if (completionDate == null) {
                continue;
            }

            YearMonth period = YearMonth.from(completionDate);
            revenueByMonth.merge(period, order.getTotal(), Double::sum);
        }

        return revenueByMonth;
    }

    /**
     * Gets revenue for a specific month.
     *
     * @param period {@link YearMonth} to query
     * @return revenue for the given month, or 0 if none
     */
    public double getMonthlyRevenue(YearMonth period) {
        if (period == null) {
            return 0.0;
        }
        return getMonthlyRevenueSummary().getOrDefault(period, 0.0);
    }

    /**
     * Gets revenue for a specific month in a year.
     *
     * @param year  the year of interest
     * @param month the month of interest (1-12)
     * @return revenue for the given month, or 0 if none
     */
    public double getMonthlyRevenue(int year, int month) {
        return getMonthlyRevenue(YearMonth.of(year, month));
    }

    /**
     * Gets the count of completed orders.
     * 
     * @return Number of COMPLETED orders
     */
    public int getTotalCompletedOrders() {
        int count = 0;

        for (Order order : orders) {
            if (order.getStatus() == Order.OrderStatus.COMPLETED) {
                count++;
            }
        }

        return count;
    }

    // Helper Methods

    /**
     * Generates a unique order ID.
     * Format: "O" followed by 3-digit number (e.g., "O001", "O002")
     * 
     * @return Generated order ID
     */
    private String generateOrderId() {
        return String.format("O%03d", orders.size() + 1);
    }

    private Customer requireRegisteredCustomer(Customer customer) {
        if (!ValidationUtils.isNotNull(customer)) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        Customer registeredCustomer = customerService.findCustomerById(customer.getCustomerId());
        if (registeredCustomer == null) {
            throw new IllegalArgumentException(
                    "Customer with ID " + customer.getCustomerId() + " is not registered");
        }
        return registeredCustomer;
    }

    private Order requireTrackedOrder(Order order) {
        if (!ValidationUtils.isNotNull(order)) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        Order existingOrder = findOrderById(order.getOrderId());
        if (existingOrder == null) {
            throw new IllegalArgumentException(
                    "Order with ID " + order.getOrderId() + " does not exist");
        }
        return existingOrder;
    }

    private Order requirePendingOrder(Order order, String action) {
        Order existingOrder = requireTrackedOrder(order);
        if (existingOrder.getStatus() != Order.OrderStatus.PENDING) {
            throw new IllegalArgumentException(
                    String.format("Cannot %s a %s order", action, existingOrder.getStatus()));
        }
        return existingOrder;
    }

    private Product requireInventoryProduct(Product product) {
        if (!ValidationUtils.isNotNull(product)) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        Product inventoryProduct = inventoryService.findProductById(product.getProductId());
        if (inventoryProduct == null) {
            throw new IllegalArgumentException(
                    "Product with ID " + product.getProductId() + " not found in inventory");
        }
        return inventoryProduct;
    }

    private void validateQuantityAvailability(Product product, int quantity) {
        if (!ValidationUtils.isPositiveQuantity(quantity)) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        if (product.getStockQuantity() < quantity) {
            throw new IllegalArgumentException(
                    String.format("Insufficient stock for product %s. Available: %d, Requested: %d",
                            product.getName(), product.getStockQuantity(), quantity));
        }
    }

    private void ensureOrderHasItems(Order order) {
        if (order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Cannot process an empty order");
        }
    }

    private void ensureSufficientStock(Order order) {
        for (OrderItem item : order.getItems()) {
            Product product = inventoryService.findProductById(item.getProduct().getProductId());
            if (product == null || product.getStockQuantity() < item.getQuantity()) {
                throw new IllegalArgumentException(
                        "Insufficient stock for product: " + item.getProduct().getName());
            }
        }
    }

    private void deductStock(Order order) {
        for (OrderItem item : order.getItems()) {
            Product product = inventoryService.findProductById(item.getProduct().getProductId());
            if (product != null) {
                product.reduceStock(item.getQuantity());
            }
        }
    }

    /**
     * Gets the total number of orders.
     * Bonus method for reporting.
     * 
     * @return Total order count
     */
    public int getOrderCount() {
        return orders.size();
    }

    /**
     * Gets the average order value for completed orders.
     * Bonus method for analytics.
     * 
     * @return Average order value, or 0 if no completed orders
     */
    public double getAverageOrderValue() {
        int completedCount = getTotalCompletedOrders();
        if (completedCount == 0) {
            return 0.0;
        }

        return getTotalRevenue() / completedCount;
    }

    /**
     * Gets the most recent orders.
     * Bonus method for dashboard display.
     * 
     * @param limit Maximum number of orders to return
     * @return List of most recent orders (newest first)
     */
    public List<Order> getRecentOrders(int limit) {
        List<Order> recentOrders = new ArrayList<>();

        // Add orders in reverse order (newest first)
        for (int i = orders.size() - 1; i >= 0 && recentOrders.size() < limit; i--) {
            recentOrders.add(orders.get(i));
        }

        return recentOrders;
    }
}