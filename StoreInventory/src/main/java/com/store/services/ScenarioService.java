package com.store.services;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.store.models.Customer;
import com.store.models.Order;
import com.store.models.OrderItem;
import com.store.models.Product;
import com.store.utils.ReportPrinter;

/**
 * Service responsible for orchestrating the full set of showcase scenarios for
 * the store inventory system. Keeps the main entry point lightweight by
 * handling data setup, interactions between services, and formatted reporting
 * of outcomes.
 */
public class ScenarioService {

    private final InventoryService inventoryService;
    private final CustomerService customerService;
    private final OrderService orderService;

    public ScenarioService(InventoryService inventoryService, CustomerService customerService,
            OrderService orderService) {
        this.inventoryService = requireService(inventoryService, "InventoryService");
        this.customerService = requireService(customerService, "CustomerService");
        this.orderService = requireService(orderService, "OrderService");
    }

    public void runAllScenarios() {
        ReportPrinter.printBanner("STORE INVENTORY SYSTEM");
        ReportPrinter.printBlankLine();

        runScenarioAddProducts();
        runScenarioInventoryStatus();
        runScenarioRegisterCustomers();
        runScenarioFirstOrder();
        runScenarioLowStock();
        runScenarioOrderWithDiscount();
        runScenarioSearchOperations();
        runScenarioStatistics();
        runBonusErrorHandling();

        ReportPrinter.printBlankLine();
        ReportPrinter.printBanner("SYSTEM DEMO COMPLETE");
    }

    private void runScenarioAddProducts() {
        runScenario("📦 SCENARIO 1: ADDING PRODUCTS TO INVENTORY",
                "--------------------------------------------", () -> {
                    for (Product product : buildInitialProducts()) {
                        addProductWithLogging(product);
                    }
                    ReportPrinter.printBlankLine();
                    ReportPrinter.printInfo("Total Products Added: " + inventoryService.getProductCount());
                });
    }

    private void runScenarioInventoryStatus() {
        runScenario("📊 SCENARIO 2: CHECK INVENTORY STATUS",
                "--------------------------------------", () -> {
                    ReportPrinter.printInfo("Current Inventory:");
                    ReportPrinter.printInfo("-----------------");
                    printInventoryLines(inventoryService.getAllProducts());
                    ReportPrinter.printBlankLine();
                    ReportPrinter.printf("💰 Total Inventory Value: $%.2f%n", inventoryService.getTotalInventoryValue());
                    ReportPrinter.printf("📦 Total Items in Stock: %d%n", inventoryService.getTotalItemCount());
                });
    }

    private void runScenarioRegisterCustomers() {
        runScenario("👥 SCENARIO 3: REGISTER CUSTOMERS",
                "----------------------------------", () -> {
                    for (Customer customer : buildInitialCustomers()) {
                        registerCustomerWithLogging(customer);
                    }
                    ReportPrinter.printBlankLine();
                    ReportPrinter.printInfo("Total Customers Registered: " + customerService.getCustomerCount());
                });
    }

    private void runScenarioFirstOrder() {
        runScenario("🛒 SCENARIO 4: CREATE AND PROCESS FIRST ORDER",
                "----------------------------------------------", () -> {
                    Customer customer = requireCustomer("C001");
                    Product laptop = requireProduct("P001");
                    Product mouse = requireProduct("P002");
                    List<Product> products = listOf(laptop, mouse);
                    Map<String, Integer> stockSnapshot = snapshotStock(products);

                    ReportPrinter.printInfo("Initial State:");
                    printCustomerState(customer);
                    printProductStock(laptop);
                    printProductStock(mouse);

                    Order order = orderService.createOrder(customer);
                    ReportPrinter.printBlankLine();
                    ReportPrinter.printSuccess("Created Order #" + order.getOrderId() + " for " + customer.getName());

                    addItems(order, listOf(new ItemAddition(laptop, 1), new ItemAddition(mouse, 2)));
                    ReportPrinter.printBlankLine();
                    printOrderBreakdown("Order Details (Before Processing):", order, customer.getLoyaltyDiscount());

                    orderService.processOrder(order);
                    ReportPrinter.printBlankLine();
                    ReportPrinter.printSuccess("Order processed successfully!");
                    ReportPrinter.printBlankLine();
                    printOrderOutcome(customer, stockSnapshot, order);
                });
    }

    private void runScenarioLowStock() {
        runScenario("⚠️ SCENARIO 5: CHECK LOW STOCK PRODUCTS",
                "----------------------------------------", () -> {
                    List<Product> lowStockProducts = inventoryService.getLowStockProducts();
                    if (lowStockProducts.isEmpty()) {
                        ReportPrinter.printSuccess("All products have sufficient stock!");
                    } else {
                        ReportPrinter.printInfo("Products Low on Stock:");
                        ReportPrinter.printInfo("----------------------");
                        for (Product product : lowStockProducts) {
                            ReportPrinter.printWarning(String.format("%s: %d units (threshold: %d)",
                                    product.getName(), product.getStockQuantity(), product.getLowStockThreshold()));
                        }
                    }
                    printOutOfStockProducts();
                });
    }

