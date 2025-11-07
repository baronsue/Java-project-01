# Store Inventory Management System 🏪

A command-line application that demonstrates how a small retail store can manage inventory, customers, and orders. The system now uses dedicated services for each concern and a scenario runner to showcase all required behaviours.

---

## 🎯 Project Overview
- Manage products: add, remove, update stock, detect low stock, compute inventory value.
- Manage customers: register, look up, track loyalty points and discount tiers.
- Manage orders: create, add items, process, cancel, compute totals with tax/discount, generate statistics.
- Demonstrate all features through 8 required scenarios plus bonus error-handling flows.

---

## ✨ Key Features
- **Validated Models** (`Product`, `Customer`, `OrderItem`, `Order`) enforce business rules via constructors and setters.
- **Business Services** (`InventoryService`, `CustomerService`, `OrderService`, `ScenarioService`) separate concerns and orchestrate workflows.
- **Utility Helpers** (`ValidationUtils`, `PriceCalculator`, `ReportPrinter`) centralise validation, price maths, and console formatting.
- **Scenario Runner** executes the full demo with clear, formatted output and before/after comparisons.
- **Accurate Analytics** freeze completed-order totals to prevent retroactive changes and power monthly revenue reporting.

---

## 🧱 Architecture
```
StoreInventory/
├── src/main/java/com/store/
│   ├── models/
│   │   ├── Product.java
│   │   ├── Customer.java
│   │   ├── OrderItem.java
│   │   └── Order.java
│   ├── services/
│   │   ├── InventoryService.java
│   │   ├── CustomerService.java
│   │   ├── OrderService.java
│   │   └── ScenarioService.java   ← orchestrates the 8 scenarios + bonus flows
│   ├── utils/
│   │   ├── ValidationUtils.java
│   │   ├── PriceCalculator.java
│   │   └── ReportPrinter.java    ← centralised console output helper
│   └── Main.java                  ← lightweight entry, delegates to ScenarioService
└── README.md
```

**Design Decisions**
- Extracted `ReportPrinter` to enforce DRY output formatting and comply with clean code guidelines.
- Introduced `ScenarioService` so `Main` only wires dependencies and the demo logic stays testable and organised.
- Models remain immutable to outside code, exposing only getters and validated mutators.
- Services return defensive copies when exposing internal collections (e.g., `getAllProducts`).

---

## 📜 Business Rules Recap
- **Tax:** 10% on every order subtotal.
- **Loyalty Discount:**
  - 0–99 points → 0%
  - 100–199 → 5%
  - 200–299 → 10%
  - 300+ → 15%
- **Loyalty Points Earned:** floor of 10% of order total.
- **Stock Policy:** stock decreases only on successful processing; cancellations do not restore stock; insufficient stock prevents processing.
- **Order Status Flow:** `PENDING → COMPLETED` (process) or `PENDING → CANCELLED` (cancel); terminal states cannot change.

---

## ▶️ How to Run
Ensure you are inside the `StoreInventory` directory.

```bash
# Compile
javac -d target/classes src/main/java/com/store/**/*.java src/main/java/com/store/*.java

# Run
java -cp target/classes com.store.Main
```

> Optional: configure Maven if you prefer `mvn compile` and `mvn exec:java`, but the plain Java commands above are sufficient.

---

## 🎬 Demonstrated Scenarios
`ScenarioService.runAllScenarios()` prints the following sequence:
1. **Add Products:** create ≥6 products, add to inventory, confirm each addition.
2. **Inventory Status:** list all products, show total inventory value & item count.
3. **Register Customers:** register ≥4 customers and report totals.
4. **First Order Processing:** create pending order, add items, display subtotal/tax/discount/total, process order, verify stock & loyalty.
5. **Low Stock Check:** list products below threshold and those out of stock.
6. **Discounted Order:** place second order for loyal customer, apply discount tier, process order, show new points.
7. **Search Operations:** find products by ID/name, customers by email/name.
8. **Order Statistics:** total revenue, completed count, per-customer history, monthly revenue summary, loyalty tier distribution.
9. **Bonus Error Handling:** demonstrate validation failures (duplicate product ID, insufficient stock, empty order processing, cancelling completed order).

---

## 🧪 Testing & Validation
Manual checks performed via scenarios:
- Constructor and setter validations throw `IllegalArgumentException` for invalid data.
- Inventory prevents duplicate product IDs and negative stock updates.
- Customer service prevents duplicate IDs/emails; loyalty updates require positive points.
- Order service ensures orders exist, remain pending, contain items, and have sufficient stock before processing.
- Loyalty points align with 10% floor rule; discount tiers respond to point thresholds.
- Bonus tests cover key failure modes mandated in the requirements.

For additional assurance:
- Try registering a customer with an invalid email (should throw).
- Attempt to process an order twice (second attempt should fail).
- Attempt to cancel a completed order (should fail).

---

## 🖨️ Sample Output (Excerpt)
```
========================================
      STORE INVENTORY SYSTEM
========================================

📦 SCENARIO 1: ADDING PRODUCTS TO INVENTORY
--------------------------------------------
✅ Added: Laptop (ID: P001, Price: $1200.00, Stock: 15)
...

🛒 SCENARIO 4: CREATE AND PROCESS FIRST ORDER
----------------------------------------------
Initial State:
  • Customer: Alice Chen (Points: 0, Discount: 0%)
...
Subtotal:     $1250.00
Tax (10%):    $125.00
Discount (0%): -$0.00
─────────────────────────
TOTAL:        $1375.00

✅ Order processed successfully!
  • Laptop Stock: 14 units (reduced by 1)
  • Mouse Stock: 48 units (reduced by 2)
  • Alice's Points: 137 (earned 137 points)

🔴 BONUS: ERROR HANDLING DEMONSTRATIONS
----------------------------------------
Test 1: Adding duplicate product ID:
  ✅ Correctly prevented: Product with ID P001 already exists
...
========================================
      SYSTEM DEMO COMPLETE
========================================
```
*Full transcript available by running `java -cp target/classes com.store.Main`.*

---

## ✅ Pre-Submission Checklist (Quick Reference)
- [x] All required classes live in mandated packages.
- [x] All constructors, setters, and service methods enforce validation.
- [x] Scenario runner covers 8 scenarios + bonus error cases with formatted output.
- [x] Console output uses banners, headers, `$%.2f` currency formatting, and before/after comparisons.
- [x] README documents architecture, usage, sample output, and lessons learned.

---

## 🚧 Challenges & Lessons Learned
- **Avoiding Code Duplication:** moving repeated validation logic into `ValidationUtils` and console output into `ReportPrinter` improved maintainability and met DRY expectations.
- **Scenario Organisation:** extracting `ScenarioService` kept `Main` concise and made demo flows easier to extend or test.
- **Loyalty & Pricing Accuracy:** careful cross-checks ensured tax, discount, and points calculations matched the specification.

---

## ⭐ Future Enhancements
- Persist data to disk or a database instead of in-memory lists.
- Add automated JUnit tests for services and validation utilities.
- Build a menu-driven CLI or GUI for interactive use.
- Export summary reports (CSV/JSON) for inventory and order analytics.

---

**Author:** Baron  
**Student ID:** 2023905332  
**Course:** Java Programming  
**Date:** November 2025
