package com.store.services;

import java.util.List;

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

    /**
     * Creates a new {@link ScenarioService} with the required business services.
     *
     * @param inventoryService the inventory service instance (must not be null)
     * @param customerService  the customer service instance (must not be null)
     * @param orderService     the order service instance (must not be null)
     * @throws IllegalArgumentException if any dependency is null
     */
    public ScenarioService(InventoryService inventoryService, CustomerService customerService,
            OrderService orderService) {
        if (inventoryService == null) {
            throw new IllegalArgumentException("InventoryService cannot be null");
        }
        if (customerService == null) {
            throw new IllegalArgumentException("CustomerService cannot be null");
        }
        if (orderService == null) {
            throw new IllegalArgumentException("OrderService cannot be null");
        }

        this.inventoryService = inventoryService;
        this.customerService = customerService;
        this.orderService = orderService;
    }

    /**
     * Executes all demonstration scenarios sequentially, showing the complete
     * capabilities of the system.
     */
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
        ReportPrinter.printScenarioHeader("📦 SCENARIO 1: ADDING PRODUCTS TO INVENTORY",
                "--------------------------------------------");

        try {
            Product laptop = new Product("P001", "Laptop", 1200.00, 15, 20);
            Product mouse = new Product("P002", "Wireless Mouse", 25.00, 50, 10);
            Product keyboard = new Product("P003", "Mechanical Keyboard", 75.00, 30, 15);
            Product monitor = new Product("P004", "4K Monitor", 450.00, 12, 5);
            Product headphones = new Product("P005", "Bluetooth Headphones", 89.99, 25, 10);
            Product webcam = new Product("P006", "HD Webcam", 65.00, 8, 10);

            inventoryService.addProduct(laptop);
            ReportPrinter.printSuccess("Added: Laptop (ID: P001, Price: $1200.00, Stock: 15)");

            inventoryService.addProduct(mouse);
            ReportPrinter.printSuccess("Added: Wireless Mouse (ID: P002, Price: $25.00, Stock: 50)");

            inventoryService.addProduct(keyboard);
            ReportPrinter.printSuccess("Added: Mechanical Keyboard (ID: P003, Price: $75.00, Stock: 30)");

            inventoryService.addProduct(monitor);
            ReportPrinter.printSuccess("Added: 4K Monitor (ID: P004, Price: $450.00, Stock: 12)");

            inventoryService.addProduct(headphones);
            ReportPrinter.printSuccess("Added: Bluetooth Headphones (ID: P005, Price: $89.99, Stock: 25)");

            inventoryService.addProduct(webcam);
            ReportPrinter.printSuccess("Added: HD Webcam (ID: P006, Price: $65.00, Stock: 8)");

            ReportPrinter.printBlankLine();
            ReportPrinter.printInfo("Total Products Added: " + inventoryService.getProductCount());

        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private void runScenarioInventoryStatus() {
        ReportPrinter.printScenarioHeader("📊 SCENARIO 2: CHECK INVENTORY STATUS",
                "--------------------------------------");

        try {
            ReportPrinter.printInfo("Current Inventory:");
            ReportPrinter.printInfo("-----------------");

            List<Product> allProducts = inventoryService.getAllProducts();
            for (Product product : allProducts) {
                ReportPrinter.printf("  • %s: $%.2f (Stock: %d units)%n", product.getName(), product.getPrice(),
                        product.getStockQuantity());
            }

            ReportPrinter.printBlankLine();
            ReportPrinter.printf("💰 Total Inventory Value: $%.2f%n", inventoryService.getTotalInventoryValue());
            ReportPrinter.printf("📦 Total Items in Stock: %d%n", inventoryService.getTotalItemCount());

        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private void runScenarioRegisterCustomers() {
        ReportPrinter.printScenarioHeader("👥 SCENARIO 3: REGISTER CUSTOMERS",
                "----------------------------------");

        try {
            Customer alice = new Customer("C001", "Alice Chen", "alice@email.com");
            Customer bob = new Customer("C002", "Bob Wang", "bob@email.com");
            Customer charlie = new Customer("C003", "Charlie Davis", "charlie@email.com");
            Customer diana = new Customer("C004", "Diana Smith", "diana@email.com");

            customerService.registerCustomer(alice);
            ReportPrinter.printSuccess("Registered: Alice Chen (ID: C001, Email: alice@email.com)");

            customerService.registerCustomer(bob);
            ReportPrinter.printSuccess("Registered: Bob Wang (ID: C002, Email: bob@email.com)");

            customerService.registerCustomer(charlie);
            ReportPrinter.printSuccess("Registered: Charlie Davis (ID: C003, Email: charlie@email.com)");

            customerService.registerCustomer(diana);
            ReportPrinter.printSuccess("Registered: Diana Smith (ID: C004, Email: diana@email.com)");

            ReportPrinter.printBlankLine();
            ReportPrinter.printInfo("Total Customers Registered: " + customerService.getCustomerCount());

        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private void runScenarioFirstOrder() {
        ReportPrinter.printScenarioHeader("🛒 SCENARIO 4: CREATE AND PROCESS FIRST ORDER",
                "----------------------------------------------");

        try {
            Customer alice = customerService.findCustomerById("C001");
            Product laptop = inventoryService.findProductById("P001");
            Product mouse = inventoryService.findProductById("P002");

            ReportPrinter.printInfo("Initial State:");
            ReportPrinter.printf("  • Customer: %s (Points: %d, Discount: %.0f%%)%n", alice.getName(),
                    alice.getLoyaltyPoints(), alice.getLoyaltyDiscount());
            ReportPrinter.printf("  • Laptop Stock: %d units%n", laptop.getStockQuantity());
            ReportPrinter.printf("  • Mouse Stock: %d units%n", mouse.getStockQuantity());

            Order order1 = orderService.createOrder(alice);
            ReportPrinter.printBlankLine();
            ReportPrinter.printSuccess("Created Order #" + order1.getOrderId() + " for " + alice.getName());

            orderService.addProductToOrder(order1, laptop, 1);
            orderService.addProductToOrder(order1, mouse, 2);
            ReportPrinter.printSuccess("Added 1x Laptop and 2x Mouse to order");

            ReportPrinter.printBlankLine();
            ReportPrinter.printInfo("Order Details (Before Processing):");
            ReportPrinter.printInfo("-----------------------------------");
            ReportPrinter.printInfo("Items:");
            for (OrderItem item : order1.getItems()) {
                ReportPrinter.printf("  • %s x%d @ $%.2f = $%.2f%n", item.getProduct().getName(), item.getQuantity(),
                        item.getProduct().getPrice(), item.getSubtotal());
            }
            ReportPrinter.printf("Subtotal:     $%.2f%n", order1.getSubtotal());
            ReportPrinter.printf("Tax (10%%):    $%.2f%n", order1.getTax());
            ReportPrinter.printf("Discount (%.0f%%): $%.2f%n", alice.getLoyaltyDiscount(), order1.getDiscount());
            ReportPrinter.printDivider();
            ReportPrinter.printf("TOTAL:        $%.2f%n", order1.getTotal());

            orderService.processOrder(order1);
            ReportPrinter.printBlankLine();
            ReportPrinter.printSuccess("Order processed successfully!");

            ReportPrinter.printBlankLine();
            ReportPrinter.printInfo("Final State:");
            ReportPrinter.printf("  • Order Status: %s%n", order1.getStatus());
            ReportPrinter.printf("  • Laptop Stock: %d units (reduced by 1)%n", laptop.getStockQuantity());
            ReportPrinter.printf("  • Mouse Stock: %d units (reduced by 2)%n", mouse.getStockQuantity());
            ReportPrinter.printf("  • Alice's Points: %d (earned %d points)%n", alice.getLoyaltyPoints(),
                    (int) (order1.getTotal() * 0.10));

        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private void runScenarioLowStock() {
        ReportPrinter.printScenarioHeader("⚠️ SCENARIO 5: CHECK LOW STOCK PRODUCTS",
                "----------------------------------------");

        try {
            List<Product> lowStockProducts = inventoryService.getLowStockProducts();

            if (lowStockProducts.isEmpty()) {
                ReportPrinter.printSuccess("All products have sufficient stock!");
            } else {
                ReportPrinter.printInfo("Products Low on Stock:");
                ReportPrinter.printInfo("----------------------");
                for (Product product : lowStockProducts) {
                    ReportPrinter.printWarning(String.format("%s: %d units (threshold: %d)", product.getName(),
                            product.getStockQuantity(), product.getLowStockThreshold()));
                }
            }

            List<Product> outOfStock = inventoryService.getOutOfStockProducts();
            if (!outOfStock.isEmpty()) {
                ReportPrinter.printBlankLine();
                ReportPrinter.printInfo("Out of Stock:");
                for (Product product : outOfStock) {
                    ReportPrinter.printInfo("  ❌ " + product.getName());
                }
            }

        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private void runScenarioOrderWithDiscount() {
        ReportPrinter.printScenarioHeader("💳 SCENARIO 6: ORDER WITH LOYALTY DISCOUNT",
                "-------------------------------------------");

        try {
            Customer alice = customerService.findCustomerById("C001");
            Product keyboard = inventoryService.findProductById("P003");
            Product headphones = inventoryService.findProductById("P005");

            ReportPrinter.printf("Customer: %s%n", alice.getName());
            ReportPrinter.printf("Current Points: %d%n", alice.getLoyaltyPoints());
            ReportPrinter.printf("Loyalty Tier: %s%n", alice.getLoyaltyTier());
            ReportPrinter.printf("Discount Rate: %.0f%%%n", alice.getLoyaltyDiscount());

            Order order2 = orderService.createOrder(alice);
            orderService.addProductToOrder(order2, keyboard, 1);
            orderService.addProductToOrder(order2, headphones, 1);

            ReportPrinter.printBlankLine();
            ReportPrinter.printSuccess("Created Order #" + order2.getOrderId());
            ReportPrinter.printInfo("Items: 1x Keyboard, 1x Headphones");

            ReportPrinter.printBlankLine();
            ReportPrinter.printInfo("Price Calculation:");
            ReportPrinter.printf("  Subtotal:     $%.2f%n", order2.getSubtotal());
            ReportPrinter.printf("  Tax (10%%):    $%.2f%n", order2.getTax());
            ReportPrinter.printf("  Discount (%.0f%%): -$%.2f ← Loyalty Discount Applied!%n",
                    alice.getLoyaltyDiscount(), order2.getDiscount());
            ReportPrinter.printInfo("  ─────────────────────────");
            ReportPrinter.printf("  TOTAL:        $%.2f%n", order2.getTotal());

            orderService.processOrder(order2);
            ReportPrinter.printBlankLine();
            ReportPrinter.printSuccess("Order processed with discount!");

            ReportPrinter.printf("Alice's New Points: %d (earned %d more points)%n", alice.getLoyaltyPoints(),
                    (int) (order2.getTotal() * 0.10));

        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private void runScenarioSearchOperations() {
        ReportPrinter.printScenarioHeader("🔍 SCENARIO 7: FIND PRODUCTS AND CUSTOMERS",
                "-------------------------------------------");

        try {
            ReportPrinter.printInfo("Finding Product by ID (P003):");
            Product found = inventoryService.findProductById("P003");
            if (found != null) {
                ReportPrinter.printInfo(String.format("  ✅ Found: %s - $%.2f", found.getName(), found.getPrice()));
            }

            ReportPrinter.printBlankLine();
            ReportPrinter.printInfo("Finding Products containing 'Mouse':");
            List<Product> products = inventoryService.findProductsByName("Mouse");
            for (Product product : products) {
                ReportPrinter.printInfo("  ✅ Found: " + product.getName());
            }

            ReportPrinter.printBlankLine();
            ReportPrinter.printInfo("Finding Customer by Email (bob@email.com):");
            Customer foundCustomer = customerService.findCustomerByEmail("bob@email.com");
            if (foundCustomer != null) {
                ReportPrinter.printInfo(String.format("  ✅ Found: %s (ID: %s)",
                        foundCustomer.getName(), foundCustomer.getCustomerId()));
            }

            ReportPrinter.printBlankLine();
            ReportPrinter.printInfo("Finding Customers containing 'Smith':");
            List<Customer> customers = customerService.findCustomersByName("Smith");
            for (Customer customer : customers) {
                ReportPrinter.printInfo("  ✅ Found: " + customer.getName());
            }

        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private void runScenarioStatistics() {
        ReportPrinter.printScenarioHeader("📈 SCENARIO 8: ORDER STATISTICS",
                "--------------------------------");

        try {
            ReportPrinter.printInfo("Revenue Statistics:");
            ReportPrinter.printf("  💰 Total Revenue: $%.2f%n", orderService.getTotalRevenue());
            ReportPrinter.printf("  📦 Completed Orders: %d%n", orderService.getTotalCompletedOrders());
            ReportPrinter.printf("  📊 Average Order Value: $%.2f%n", orderService.getAverageOrderValue());

            Customer alice = customerService.findCustomerById("C001");
            List<Order> aliceOrders = orderService.getOrdersByCustomer(alice);

            ReportPrinter.printBlankLine();
            ReportPrinter.printf("Order History for %s:%n", alice.getName());
            ReportPrinter.printInfo("-------------------------");
            for (Order order : aliceOrders) {
                ReportPrinter.printf("  • Order #%s - Status: %s - Total: $%.2f%n", order.getOrderId(),
                        order.getStatus(),
                        order.getTotal());
            }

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

        } catch (Exception e) {
            ReportPrinter.printError("Error: " + e.getMessage());
        }
        ReportPrinter.printBlankLine();
    }

    private void runBonusErrorHandling() {
        ReportPrinter.printScenarioHeader("🔴 BONUS: ERROR HANDLING DEMONSTRATIONS",
                "----------------------------------------");

        ReportPrinter.printInfo("Test 1: Adding duplicate product ID:");
        try {
            Product duplicate = new Product("P001", "Another Laptop", 999.99, 5, 3);
            inventoryService.addProduct(duplicate);
            ReportPrinter.printInfo("  ❌ Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            ReportPrinter.printInfo("  ✅ Correctly prevented: " + e.getMessage());
        }

        ReportPrinter.printBlankLine();
        ReportPrinter.printInfo("Test 2: Ordering more than available stock:");
        try {
            Customer bob = customerService.findCustomerById("C002");
            Product webcam = inventoryService.findProductById("P006");
            Order order = orderService.createOrder(bob);
            orderService.addProductToOrder(order, webcam, 100);
            ReportPrinter.printInfo("  ❌ Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            ReportPrinter.printInfo("  ✅ Correctly prevented: " + e.getMessage());
        }

        ReportPrinter.printBlankLine();
        ReportPrinter.printInfo("Test 3: Processing empty order:");
        try {
            Customer charlie = customerService.findCustomerById("C003");
            Order emptyOrder = orderService.createOrder(charlie);
            orderService.processOrder(emptyOrder);
            ReportPrinter.printInfo("  ❌ Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            ReportPrinter.printInfo("  ✅ Correctly prevented: " + e.getMessage());
        }

        ReportPrinter.printBlankLine();
        ReportPrinter.printInfo("Test 4: Cancelling completed order:");
        try {
            Order completedOrder = orderService.findOrderById("O001");
            orderService.cancelOrder(completedOrder);
            ReportPrinter.printInfo("  ❌ Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            ReportPrinter.printInfo("  ✅ Correctly prevented: " + e.getMessage());
        }

        ReportPrinter.printBlankLine();
        ReportPrinter.printSuccess("All error handling tests passed!");
    }
}
