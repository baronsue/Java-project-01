package com.store.utils;

/**
 * Utility class responsible for all console output and formatting in the
 * application. Centralises printing logic to keep services focused on business
 * operations.
 */
public final class ReportPrinter {

    private static final String BANNER_LINE = "========================================";

    private ReportPrinter() {
        // Utility class
    }

    /**
     * Prints a full banner with a title centred between divider lines.
     *
     * @param title the banner title to display
     */
    public static void printBanner(String title) {
        println(BANNER_LINE);
        println(String.format("      %s", title));
        println(BANNER_LINE);
    }

    /**
     * Prints a scenario header with a custom underline.
     *
     * @param title     the header title to display
     * @param underline the underline that appears on the next line
     */
    public static void printScenarioHeader(String title, String underline) {
        println(title);
        println(underline);
    }

    /**
     * Prints a success message prefixed with a success icon.
     *
     * @param message the message to print
     */
    public static void printSuccess(String message) {
        println("✅ " + message);
    }

    /**
     * Prints an error message prefixed with an error icon.
     *
     * @param message the message to print
     */
    public static void printError(String message) {
        println("❌ " + message);
    }

    /**
     * Prints a standard informational message.
     *
     * @param message the message to print
     */
    public static void printInfo(String message) {
        println(message);
    }

    /**
     * Prints a bullet point message using a standard bullet prefix.
     *
     * @param message the message to print
     */
    public static void printBullet(String message) {
        println("  • " + message);
    }

    /**
     * Prints a warning message prefixed with a warning icon.
     *
     * @param message the message to print
     */
    public static void printWarning(String message) {
        println("  ⚠️ " + message);
    }

    /**
     * Prints a divider line used in totals and summaries.
     */
    public static void printDivider() {
        println("─────────────────────────");
    }

    /**
     * Prints a blank line to the console.
     */
    public static void printBlankLine() {
        println("");
    }

    /**
     * Wrapper around {@link System#out#println(String)} to simplify testing and
     * keep printing logic in one place.
     *
     * @param message the message to print
     */
    public static void println(String message) {
        System.out.println(message);
    }

    /**
     * Wrapper around {@link System#out#printf(String, Object...)} for formatted
     * printing.
     *
     * @param format the format string
     * @param args   arguments referenced by the format specifiers in the format
     *               string
     */
    public static void printf(String format, Object... args) {
        System.out.printf(format, args);
    }

    /**
     * Formats a monetary value to two decimal places with a dollar symbol.
     *
     * @param amount the amount to format
     * @return the formatted currency string
     */
    public static String formatCurrency(double amount) {
        return String.format("$%.2f", amount);
    }
}
