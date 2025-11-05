# Store Inventory Project - Technical Requirements 📋

**Read this document carefully. It contains ALL technical specifications you need.**

---

## 🎯 Package Structure (EXACT - DO NOT CHANGE)

```
StoreInventory/
└── src/
    └── main/
        └── java/
            └── com/
                └── store/
                    ├── models/
                    │   ├── Product.java
                    │   ├── Customer.java
                    │   ├── OrderItem.java
                    │   └── Order.java
                    ├── services/
                    │   ├── InventoryService.java
                    │   ├── CustomerService.java
                    │   └── OrderService.java
                    ├── utils/
                    │   ├── ValidationUtils.java
                    │   └── PriceCalculator.java
                    └── Main.java
```

**⚠️ CRITICAL:**

- Package names: EXACTLY as shown (`com.store.models`, `com.store.services`, `com.store.utils`)
- Class names: EXACTLY as shown (Product, Customer, etc.)
- File names: EXACTLY match class names

---

## 📦 PART 1: Model Classes

### 1.1 Product.java

**Package:** `package com.store.models;`

#### Required Fields (all private):

```java
private String productId;        // Format: "P001", "P002", etc.
private String name;             // Product name
private double price;            // Price in dollars
private int stockQuantity;       // Current stock
private int lowStockThreshold;   // Alert threshold
```

#### Constructor:

```java
public Product(String productId, String name, double price,
               int stockQuantity, int lowStockThreshold)
```

**Validation (throw IllegalArgumentException if fail):**

- productId: Not null, not empty
- name: Not null, not empty, length >= 2
- price: Must be > 0
- stockQuantity: Must be >= 0
- lowStockThreshold: Must be > 0

#### Required Methods:

**Getters (all public):**

```java
public String getProductId()
public String getName()
public double getPrice()
public int getStockQuantity()
public int getLowStockThreshold()
```

**Setters (validate before setting):**

```java
public void setPrice(double price)              // Validate: price > 0
public void setStockQuantity(int quantity)      // Validate: quantity >= 0
public void setLowStockThreshold(int threshold) // Validate: threshold > 0
```

**Business Methods:**

```java
public boolean isInStock()
// Returns: true if stockQuantity > 0, false otherwise

public boolean isLowStock()
// Returns: true if stockQuantity < lowStockThreshold, false otherwise

public void reduceStock(int quantity)
// Validates: quantity > 0 AND quantity <= stockQuantity
// Throws IllegalArgumentException if validation fails
// Action: stockQuantity -= quantity

public void increaseStock(int quantity)
// Validates: quantity > 0
// Throws IllegalArgumentException if validation fails
// Action: stockQuantity += quantity
```

**toString() method:**

```java
public String toString()
// Returns formatted string:
// "Product{id='P001', name='Laptop', price=1200.00, stock=15, threshold=20}"
```

---

### 1.2 Customer.java

**Package:** `package com.store.models;`

#### Required Fields (all private):

```java
private String customerId;       // Format: "C001", "C002", etc.
private String name;             // Customer name
private String email;            // Email address
private int loyaltyPoints;       // Loyalty points (starts at 0)
```

#### Constructor:

```java
public Customer(String customerId, String name, String email)
// loyaltyPoints is initialized to 0
```

**Validation (throw IllegalArgumentException if fail):**

- customerId: Not null, not empty
- name: Not null, not empty, length >= 2
- email: Must match regex: `^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$`

#### Required Methods:

**Getters:**

```java
public String getCustomerId()
public String getName()
public String getEmail()
public int getLoyaltyPoints()
```

**Setters:**

```java
public void setName(String name)        // Validate: not null, not empty, length >= 2
public void setEmail(String email)      // Validate: valid email format
```

**Business Methods:**

```java
public void addLoyaltyPoints(int points)
// Validates: points > 0
// Throws IllegalArgumentException if validation fails
// Action: loyaltyPoints += points

public void redeemLoyaltyPoints(int points)
// Validates: points > 0 AND points <= loyaltyPoints
// Throws IllegalArgumentException if validation fails
// Action: loyaltyPoints -= points

public double getLoyaltyDiscount()
// Returns discount percentage based on loyalty points:
//   0-99 points:   0.0 (0% discount)
//   100-199 points: 5.0 (5% discount)
//   200-299 points: 10.0 (10% discount)
//   300+ points:    15.0 (15% discount)
```