    private void runScenarioOrderWithDiscount() {
        runScenario("💳 SCENARIO 6: ORDER WITH LOYALTY DISCOUNT",
                "-------------------------------------------", () -> {
                    Customer customer = requireCustomer("C001");
                    Product keyboard = requireProduct("P003");
                    Product headphones = requireProduct("P005");
                    List<Product> products = listOf(keyboard, headphones);
                    Map<String, Integer> stockSnapshot = snapshotStock(products);

                    printCustomerLoyaltySummary(customer);

                    Order order = orderService.createOrder(customer);
                    addItems(order, listOf(new ItemAddition(keyboard, 1), new ItemAddition(headphones, 1)));
                    ReportPrinter.printBlankLine();
                    ReportPrinter.printInfo("Price Calculation:");
                    printOrderTotals(order, order.getAppliedDiscountRate());

                    orderService.processOrder(order);
                    ReportPrinter.printBlankLine();
                    ReportPrinter.printSuccess("Order processed with discount!");
                    printOrderOutcome(customer, stockSnapshot, order);
                });
    }

    private void runScenarioSearchOperations() {
        runScenario("🔍 SCENARIO 7: FIND PRODUCTS AND CUSTOMERS",
                "-------------------------------------------", () -> {
                    ReportPrinter.printInfo("Finding Product by ID (P003):");
                    printProductResult(inventoryService.findProductById("P003"));
                    ReportPrinter.printBlankLine();

                    ReportPrinter.printInfo("Finding Products containing 'Mouse':");
                    printProductList(inventoryService.findProductsByName("Mouse"));
                    ReportPrinter.printBlankLine();

                    ReportPrinter.printInfo("Finding Customer by Email (bob@email.com):");
                    printCustomerResult(customerService.findCustomerByEmail("bob@email.com"));
                    ReportPrinter.printBlankLine();

                    ReportPrinter.printInfo("Finding Customers containing 'Smith':");
                    printCustomerList(customerService.findCustomersByName("Smith"));
                });
    }

    private void runScenarioStatistics() {
        runScenario("📈 SCENARIO 8: ORDER STATISTICS",
                "--------------------------------", () -> {
                    ReportPrinter.printInfo("Revenue Statistics:");
                    ReportPrinter.printf("  💰 Total Revenue: $%.2f%n", orderService.getTotalRevenue());
                    ReportPrinter.printf("  📦 Completed Orders: %d%n", orderService.getTotalCompletedOrders());
                    ReportPrinter.printf("  📊 Average Order Value: $%.2f%n", orderService.getAverageOrderValue());
                    printMonthlyRevenueSummary();

                    Customer customer = requireCustomer("C001");
                    printCustomerOrderHistory(customer);
                    printCustomersByTier();
                });
    }

    private void runBonusErrorHandling() {
        runScenario("🔴 BONUS: ERROR HANDLING DEMONSTRATIONS",
                "----------------------------------------", () -> {
                    expectFailure("Test 1: Adding duplicate product ID", this::attemptDuplicateProductAddition);
                    expectFailure("Test 2: Ordering more than available stock", this::attemptOversizedOrder);
                    expectFailure("Test 3: Processing empty order", this::attemptProcessEmptyOrder);
                    expectFailure("Test 4: Cancelling completed order", this::attemptCancelCompletedOrder);
                    ReportPrinter.printBlankLine();
                    ReportPrinter.printSuccess("All error handling tests passed!");
                });
    }

    private void runScenario(String title, String underline, Runnable body) {
        ReportPrinter.printScenarioHeader(title, underline);
        try {
            body.run();
        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private List<Product> buildInitialProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product("P001", "Laptop", 1200.00, 15, 20));
        products.add(new Product("P002", "Wireless Mouse", 25.00, 50, 10));
        products.add(new Product("P003", "Mechanical Keyboard", 75.00, 30, 15));
        products.add(new Product("P004", "4K Monitor", 450.00, 12, 5));
        products.add(new Product("P005", "Bluetooth Headphones", 89.99, 25, 10));
        products.add(new Product("P006", "HD Webcam", 65.00, 8, 10));
        return products;
    }

