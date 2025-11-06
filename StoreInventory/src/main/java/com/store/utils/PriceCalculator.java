package com.store.utils;

/**
 * Utility class for price calculations.
 * Provides static methods for calculating tax, discounts, and totals.
 * All methods are static and stateless.
 * 
 * @author Student
 * @version 1.0
 */
public class PriceCalculator {

    // Tax rate constant (10%)
    private static final double TAX_RATE = 0.10;

    // Loyalty points earning rate (10% of total)
    private static final double LOYALTY_POINTS_RATE = 0.10;

    /**
     * Calculates tax on a subtotal amount.
     * Tax rate is 10% of the subtotal.
     * 
     * @param subtotal The subtotal amount before tax
     * @return The tax amount (subtotal * 0.10)
     */
    public static double calculateTax(double subtotal) {
        return subtotal * TAX_RATE;
    }

    /**
     * Calculates discount amount based on subtotal and discount percentage.
     * 
     * @param subtotal        The subtotal amount
     * @param discountPercent The discount percentage (e.g., 5.0 for 5%)
     * @return The discount amount
     */
    public static double calculateDiscount(double subtotal, double discountPercent) {
        return subtotal * (discountPercent / 100.0);
    }

    /**
     * Calculates the final total after applying tax and discount.
     * Formula: subtotal + tax - discount
     * 
     * @param subtotal The subtotal amount
     * @param tax      The tax amount
     * @param discount The discount amount
     * @return The final total
     */
    public static double calculateTotal(double subtotal, double tax, double discount) {
        return subtotal + tax - discount;
    }

    /**
     * Calculates loyalty points earned from a purchase.
     * Points earned are 10% of the total amount, rounded down.
     * 
     * @param totalAmount The total purchase amount
     * @return The loyalty points earned (as integer)
     */
    public static int calculateLoyaltyPoints(double totalAmount) {
        return (int) (totalAmount * LOYALTY_POINTS_RATE);
    }

    /**
     * Gets the tax rate.
     * 
     * @return The tax rate as a decimal (0.10 for 10%)
     */
    public static double getTaxRate() {
        return TAX_RATE;
    }

    /**
     * Gets the loyalty points earning rate.
     * 
     * @return The loyalty points rate as a decimal (0.10 for 10%)
     */
    public static double getLoyaltyPointsRate() {
        return LOYALTY_POINTS_RATE;
    }

    /**
     * Formats a price value to two decimal places.
     * Utility method for consistent price formatting.
     * 
     * @param price The price to format
     * @return Formatted string with two decimal places
     */
    public static String formatPrice(double price) {
        return String.format("%.2f", price);
    }

    /**
     * Calculates the total with direct parameters.
     * Convenience method that combines all calculations.
     * 
     * @param subtotal        The subtotal amount
     * @param discountPercent The discount percentage
     * @return The final total after tax and discount
     */
    public static double calculateTotalWithTaxAndDiscount(double subtotal, double discountPercent) {
        double tax = calculateTax(subtotal);
        double discount = calculateDiscount(subtotal, discountPercent);
        return calculateTotal(subtotal, tax, discount);
    }
}