**toString() method:**

```java
public String toString()
// Returns:
// "Customer{id='C001', name='Alice Chen', email='alice@email.com', points=150}"
```

---

### 1.3 OrderItem.java

**Package:** `package com.store.models;`

#### Required Fields (all private):

```java
private Product product;         // The product being ordered
private int quantity;            // Quantity ordered
```

#### Constructor:

```java
public OrderItem(Product product, int quantity)
```

**Validation (throw IllegalArgumentException if fail):**

- product: Cannot be null
- quantity: Must be > 0

#### Required Methods:

**Getters:**

```java
public Product getProduct()
public int getQuantity()
```

**Setter:**

```java
public void setQuantity(int quantity)   // Validate: quantity > 0
```

**Business Methods:**

```java
public double getSubtotal()
// Returns: product.getPrice() * quantity
// Example: Product price $100, quantity 3 → returns 300.0
```

**toString() method:**

```java
public String toString()
// Returns:
// "OrderItem{product='Laptop', quantity=2, subtotal=2400.00}"
```

---

### 1.4 Order.java

**Package:** `package com.store.models;`

#### Required Inner Enum:

```java
public enum OrderStatus {
    PENDING,      // Order created but not yet processed
    COMPLETED,    // Order processed and paid
    CANCELLED     // Order cancelled
}
```

#### Required Fields (all private):

```java
private String orderId;                  // Format: "O001", "O002", etc.
private Customer customer;               // Customer who placed order
private List<OrderItem> items;           // List of items in order
private OrderStatus status;              // Current status
private LocalDateTime orderDate;         // When order was created
```

**Import needed:**

```java
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
```

#### Constructor:

```java
public Order(String orderId, Customer customer)
// Initialize:
//   - items = new ArrayList<>()
//   - status = OrderStatus.PENDING
//   - orderDate = LocalDateTime.now()
```

**Validation (throw IllegalArgumentException if fail):**

- orderId: Not null, not empty
- customer: Cannot be null

#### Required Methods:

**Getters:**

```java
public String getOrderId()
public Customer getCustomer()
public List<OrderItem> getItems()       // Return copy: new ArrayList<>(items)
public OrderStatus getStatus()
public LocalDateTime getOrderDate()
```

**Order Management:**

```java
public void addItem(OrderItem item)
// Validates: item not null
// Action: Add item to items list

public void removeItem(OrderItem item)
// Validates: item exists in list
// Action: Remove item from items list

public void setStatus(OrderStatus status)
// Validates: status not null
// Action: Change order status
```

**Calculation Methods:**

```java
public double getSubtotal()
// Returns: Sum of all item.getSubtotal() in items list
// Example: Item1 $100 + Item2 $50 = $150.00

public double getTax()
// Returns: getSubtotal() * 0.10 (10% tax)
// Example: Subtotal $150.00 → Tax $15.00

public double getDiscount()
// Returns: getSubtotal() * (customer.getLoyaltyDiscount() / 100.0)
// Example: Subtotal $150.00, customer has 5% discount → $7.50

public double getTotal()
// Returns: getSubtotal() + getTax() - getDiscount()
// Example: $150.00 + $15.00 - $7.50 = $157.50
```

**toString() method:**

```java
public String toString()
// Returns multi-line formatted string:
// "Order{id='O001', customer='Alice Chen', status=PENDING, total=157.50}"
```

---

## 🔧 PART 2: Service Classes

### 2.1 InventoryService.java

**Package:** `package com.store.services;`

#### Required Fields (all private):

```java
private List<Product> products;          // All products in inventory
```

#### Constructor:

```java
public InventoryService()
// Initialize: products = new ArrayList<>()
```

#### Required Methods:

**Product Management:**

```java
public void addProduct(Product product)
// Validates: product not null, productId not already in list
// Throws IllegalArgumentException if validation fails
// Action: Add product to products list

public void removeProduct(String productId)
// Validates: productId exists in list
// Throws IllegalArgumentException if not found
// Action: Remove product from products list

public Product findProductById(String productId)
// Returns: Product with matching ID, or null if not found

public List<Product> findProductsByName(String name)
// Returns: List of products whose name contains the search string (case-insensitive)
// Example: search "lap" finds "Laptop" and "Lap Desk"

public List<Product> getAllProducts()
// Returns: Copy of products list (new ArrayList<>(products))
```

