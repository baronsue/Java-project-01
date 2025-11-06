package com.store.services;

import com.store.models.Product;
import com.store.utils.ValidationUtils;
import java.util.List;
import java.util.ArrayList;

/**
 * Service class for managing product inventory.
 * Handles all operations related to products including adding, removing,
 * finding, and tracking stock levels.
 * 
 * @author Student
 * @version 1.0
 */
public class InventoryService {

    // Private field to store all products
    private List<Product> products;

    /**
     * Constructs a new InventoryService with an empty product list.
     */
    public InventoryService() {
        this.products = new ArrayList<>();
    }

    // Product Management Methods

    /**
     * Adds a product to the inventory.
     * 
     * @param product Product to add (cannot be null, productId must be unique)
     * @throws IllegalArgumentException if product is null or productId already
     *                                  exists
     */
    public void addProduct(Product product) {
        if (!ValidationUtils.isNotNull(product)) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        // Check if product ID already exists
        if (findProductById(product.getProductId()) != null) {
            throw new IllegalArgumentException(
                    "Product with ID " + product.getProductId() + " already exists");
        }

        products.add(product);
    }

    /**
     * Removes a product from the inventory by product ID.
     * 
     * @param productId ID of the product to remove
     * @throws IllegalArgumentException if product not found
     */
    public void removeProduct(String productId) {
        Product product = findProductById(productId);
        if (product == null) {
            throw new IllegalArgumentException(
                    "Product with ID " + productId + " not found");
        }
        products.remove(product);
    }

    /**
     * Finds a product by its ID.
     * 
     * @param productId ID of the product to find
     * @return Product with matching ID, or null if not found
     */
    public Product findProductById(String productId) {
        if (ValidationUtils.isNullOrEmpty(productId)) {
            return null;
        }

        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                return product;
            }
        }
        return null;
    }

    /**
     * Finds products whose names contain the search string (case-insensitive).
     * 
     * @param name Search string for product name
     * @return List of products with matching names
     */
    public List<Product> findProductsByName(String name) {
        List<Product> matchingProducts = new ArrayList<>();

        if (ValidationUtils.isNullOrEmpty(name)) {
            return matchingProducts;
        }

        String searchName = name.toLowerCase();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(searchName)) {
                matchingProducts.add(product);
            }
        }

        return matchingProducts;
    }

    /**
     * Gets a copy of all products in the inventory.
     * 
     * @return New ArrayList containing all products
     */
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    // Stock Management Methods

    /**
     * Updates the stock quantity for a product.
     * 
     * @param productId   ID of the product to update
     * @param newQuantity New stock quantity (must be >= 0)
     * @throws IllegalArgumentException if product not found or quantity invalid
     */
    public void updateStock(String productId, int newQuantity) {
        Product product = findProductById(productId);
        if (product == null) {
            throw new IllegalArgumentException(
                    "Product with ID " + productId + " not found");
        }

        if (!ValidationUtils.isValidQuantity(newQuantity)) {
            throw new IllegalArgumentException(
                    "Stock quantity must be non-negative");
        }

        product.setStockQuantity(newQuantity);
    }

    /**
     * Gets all products that are low on stock.
     * A product is low on stock if its quantity is below its threshold.
     * 
     * @return List of products with low stock
     */
    public List<Product> getLowStockProducts() {
        List<Product> lowStockProducts = new ArrayList<>();

        for (Product product : products) {
            if (product.isLowStock()) {
                lowStockProducts.add(product);
            }
        }

        return lowStockProducts;
    }

    // Statistics Methods

    /**
     * Calculates the total value of all products in inventory.
     * Value is calculated as sum of (price * stockQuantity) for all products.
     * 
     * @return Total inventory value
     */
    public double getTotalInventoryValue() {
        double totalValue = 0.0;

        for (Product product : products) {
            totalValue += product.getPrice() * product.getStockQuantity();
        }

        return totalValue;
    }

    /**
     * Gets the total number of products in inventory.
     * Bonus method for reporting.
     * 
     * @return Number of different products
     */
    public int getProductCount() {
        return products.size();
    }

    /**
     * Gets the total quantity of all items in inventory.
     * Bonus method for reporting.
     * 
     * @return Sum of all product quantities
     */
    public int getTotalItemCount() {
        int totalItems = 0;

        for (Product product : products) {
            totalItems += product.getStockQuantity();
        }

        return totalItems;
    }

    /**
     * Checks if a product ID is available (not already in use).
     * Bonus method for validation.
     * 
     * @param productId ID to check
     * @return true if ID is available, false if already in use
     */
    public boolean isProductIdAvailable(String productId) {
        return findProductById(productId) == null;
    }

    /**
     * Gets products that are out of stock.
     * Bonus method for reporting.
     * 
     * @return List of products with zero stock
     */
    public List<Product> getOutOfStockProducts() {
        List<Product> outOfStock = new ArrayList<>();

        for (Product product : products) {
            if (!product.isInStock()) {
                outOfStock.add(product);
            }
        }

        return outOfStock;
    }
}