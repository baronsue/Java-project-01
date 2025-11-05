package com.store.models;

/**
 * Represents a product in the store inventory.
 * Manages product information including stock levels and pricing.
 * 
 * @author Student
 * @version 1.0
 */
public class Product {
    // Constants for validation
    private static final int MINIMUM_NAME_LENGTH = 2;
    private static final double MINIMUM_PRICE = 0.0;
    private static final int MINIMUM_STOCK = 0;
    private static final int MINIMUM_THRESHOLD = 0;
    
    // Private fields for encapsulation
    private String productId;
    private String name;
    private double price;
    private int stockQuantity;
    private int lowStockThreshold;
    
    /**
     * Constructs a new Product with specified parameters.
     * 
     * @param productId Unique identifier for the product (e.g., "P001")
     * @param name Name of the product
     * @param price Price in dollars (must be > 0)
     * @param stockQuantity Current stock quantity (must be >= 0)
     * @param lowStockThreshold Alert threshold for low stock (must be > 0)
     * @throws IllegalArgumentException if any validation fails
     */
    public Product(String productId, String name, double price,
                  int stockQuantity, int lowStockThreshold) {
        validateProductId(productId);
        validateName(name);
        validatePrice(price);
        validateStockQuantity(stockQuantity);
        validateThreshold(lowStockThreshold);
        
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
    public void setPrice(double price) {
        validatePrice(price);
        this.price = price;
    }
    
    public void setStockQuantity(int quantity) {
        validateStockQuantity(quantity);
        this.stockQuantity = quantity;
    }
    
    public void setLowStockThreshold(int threshold) {
        validateThreshold(threshold);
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
    
    // Validation methods
    private void validateProductId(String productId) {
        if (productId == null || productId.trim().isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
    }
    
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (name.trim().length() < MINIMUM_NAME_LENGTH) {
            throw new IllegalArgumentException(
                String.format("Product name must be at least %d characters",
                    MINIMUM_NAME_LENGTH));
        }
    }
    
    private void validatePrice(double price) {
        if (price <= MINIMUM_PRICE) {
            throw new IllegalArgumentException(
                "Product price must be greater than 0");
        }
    }
    
    private void validateStockQuantity(int quantity) {
        if (quantity < MINIMUM_STOCK) {
            throw new IllegalArgumentException(
                "Stock quantity cannot be negative");
        }
    }
    
    private void validateThreshold(int threshold) {
        if (threshold <= MINIMUM_THRESHOLD) {
            throw new IllegalArgumentException(
                "Low stock threshold must be greater than 0");
        }
    }
    
    @Override
    public String toString() {
        return String.format(
            "Product{id='%s', name='%s', price=%.2f, stock=%d, threshold=%d}",
            productId, name, price, stockQuantity, lowStockThreshold);
    }
}