**Stock Management:**

```java
public void updateStock(String productId, int newQuantity)
// Validates: product exists, newQuantity >= 0
// Throws IllegalArgumentException if validation fails
// Action: Call product.setStockQuantity(newQuantity)

public List<Product> getLowStockProducts()
// Returns: List of products where product.isLowStock() == true
```

**Statistics:**

```java
public double getTotalInventoryValue()
// Returns: Sum of (product.getPrice() * product.getStockQuantity()) for all products
// Example: Product1 ($100 * 5) + Product2 ($50 * 10) = $1000.00
```

---

### 2.2 CustomerService.java

**Package:** `package com.store.services;`

#### Required Fields (all private):

```java
private List<Customer> customers;        // All registered customers
```

#### Constructor:

```java
public CustomerService()
// Initialize: customers = new ArrayList<>()
```

#### Required Methods:

**Customer Management:**

```java
public void registerCustomer(Customer customer)
// Validates: customer not null, customerId not already registered, email not already used
// Throws IllegalArgumentException if validation fails
// Action: Add customer to customers list

public Customer findCustomerById(String customerId)
// Returns: Customer with matching ID, or null if not found

public Customer findCustomerByEmail(String email)
// Returns: Customer with matching email (case-insensitive), or null if not found

public List<Customer> getAllCustomers()
// Returns: Copy of customers list (new ArrayList<>(customers))
```

**Loyalty Points Management:**

```java
public void updateLoyaltyPoints(String customerId, int pointsToAdd)
// Validates: customer exists, pointsToAdd > 0
// Throws IllegalArgumentException if validation fails
// Action: Call customer.addLoyaltyPoints(pointsToAdd)
```

---

### 2.3 OrderService.java

**Package:** `package com.store.services;`

#### Required Fields (all private):

```java
private List<Order> orders;                      // All orders
private InventoryService inventoryService;       // Reference to inventory
private CustomerService customerService;         // Reference to customers
```

#### Constructor:

```java
public OrderService(InventoryService inventoryService, CustomerService customerService)
// Validates: both services not null
// Initialize: orders = new ArrayList<>()
```

#### Required Methods:

**Order Creation:**

```java
public Order createOrder(Customer customer)
// Validates: customer not null, customer exists in customerService
// Generate orderId: "O" + String.format("%03d", orders.size() + 1)
// Action: Create new Order, add to orders list, return it

public void addProductToOrder(Order order, Product product, int quantity)
// Validates:
//   - order not null, exists in orders list
//   - order status is PENDING
//   - product not null, exists in inventory
//   - quantity > 0
//   - product.getStockQuantity() >= quantity (enough stock)
// Throws IllegalArgumentException if validation fails
// Action: Create OrderItem, add to order
```

**Order Processing:**

```java
public void processOrder(Order order)
// Validates:
//   - order not null, exists in orders list
//   - order status is PENDING
//   - order has at least 1 item
// Throws IllegalArgumentException if validation fails
// Actions:
//   1. For each OrderItem: reduce stock (product.reduceStock(quantity))
//   2. Calculate loyalty points: (int)(order.getTotal() * 0.10)
//   3. Award points: customer.addLoyaltyPoints(points)
//   4. Change status: order.setStatus(OrderStatus.COMPLETED)

public void cancelOrder(Order order)
// Validates:
//   - order not null, exists in orders list
//   - order status is PENDING (cannot cancel completed orders)
// Throws IllegalArgumentException if validation fails
// Action: Change status to CANCELLED (do NOT restore stock)
```

**Order Queries:**

```java
public Order findOrderById(String orderId)
// Returns: Order with matching ID, or null if not found

public List<Order> getOrdersByCustomer(Customer customer)
// Returns: List of all orders for this customer

public List<Order> getOrdersByStatus(Order.OrderStatus status)
// Returns: List of all orders with matching status

public List<Order> getAllOrders()
// Returns: Copy of orders list (new ArrayList<>(orders))
```

**Statistics:**

```java
public double getTotalRevenue()
// Returns: Sum of order.getTotal() for all COMPLETED orders only

public int getTotalCompletedOrders()
// Returns: Count of orders with status COMPLETED
```

---

