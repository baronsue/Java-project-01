package com.store.utils;

/**
 * Utility class for validation operations.
 * Provides static methods for validating various types of data.
 * All methods are static and stateless.
 * 
 * @author Student
 * @version 1.0
 */
public class ValidationUtils {

    // Email validation regex pattern
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    // Minimum length constants
    private static final int MINIMUM_NAME_LENGTH = 2;

    /**
     * Validates if an email address is in correct format.
     * 
     * @param email The email address to validate
     * @return true if email matches pattern, false if null or invalid
     */
    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        return email.matches(EMAIL_REGEX);
    }

    /**
     * Validates if a price value is valid (greater than 0).
     * 
     * @param price The price to validate
     * @return true if price > 0, false otherwise
     */
    public static boolean isValidPrice(double price) {
        return price > 0;
    }

    /**
     * Validates if a quantity is valid (non-negative).
     * 
     * @param quantity The quantity to validate
     * @return true if quantity >= 0, false otherwise
     */
    public static boolean isValidQuantity(int quantity) {
        return quantity >= 0;
    }

    /**
     * Checks if a string is null or empty (after trimming).
     * 
     * @param str The string to check
     * @return true if str is null or empty after trimming, false otherwise
     */
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Validates if a string ID (like productId, customerId) is valid.
     * An ID is valid if it's not null and not empty after trimming.
     * 
     * @param id The ID to validate
     * @return true if ID is valid, false otherwise
     */
    public static boolean isValidId(String id) {
        return !isNullOrEmpty(id);
    }

    /**
     * Validates if a name meets minimum length requirements.
     * A name must not be null, not empty, and at least 2 characters after trimming.
     * 
     * @param name The name to validate
     * @return true if name is valid, false otherwise
     */
    public static boolean isValidName(String name) {
        if (isNullOrEmpty(name)) {
            return false;
        }
        return name.trim().length() >= MINIMUM_NAME_LENGTH;
    }

    /**
     * Validates if a quantity is positive (greater than 0).
     * Used for operations that require positive quantities.
     * 
     * @param quantity The quantity to validate
     * @return true if quantity > 0, false otherwise
     */
    public static boolean isPositiveQuantity(int quantity) {
        return quantity > 0;
    }

    /**
     * Validates if a threshold value is valid (greater than 0).
     * Used for low stock thresholds.
     * 
     * @param threshold The threshold to validate
     * @return true if threshold > 0, false otherwise
     */
    public static boolean isValidThreshold(int threshold) {
        return threshold > 0;
    }

    /**
     * Validates if an object reference is not null.
     * 
     * @param obj The object to validate
     * @return true if obj is not null, false otherwise
     */
    public static boolean isNotNull(Object obj) {
        return obj != null;
    }

    /**
     * Gets the minimum name length requirement.
     * 
     * @return The minimum name length (2)
     */
    public static int getMinimumNameLength() {
        return MINIMUM_NAME_LENGTH;
    }
}