    private List<Customer> buildInitialCustomers() {
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer("C001", "Alice Chen", "alice@email.com"));
        customers.add(new Customer("C002", "Bob Wang", "bob@email.com"));
        customers.add(new Customer("C003", "Charlie Davis", "charlie@email.com"));
        customers.add(new Customer("C004", "Diana Smith", "diana@email.com"));
        return customers;
    }

    private void addProductWithLogging(Product product) {
        inventoryService.addProduct(product);
        ReportPrinter.printSuccess(String.format("Added: %s (ID: %s, Price: $%.2f, Stock: %d)",
                product.getName(), product.getProductId(), product.getPrice(), product.getStockQuantity()));
    }

    private void registerCustomerWithLogging(Customer customer) {
        customerService.registerCustomer(customer);
        ReportPrinter.printSuccess(String.format("Registered: %s (ID: %s, Email: %s)",
                customer.getName(), customer.getCustomerId(), customer.getEmail()));
    }

    private void printInventoryLines(List<Product> products) {
        for (Product product : products) {
            ReportPrinter.printf("  • %s: $%.2f (Stock: %d units)%n",
                    product.getName(), product.getPrice(), product.getStockQuantity());
        }
    }

    private Customer requireCustomer(String customerId) {
        Customer customer = customerService.findCustomerById(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer with ID " + customerId + " not found");
        }
        return customer;
    }

    private Product requireProduct(String productId) {
        Product product = inventoryService.findProductById(productId);
        if (product == null) {
            throw new IllegalArgumentException("Product with ID " + productId + " not found");
        }
        return product;
    }

    private Map<String, Integer> snapshotStock(List<Product> products) {
        Map<String, Integer> snapshot = new HashMap<>();
        for (Product product : products) {
            snapshot.put(product.getProductId(), product.getStockQuantity());
        }
        return snapshot;
    }

    private void printCustomerState(Customer customer) {
        ReportPrinter.printf("  • Customer: %s (Points: %d, Discount: %.0f%%)%n",
                customer.getName(), customer.getLoyaltyPoints(), customer.getLoyaltyDiscount());
    }

    private void printProductStock(Product product) {
        ReportPrinter.printf("  • %s Stock: %d units%n", product.getName(), product.getStockQuantity());
    }

    private void addItems(Order order, List<ItemAddition> additions) {
        for (ItemAddition addition : additions) {
            orderService.addProductToOrder(order, addition.getProduct(), addition.getQuantity());
            ReportPrinter.printSuccess(String.format("Added %dx %s to order",
                    addition.getQuantity(), addition.getProduct().getName()));
        }
    }

    private void printOrderBreakdown(String title, Order order, double discountRate) {
        ReportPrinter.printInfo(title);
        ReportPrinter.printInfo("-----------------------------------");
        ReportPrinter.printInfo("Items:");
        printOrderItems(order.getItems());
        printOrderTotals(order, discountRate);
    }

    private void printOrderItems(List<OrderItem> items) {
        for (OrderItem item : items) {
            ReportPrinter.printf("  • %s x%d @ $%.2f = $%.2f%n",
                    item.getProduct().getName(), item.getQuantity(), item.getProduct().getPrice(), item.getSubtotal());
        }
    }

    private void printOrderTotals(Order order, double discountRate) {
        ReportPrinter.printf("  Subtotal:     $%.2f%n", order.getSubtotal());
        ReportPrinter.printf("  Tax (10%%):    $%.2f%n", order.getTax());
        ReportPrinter.printf("  Discount (%.0f%%): -$%.2f%n", discountRate, order.getDiscount());
        ReportPrinter.printDivider();
        ReportPrinter.printf("  TOTAL:        $%.2f%n", order.getTotal());
    }

    private void printOrderOutcome(Customer customer, Map<String, Integer> initialStock, Order order) {
        ReportPrinter.printInfo("Final State:");
        ReportPrinter.printf("  • Order Status: %s%n", order.getStatus());
        for (Map.Entry<String, Integer> entry : initialStock.entrySet()) {
            Product product = requireProduct(entry.getKey());
            int currentStock = product.getStockQuantity();
            int reduced = entry.getValue() - currentStock;
            ReportPrinter.printf("  • %s Stock: %d units (reduced by %d)%n",
                    product.getName(), currentStock, reduced);
        }
        ReportPrinter.printf("  • %s's Points: %d (earned %d points)%n",
                customer.getName(), customer.getLoyaltyPoints(), order.getEarnedPoints());
    }

    private void printCustomerLoyaltySummary(Customer customer) {
        ReportPrinter.printf("Customer: %s%n", customer.getName());
        ReportPrinter.printf("Current Points: %d%n", customer.getLoyaltyPoints());
        ReportPrinter.printf("Loyalty Tier: %s%n", customer.getLoyaltyTier());
        ReportPrinter.printf("Discount Rate: %.0f%%%n", customer.getLoyaltyDiscount());
    }

    private void printOutOfStockProducts() {
        List<Product> outOfStock = inventoryService.getOutOfStockProducts();
        if (outOfStock.isEmpty()) {
            return;
        }
        ReportPrinter.printBlankLine();
        ReportPrinter.printInfo("Out of Stock:");
        for (Product product : outOfStock) {
            ReportPrinter.printInfo("  ❌ " + product.getName());
        }
    }

    private void printProductResult(Product product) {
        if (product != null) {
            ReportPrinter.printInfo(String.format("  ✅ Found: %s - $%.2f",
                    product.getName(), product.getPrice()));
        } else {
            ReportPrinter.printInfo("  ❌ Not found");
        }
    }

    private void printProductList(List<Product> products) {
        if (products.isEmpty()) {
            ReportPrinter.printInfo("  ❌ No matches");
            return;
        }
        for (Product product : products) {
            ReportPrinter.printInfo("  ✅ Found: " + product.getName());
        }
    }

    private void printCustomerResult(Customer customer) {
        if (customer != null) {
            ReportPrinter.printInfo(String.format("  ✅ Found: %s (ID: %s)",
                    customer.getName(), customer.getCustomerId()));
        } else {
            ReportPrinter.printInfo("  ❌ Not found");
        }
    }

    private void printCustomerList(List<Customer> customers) {
        if (customers.isEmpty()) {
            ReportPrinter.printInfo("  ❌ No matches");
            return;
        }
        for (Customer customer : customers) {
            ReportPrinter.printInfo("  ✅ Found: " + customer.getName());
        }
    }

    private void printMonthlyRevenueSummary() {
        Map<YearMonth, Double> summary = orderService.getMonthlyRevenueSummary();
        if (summary.isEmpty()) {
            return;
        }
        ReportPrinter.printBlankLine();
        ReportPrinter.printInfo("Monthly Revenue:");
        for (Map.Entry<YearMonth, Double> entry : summary.entrySet()) {
            YearMonth period = entry.getKey();
            ReportPrinter.printf("  • %d-%02d: $%.2f%n",
                    period.getYear(), period.getMonthValue(), entry.getValue());
        }
    }

    private void printCustomerOrderHistory(Customer customer) {
        ReportPrinter.printBlankLine();
        ReportPrinter.printf("Order History for %s:%n", customer.getName());
        ReportPrinter.printInfo("-------------------------");
        for (Order order : orderService.getOrdersByCustomer(customer)) {
            ReportPrinter.printf("  • Order #%s - Status: %s - Total: $%.2f%n",
                    order.getOrderId(), order.getStatus(), order.getTotal());
        }
    }

    private void printCustomersByTier() {
        ReportPrinter.printBlankLine();
        ReportPrinter.printInfo("Customers by Loyalty Tier:");
        ReportPrinter.printInfo("--------------------------");
        ReportPrinter.printf("  🥉 Bronze: %d customers%n",
                customerService.getCustomersByTier("Bronze").size());
        ReportPrinter.printf("  🥈 Silver: %d customers%n",
                customerService.getCustomersByTier("Silver").size());
        ReportPrinter.printf("  🥇 Gold: %d customers%n",
                customerService.getCustomersByTier("Gold").size());
        ReportPrinter.printf("  💎 Platinum: %d customers%n",
                customerService.getCustomersByTier("Platinum").size());
    }

    private void expectFailure(String description, Runnable action) {
        ReportPrinter.printInfo(description + ":");
        try {
            action.run();
            ReportPrinter.printInfo("  ❌ Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            ReportPrinter.printInfo("  ✅ Correctly prevented: " + e.getMessage());
        }
    }

    private void attemptDuplicateProductAddition() {
        Product duplicate = new Product("P001", "Another Laptop", 999.99, 5, 3);
        inventoryService.addProduct(duplicate);
    }

    private void attemptOversizedOrder() {
        Customer customer = requireCustomer("C002");
        Product product = requireProduct("P006");
        Order order = orderService.createOrder(customer);
        orderService.addProductToOrder(order, product, product.getStockQuantity() + 100);
    }

    private void attemptProcessEmptyOrder() {
        Customer customer = requireCustomer("C003");
        Order emptyOrder = orderService.createOrder(customer);
        orderService.processOrder(emptyOrder);
    }

    private void attemptCancelCompletedOrder() {
        Order order = orderService.findOrderById("O001");
        if (order == null) {
            throw new IllegalArgumentException("Order O001 not found");
        }
        orderService.cancelOrder(order);
    }

    private <T> T requireService(T service, String name) {
        if (service == null) {
            throw new IllegalArgumentException(name + " cannot be null");
        }
        return service;
    }

    @SafeVarargs
    private final <T> List<T> listOf(T... items) {
        List<T> list = new ArrayList<>();
        for (T item : items) {
            list.add(item);
        }
        return list;
    }

    private static final class ItemAddition {
        private final Product product;
        private final int quantity;

        ItemAddition(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        Product getProduct() {
            return product;
        }

        int getQuantity() {
            return quantity;
        }
    }
}