## 🛠️ PART 3: Utility Classes

### 3.1 ValidationUtils.java

**Package:** `package com.store.utils;`

**All methods must be public static:**

```java
public static boolean isValidEmail(String email)
// Returns: true if email matches pattern: ^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$
// Returns: false if email is null or doesn't match
// Example: "alice@email.com" → true, "invalid" → false

public static boolean isValidPrice(double price)
// Returns: true if price > 0
// Returns: false otherwise

public static boolean isValidQuantity(int quantity)
// Returns: true if quantity >= 0
// Returns: false otherwise

public static boolean isNullOrEmpty(String str)
// Returns: true if str is null OR str.trim().isEmpty()
// Returns: false otherwise
```

---

### 3.2 PriceCalculator.java

**Package:** `package com.store.utils;`

**Constants:**

```java
private static final double TAX_RATE = 0.10;     // 10% tax
```

**All methods must be public static:**

```java
public static double calculateTax(double subtotal)
// Returns: subtotal * TAX_RATE
// Example: $100.00 → $10.00

public static double calculateDiscount(double subtotal, double discountPercent)
// Returns: subtotal * (discountPercent / 100.0)
// Example: $100.00, 5% → $5.00

public static double calculateTotal(double subtotal, double tax, double discount)
// Returns: subtotal + tax - discount
// Example: $100.00 + $10.00 - $5.00 = $105.00
```

---

## 🎮 PART 4: Main.java

**Package:** `package com.store;`

Your Main.java must demonstrate ALL of the following scenarios:

### Required Test Scenarios (Minimum 8):

```java
public static void main(String[] args) {
    // Initialize services
    InventoryService inventoryService = new InventoryService();
    CustomerService customerService = new CustomerService();
    OrderService orderService = new OrderService(inventoryService, customerService);

    // SCENARIO 1: Add products to inventory
    // - Create at least 5 different products
    // - Add them to inventory
    // - Print confirmation

    // SCENARIO 2: Check inventory status
    // - Display all products
    // - Show total inventory value

    // SCENARIO 3: Register customers
    // - Create at least 3 different customers
    // - Register them
    // - Print confirmation

    // SCENARIO 4: Create and process first order
    // - Create order for customer
    // - Add multiple products
    // - Display order details (before processing)
    // - Process order
    // - Verify stock reduction
    // - Verify loyalty points awarded

    // SCENARIO 5: Check low stock products
    // - Display products that are low on stock

    // SCENARIO 6: Second order with discount
    // - Create order for customer with loyalty points
    // - Show discount being applied
    // - Process order

    // SCENARIO 7: Find products and customers
    // - Find product by ID
    // - Find product by name
    // - Find customer by email

    // SCENARIO 8: Order statistics
    // - Show total revenue
    // - Show total completed orders
    // - Show order history for a customer

    // BONUS SCENARIOS (optional):
    // - Try to add duplicate product ID (should fail)
    // - Try to order more than available stock (should fail)
    // - Cancel an order
    // - Try to process already completed order (should fail)
}
```

### Output Requirements:

Your output MUST include:

- Clear section headers (use System.out.println("=========="))
- Formatted numbers (use String.format("$%.2f", amount))
- Success/error messages for each operation
- Before/after comparisons (stock, points, etc.)

**Example output format:**

```
========================================
     STORE INVENTORY SYSTEM
========================================

📦 ADDING PRODUCTS TO INVENTORY
---------------------------------
✅ Added: Laptop (ID: P001, Price: $1200.00, Stock: 15)
✅ Added: Mouse (ID: P002, Price: $25.00, Stock: 50)
...

💰 TOTAL INVENTORY VALUE: $20,450.00

👥 REGISTERING CUSTOMERS
-------------------------
✅ Registered: Alice Chen (ID: C001, Email: alice@email.com)
...

🛒 PROCESSING ORDER #O001
--------------------------
Customer: Alice Chen (Points: 0, Discount: 0%)
Items:
  - Laptop x1 @ $1200.00 = $1200.00
  - Mouse x2 @ $25.00 = $50.00
Subtotal: $1250.00
Tax (10%): $125.00
Discount (0%): $0.00
TOTAL: $1375.00

✅ Order processed successfully!
✅ Stock updated: Laptop (15 → 14), Mouse (50 → 48)
✅ Loyalty points awarded: Alice now has 137 points

...
```

