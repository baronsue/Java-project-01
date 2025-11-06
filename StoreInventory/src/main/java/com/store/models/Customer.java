package com.store.models;

import com.store.utils.ValidationUtils;

/**
 * Represents a customer in the store system.
 * Manages customer information and loyalty points for discounts.
 * 
 * @author Student
 * @version 1.0
 */
public class Customer {
    // Loyalty discount tiers
    private static final int TIER1_THRESHOLD = 100;
    private static final int TIER2_THRESHOLD = 200;
    private static final int TIER3_THRESHOLD = 300;

    private static final double TIER1_DISCOUNT = 5.0;
    private static final double TIER2_DISCOUNT = 10.0;
    private static final double TIER3_DISCOUNT = 15.0;

    // Private fields
    private String customerId;
    private String name;
    private String email;
    private int loyaltyPoints;

    /**
     * Constructs a new Customer with specified parameters.
     * Loyalty points are initialized to 0.
     * 
     * @param customerId Unique identifier for the customer (e.g., "C001")
     * @param name       Customer's name (must be at least 2 characters)
     * @param email      Customer's email address (must be valid format)
     * @throws IllegalArgumentException if any validation fails
     */
    public Customer(String customerId, String name, String email) {
        // Validate all inputs using ValidationUtils
        if (!ValidationUtils.isValidId(customerId)) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }
        if (!ValidationUtils.isValidName(name)) {
            throw new IllegalArgumentException(
                    String.format("Customer name must be at least %d characters",
                            ValidationUtils.getMinimumNameLength()));
        }
        if (!ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }

        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.loyaltyPoints = 0;
    }

    // Getters
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    // Setters with validation

    /**
     * Sets the customer's name.
     * 
     * @param name New name (must be at least 2 characters)
     * @throws IllegalArgumentException if name is invalid
     */
    public void setName(String name) {
        if (!ValidationUtils.isValidName(name)) {
            throw new IllegalArgumentException(
                    String.format("Customer name must be at least %d characters",
                            ValidationUtils.getMinimumNameLength()));
        }
        this.name = name;
    }

    /**
     * Sets the customer's email address.
     * 
     * @param email New email address (must be valid format)
     * @throws IllegalArgumentException if email is invalid
     */
    public void setEmail(String email) {
        if (!ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
        this.email = email;
    }

    // Business methods

    /**
     * Adds loyalty points to the customer's account.
     * 
     * @param points Number of points to add (must be > 0)
     * @throws IllegalArgumentException if points <= 0
     */
    public void addLoyaltyPoints(int points) {
        if (points <= 0) {
            throw new IllegalArgumentException(
                    "Points to add must be greater than 0");
        }
        loyaltyPoints += points;
    }

    /**
     * Redeems loyalty points from the customer's account.
     * 
     * @param points Number of points to redeem (must be > 0 and <= current points)
     * @throws IllegalArgumentException if points are invalid
     */
    public void redeemLoyaltyPoints(int points) {
        if (points <= 0) {
            throw new IllegalArgumentException(
                    "Points to redeem must be greater than 0");
        }
        if (points > loyaltyPoints) {
            throw new IllegalArgumentException(
                    String.format("Cannot redeem %d points. Only %d available",
                            points, loyaltyPoints));
        }
        loyaltyPoints -= points;
    }

    /**
     * Calculates the discount percentage based on loyalty points.
     * Discount tiers:
     * 0-99 points: 0%
     * 100-199 points: 5%
     * 200-299 points: 10%
     * 300+ points: 15%
     * 
     * @return Discount percentage as a double
     */
    public double getLoyaltyDiscount() {
        if (loyaltyPoints >= TIER3_THRESHOLD) {
            return TIER3_DISCOUNT;
        } else if (loyaltyPoints >= TIER2_THRESHOLD) {
            return TIER2_DISCOUNT;
        } else if (loyaltyPoints >= TIER1_THRESHOLD) {
            return TIER1_DISCOUNT;
        } else {
            return 0.0;
        }
    }

    /**
     * Gets a description of the customer's loyalty tier.
     * Bonus method for better user experience.
     * 
     * @return String describing the loyalty tier
     */
    public String getLoyaltyTier() {
        if (loyaltyPoints >= TIER3_THRESHOLD) {
            return "Platinum";
        } else if (loyaltyPoints >= TIER2_THRESHOLD) {
            return "Gold";
        } else if (loyaltyPoints >= TIER1_THRESHOLD) {
            return "Silver";
        } else {
            return "Bronze";
        }
    }

    @Override
    public String toString() {
        return String.format(
                "Customer{id='%s', name='%s', email='%s', points=%d}",
                customerId, name, email, loyaltyPoints);
    }
}
