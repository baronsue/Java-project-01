package com.store.models;

import com.store.utils.ValidationUtils;

/**
 * Represents a product in the store inventory.
 * Manages product information including stock levels and pricing.
 * 
 * @author Student
 * @version 1.0
 */
public class Product {

    // Private fields for encapsulation
    private String productId;
    private String name;
    private double price;
    private int stockQuantity;
    private int lowStockThreshold;

    /**
     * Constructs a new Product with specified parameters.
     * 
     * @param productId         Unique identifier for the product (e.g., "P001")
     * @param name              Name of the product
     * @param price             Price in dollars (must be > 0)
     * @param stockQuantity     Current stock quantity (must be >= 0)
     * @param lowStockThreshold Alert threshold for low stock (must be > 0)
     * @throws IllegalArgumentException if any validation fails
     */
    public Product(String productId, String name, double price,
            int stockQuantity, int lowStockThreshold) {
        // Validate all inputs using ValidationUtils
        if (!ValidationUtils.isValidId(productId)) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
        if (!ValidationUtils.isValidName(name)) {
            throw new IllegalArgumentException(
                    String.format("Product name must be at least %d characters",
                            ValidationUtils.getMinimumNameLength()));
        }
        if (!ValidationUtils.isValidPrice(price)) {
            throw new IllegalArgumentException("Product price must be greater than 0");
        }
        if (!ValidationUtils.isValidQuantity(stockQuantity)) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
        if (!ValidationUtils.isValidThreshold(lowStockThreshold)) {
            throw new IllegalArgumentException("Low stock threshold must be greater than 0");
        }

        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.lowStockThreshold = lowStockThreshold;
    }

    // Getters
    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public int getLowStockThreshold() {
        return lowStockThreshold;
    }

    // Setters with validation

    /**
     * Sets the product price.
     * 
     * @param price New price (must be > 0)
     * @throws IllegalArgumentException if price is invalid
     */
    public void setPrice(double price) {
        if (!ValidationUtils.isValidPrice(price)) {
            throw new IllegalArgumentException("Product price must be greater than 0");
        }
        this.price = price;
    }

    /**
     * Sets the stock quantity.
     * 
     * @param quantity New stock quantity (must be >= 0)
     * @throws IllegalArgumentException if quantity is invalid
     */
    public void setStockQuantity(int quantity) {
        if (!ValidationUtils.isValidQuantity(quantity)) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
        this.stockQuantity = quantity;
    }

    /**
     * Sets the low stock threshold.
     * 
     * @param threshold New threshold (must be > 0)
     * @throws IllegalArgumentException if threshold is invalid
     */
    public void setLowStockThreshold(int threshold) {
        if (!ValidationUtils.isValidThreshold(threshold)) {
            throw new IllegalArgumentException("Low stock threshold must be greater than 0");
        }
        this.lowStockThreshold = threshold;
    }

    // Business methods

    /**
     * Checks if the product is currently in stock.
     * 
     * @return true if stock quantity > 0, false otherwise
     */
    public boolean isInStock() {
        return stockQuantity > 0;
    }

    /**
     * Checks if the product stock is below the threshold.
     * 
     * @return true if stock is below threshold, false otherwise
     */
    public boolean isLowStock() {
        return stockQuantity < lowStockThreshold;
    }

    /**
     * Reduces stock by the specified quantity.
     * 
     * @param quantity Amount to reduce (must be > 0 and <= current stock)
     * @throws IllegalArgumentException if quantity is invalid
     */
    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity to reduce must be greater than 0");
        }
        if (quantity > stockQuantity) {
            throw new IllegalArgumentException(
                    String.format("Cannot reduce stock by %d. Only %d available",
                            quantity, stockQuantity));
        }
        stockQuantity -= quantity;
    }

    /**
     * Increases stock by the specified quantity.
     * 
     * @param quantity Amount to increase (must be > 0)
     * @throws IllegalArgumentException if quantity is invalid
     */
    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity to increase must be greater than 0");
        }
        stockQuantity += quantity;
    }

    @Override
    public String toString() {
        return String.format(
                "Product{id='%s', name='%s', price=%.2f, stock=%d, threshold=%d}",
                productId, name, price, stockQuantity, lowStockThreshold);
    }
}