---

## ✅ Validation Requirements Summary

### Constructor Validations:

**Product:**

- productId: Not null/empty
- name: Not null/empty, length >= 2
- price: > 0
- stockQuantity: >= 0
- lowStockThreshold: > 0

**Customer:**

- customerId: Not null/empty
- name: Not null/empty, length >= 2
- email: Valid format

**OrderItem:**

- product: Not null
- quantity: > 0

**Order:**

- orderId: Not null/empty
- customer: Not null

### Method Validations:

**InventoryService.addProduct:**

- Product not null
- ProductId not duplicate

**InventoryService.removeProduct:**

- ProductId exists

**CustomerService.registerCustomer:**

- Customer not null
- CustomerId not duplicate
- Email not duplicate

**OrderService.processOrder:**

- Order exists
- Order status is PENDING
- Order has items
- Enough stock for all items

---

## 🎯 Business Rules Summary

### Pricing:

- Tax rate: 10% of subtotal
- Discount: Based on customer loyalty points

### Loyalty Points:

- Earned: 10% of order total (rounded down)
- Discount tiers:
  - 0-99: 0%
  - 100-199: 5%
  - 200-299: 10%
  - 300+: 15%

### Stock Management:

- Stock reduced only when order is PROCESSED
- Stock NOT restored when order is CANCELLED
- Cannot process order if insufficient stock

### Order Status Flow:

```
PENDING → COMPLETED (via processOrder)
PENDING → CANCELLED (via cancelOrder)
COMPLETED → cannot change
CANCELLED → cannot change
```

---

## 📏 Code Quality Requirements

### Naming Conventions:

- Classes: `PascalCase` (Product, OrderService)
- Methods/variables: `camelCase` (getTotal, customerService)
- Constants: `UPPER_SNAKE_CASE` (TAX_RATE)
- Packages: lowercase (com.store.models)

### Method Length:

- No method should exceed 20 lines
- If longer, break into smaller methods

### Code Organization:

- One class per file
- File name matches class name exactly
- Proper imports (no wildcards like `import java.util.*;`)

### Comments:

- Javadoc comments for all public methods
- Inline comments for complex logic only

---

## 🚫 Common Mistakes to Avoid

1. ❌ Making fields public instead of private
2. ❌ Not validating inputs in constructors
3. ❌ Returning direct references to lists (use copies)
4. ❌ Forgetting to check if order is PENDING before processing
5. ❌ Not reducing stock when processing orders
6. ❌ Calculating loyalty points incorrectly (should be 10% of total)
7. ❌ Using magic numbers (use constants instead)
8. ❌ Creating duplicate productId or customerId
9. ❌ Allowing negative prices or quantities
10. ❌ Not throwing exceptions when validation fails

---

## 📚 Required Java Features

You MUST use these Java features in your project:

- ✅ Classes and Objects
- ✅ Encapsulation (private fields, public methods)
- ✅ Constructors with validation
- ✅ Getters and Setters
- ✅ Lists (ArrayList)
- ✅ Enums (OrderStatus)
- ✅ Static methods (ValidationUtils, PriceCalculator)
- ✅ Exception handling (throw IllegalArgumentException)
- ✅ String formatting (String.format)
- ✅ LocalDateTime (for order dates)

---

## 🎯 Testing Your Code

Before submitting, test these scenarios:

### Happy Path Tests:

- ✅ Add product → success
- ✅ Register customer → success
- ✅ Create order → success
- ✅ Process order → stock reduced, points awarded

### Error Handling Tests:

- ✅ Add product with negative price → exception
- ✅ Register customer with invalid email → exception
- ✅ Add duplicate product ID → exception
- ✅ Process order with insufficient stock → exception
- ✅ Cancel already completed order → exception

---

## 📊 Success Checklist

Before submitting, verify:

- [ ] All 10 required classes created
- [ ] All classes in correct packages
- [ ] All required methods implemented
- [ ] All validations working
- [ ] Main.java shows 8+ scenarios
- [ ] Code compiles without errors
- [ ] No public fields (all private)
- [ ] Proper exception handling
- [ ] Clear output formatting
- [ ] No methods over 20 lines

---

**This document contains EVERYTHING you need to build the project. Follow it precisely!**

**Good luck! 🚀**
