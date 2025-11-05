# StoreInventory Project: What You're Building 🏪

**Simple Explanation:** You're building a **command-line store management system** where you can manage products, customers, and orders.

**DEADLINE**: Friday 7 November 11:42 pm

[INVITATION TO GITEE REPOSITORY](https://gitee.com/professor_baptiste/java-project-01/invite_link?invite=6955991ca0cc86b6b524b9da4d402fd9e1130576cb12a753e511b1509403e86e7c15ad7ba9d0c6d7bf94c493d6df8dec)

---

## 🎯 The Big Picture

Imagine you own a small store. Every day you need to:

- ✅ Add new products to your inventory
- ✅ Check how many items you have in stock
- ✅ Register new customers
- ✅ Process customer orders
- ✅ Track which products are running low

**Your program will do ALL of this!**

---

## 🎮 What Your Program Does (User Perspective)

When you run your program, it should be able to:

### 1️⃣ **Manage Products (Inventory)**

```
What you can do:
- Add a new product (name, price, stock quantity)
- Remove a product
- Update product stock
- Find products by name or ID
- See which products are low on stock
- Calculate total inventory value
```

**Example:**

```
Product: Laptop
Price: $1200.00
Stock: 15 units
Low Stock Alert: YES (below 20 units)
```

### 2️⃣ **Manage Customers**

```
What you can do:
- Register a new customer (name, email)
- Find customers by name or email
- Track customer loyalty points
- Update loyalty points after purchases
```

**Example:**

```
Customer: Alice Chen
Email: alice@email.com
Loyalty Points: 150 points
Discount: 5% (for having 100+ points)
```

### 3️⃣ **Process Orders**

```
What you can do:
- Create a new order for a customer
- Add products to the order
- Process the order (complete payment)
- Cancel an order
- View order history
- Calculate order totals with tax and discounts
```

**Example Order:**

```
Order #1234
Customer: Alice Chen
Status: PENDING

Items:
- Laptop x1 = $1200.00
- Mouse x2 = $50.00

Subtotal: $1250.00
Tax (10%): $125.00
Discount (5%): -$62.50
TOTAL: $1312.50
```

---

## 🎬 Complete User Story Example

Let me show you a **complete workflow** to make it crystal clear:

### **Day 1: Setting Up the Store**

```java
// 1. Add products to inventory
Product laptop = new Product("LAP001", "Laptop", 1200.0, 15, 20);
Product mouse = new Product("MOU001", "Mouse", 25.0, 50, 10);
Product keyboard = new Product("KEY001", "Keyboard", 75.0, 30, 15);

inventoryService.addProduct(laptop);
inventoryService.addProduct(mouse);
inventoryService.addProduct(keyboard);

// Store now has 3 products ready to sell!
```

### **Day 2: A Customer Arrives**

```java
// 2. Register a new customer
Customer alice = new Customer("C001", "Alice Chen", "alice@email.com");
customerService.registerCustomer(alice);

// Alice is now in our system
```

### **Day 3: Customer Makes a Purchase**

```java
// 3. Create an order
Order order1 = orderService.createOrder(alice);

// 4. Add products to order
orderService.addProductToOrder(order1, laptop, 1);  // 1 laptop
orderService.addProductToOrder(order1, mouse, 2);   // 2 mice

// 5. Process the order (payment)
orderService.processOrder(order1);

// What happens automatically:
// ✅ Stock is deducted: Laptop (15→14), Mouse (50→48)
// ✅ Alice gets loyalty points: +131 points (10% of $1312.50)
// ✅ Order status changes: PENDING → COMPLETED
```

### **Day 4: Check Inventory**

```java
// 6. Manager checks low stock products
List<Product> lowStock = inventoryService.getLowStockProducts();
// Shows: Laptop (14 units, threshold 20)

// 7. Manager checks total inventory value
double totalValue = inventoryService.getTotalInventoryValue();
// Shows: $20,450.00
```

---

## 🏗️ What You Need to Build (Technical View)

Your program consists of **4 main parts**:

### **Part 1: Models (Data Classes)** 📦

These are the "things" in your store:

1. **Product**

   - What: An item you sell
   - Data: ID, name, price, stock quantity, low stock threshold
   - Can do: Check if in stock, check if low on stock

2. **Customer**

   - What: A person who buys from your store
   - Data: ID, name, email, loyalty points
   - Can do: Calculate discount based on points

3. **OrderItem**

   - What: One line in an order (product + quantity)
   - Data: Product, quantity
   - Can do: Calculate subtotal for that line

4. **Order**
   - What: A complete purchase by a customer
   - Data: Order ID, customer, list of items, status, timestamp
   - Can do: Calculate totals, add/remove items

### **Part 2: Services (Business Logic)** 🧠

These manage the operations:

1. **InventoryService**

   - Manages all products
   - Add, remove, find products
   - Track stock levels
   - Alert on low stock

2. **CustomerService**

   - Manages all customers
   - Register, find customers
   - Update loyalty points

3. **OrderService**
   - Manages all orders
   - Create orders
   - Process orders (deduct stock, award points)
   - Calculate prices with tax and discounts

### **Part 3: Utils (Helper Tools)** 🛠️

Small helper classes:

1. **ValidationUtils**

   - Validate emails
   - Validate prices
   - Validate stock quantities

2. **PriceCalculator**
   - Calculate tax
   - Calculate discounts
   - Calculate totals

### **Part 4: Main (Demo)** 🎪

Your Main.java file demonstrates everything working:

- Create products
- Register customers
- Process orders
- Show results

---

## 📝 Minimum Working Example

Here's the **absolute minimum** your program must do:

```java
public class Main {
    public static void main(String[] args) {
        // Setup
        InventoryService inventory = new InventoryService();
        CustomerService customers = new CustomerService();
        OrderService orders = new OrderService(inventory, customers);

        // Scenario 1: Add products
        Product laptop = new Product("P001", "Laptop", 1200.0, 10, 5);
        inventory.addProduct(laptop);
        System.out.println("✅ Added laptop to inventory");

        // Scenario 2: Register customer
        Customer alice = new Customer("C001", "Alice", "alice@email.com");
        customers.registerCustomer(alice);
        System.out.println("✅ Registered customer: Alice");

        // Scenario 3: Create and process order
        Order order = orders.createOrder(alice);
        orders.addProductToOrder(order, laptop, 1);
        orders.processOrder(order);
        System.out.println("✅ Order processed successfully");

        // Scenario 4: Check results
        System.out.println("Stock remaining: " + laptop.getStockQuantity());  // 9
        System.out.println("Alice points: " + alice.getLoyaltyPoints());      // 131
    }
}
```

**Output should be:**

```
✅ Added laptop to inventory
✅ Registered customer: Alice
✅ Order processed successfully
Stock remaining: 9
Alice points: 131
```

---

## ✅ Success Criteria (How to Know You're Done)

Your project is complete when:

### **Level 1: Basic (Passing)**

- [ ] Can add products to inventory
- [ ] Can register customers
- [ ] Can create and process an order
- [ ] Stock decreases after order
- [ ] Customer gets loyalty points
- [ ] Main.java shows at least 3 working scenarios

### **Level 2: Good**

- [ ] All Level 1 features
- [ ] Can find products by ID or name
- [ ] Can cancel orders (stock doesn't change)
- [ ] Can check low stock products
- [ ] Validation works (no negative prices, etc.)
- [ ] Main.java shows 5+ scenarios

### **Level 3: Excellent**

- [ ] All Level 2 features
- [ ] Calculate total inventory value
- [ ] Track order history per customer
- [ ] Calculate monthly revenue
- [ ] Show order details beautifully formatted
- [ ] Handle edge cases gracefully

---

## 🎨 Example Output (What Good Looks Like)

When you run your program, you should see clear output like this:

```
========================================
      STORE INVENTORY SYSTEM
========================================

📦 INVENTORY SETUP
------------------
✅ Added: Laptop ($1200.00, Stock: 15)
✅ Added: Mouse ($25.00, Stock: 50)
✅ Added: Keyboard ($75.00, Stock: 30)

Total Products: 3
Total Inventory Value: $20,450.00

👥 CUSTOMER REGISTRATION
-------------------------
✅ Registered: Alice Chen (alice@email.com)
✅ Registered: Bob Wang (bob@email.com)

Total Customers: 2

🛒 ORDER PROCESSING
-------------------
Creating order for: Alice Chen

Order #1
--------
Customer: Alice Chen (0 points, 0% discount)
Items:
  - Laptop x1 @ $1200.00 = $1200.00
  - Mouse x2 @ $25.00 = $50.00

Subtotal:     $1250.00
Tax (10%):     $125.00
Discount (0%):   $0.00
─────────────────────────
TOTAL:        $1375.00

✅ Order processed successfully!
✅ Stock updated
✅ Loyalty points awarded: +137 points

📊 FINAL INVENTORY STATUS
--------------------------
⚠️  LOW STOCK ALERT:
  - Laptop: 14 units (threshold: 20)

Current Inventory:
  - Laptop: 14 units
  - Mouse: 48 units
  - Keyboard: 30 units

========================================
      SYSTEM DEMO COMPLETE
========================================
```

---

## 🤔 Common Questions

### Q: "What does 'process an order' mean?"

**A:** When you process an order:

1. Stock is deducted from inventory
2. Customer gets loyalty points
3. Order status changes to COMPLETED
4. Money is "collected" (just tracked, not real money)

### Q: "What are loyalty points for?"

**A:** Customers earn 10% of their purchase as points. Every 100 points = 5% discount on next order.

Example:

- Spend $1000 → Get 100 points
- Next order gets 5% discount
- Spend another $1000 → Get 100 more points (now 200 total)
- Next order gets 10% discount

### Q: "What is 'low stock threshold'?"

**A:** It's a warning level. If a product has fewer items than the threshold, you should reorder.

Example:

- Threshold: 20 units
- Current stock: 14 units
- → ⚠️ LOW STOCK WARNING!

### Q: "Can customers have multiple orders?"

**A:** YES! One customer can place many orders over time.

### Q: "What if someone orders more than we have in stock?"

**A:** Your program should check and say "ERROR: Not enough stock!" and NOT process the order.

---

## 🎯 What Success Looks Like

**Minimum (Pass):**

- Program runs without errors
- Can do basic operations
- Main.java shows it working

**Good (B grade):**

- All features work correctly
- Good code organization
- Clear output
- Handles basic errors

**Excellent (A grade):**

- All features + extras
- Beautiful code (Clean Code principles)
- Great output formatting
- Handles all edge cases
- Professional quality

---

## 💡 Tips for Getting Started

### Step 1: Start with Product

Create the Product class first. Test it:

```java
Product laptop = new Product("P001", "Laptop", 1200.0, 10, 5);
System.out.println(laptop.getName());  // Should print: Laptop
System.out.println(laptop.isInStock());  // Should print: true
```

### Step 2: Then Customer

Create Customer class. Test it:

```java
Customer alice = new Customer("C001", "Alice", "alice@email.com");
alice.addLoyaltyPoints(150);
System.out.println(alice.getLoyaltyDiscount());  // Should print: 5.0
```

### Step 3: Then OrderItem and Order

Create these together. Test them:

```java
Order order = new Order("O001", alice);
order.addItem(new OrderItem(laptop, 1));
System.out.println(order.getSubtotal());  // Should print: 1200.0
```

### Step 4: Finally, Services

Create InventoryService, CustomerService, OrderService
Test each one separately.

### Step 5: Put It All Together

Create Main.java with complete scenarios.

---

## 🚀 Ready to Start?

**Now you know:**

- ✅ WHAT you're building (a store management system)
- ✅ WHY each part exists (inventory, customers, orders)
- ✅ HOW it all connects (services coordinate everything)
- ✅ WHAT success looks like (working demo with clear output)

**Next steps:**

1. Read the ARCHITECTURE.md for technical details
2. Look at REQUIREMENTS.md for exact specifications
3. Start coding one class at a time
4. Test frequently
5. Ask questions when stuck!

**Remember:** Build it step by step. Don't try to do everything at once!

---

**Good luck! You've got this! 💪🚀**
