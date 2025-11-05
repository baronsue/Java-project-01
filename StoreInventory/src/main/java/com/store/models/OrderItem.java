package com.store.models;

/**
 * Represents a single item in an order.
 * Contains a product and the quantity ordered.
 * 
 * @author Baron
 * @version 1.0
 */
public class OrderItem {
    
    // Private fields
    private Product product;
    private int quantity;

    /**
     * Constructs a new OrderItem with specified product and quantity.
     * 
     * @param product Product being ordered (cannot be null)
     * @param quantity Quantity ordered (must be > 0)
     * @throws IllegalArgumentException if validation fails
     */
    public OrderItem(Product product, int quantity) {
        validateProduct(product);
        validateQuantity(quantity);

        this.product = product;
        this.quantity = quantity;
    }
    
    // Getters

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
    
    // Setter with validation
    public void setQuantity(int quantity) {
        validateQuantity(quantity);
        this.quantity = quantity;
    }

    /**
     * Calculates the subtotal for this order item.
     * 
     * @return Product price multiplied by quantity
     */
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    /**
     * Gets the name of the product in this order item.
     * Convenience method for better readability.
     * 
     * @return Product name
     */
    public String getProductName() {
        return product.getName();
    }
    
    /**
     * Gets the product ID in this order item.
     * Convenience method for better readability.
     * 
     * @return Product ID
     */
    public String getProductId() {
        return product.getProductId();
    }
    
    /**
     * Gets the unit price of the product.
     * Convenience method for better readability.
     * 
     * @return Product price
     */
    public double getUnitPrice() {
        return product.getPrice();
    }
    
    // Validation methods
    private void validateProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
    }
    
    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than 0");
        }
    }
    
    @Override
    public String toString() {
        return String.format(
            "OrderItem{product='%s', quantity=%d, subtotal=%.2f}",
            product.getName(), quantity, getSubtotal());
    }
    
    /**
     * Returns a formatted string for display in order details.
     * Bonus method for better output formatting.
     * 
     * @return Formatted order item details
     */
    public String getFormattedDetails() {
        return String.format("  - %s x%d @ $%.2f = $%.2f",
            product.getName(), quantity, product.getPrice(), getSubtotal());
    }
}
