package com.store.services;

import com.store.models.Customer;
import com.store.utils.ValidationUtils;
import java.util.List;
import java.util.ArrayList;

/**
 * Service class for managing customers.
 * Handles all operations related to customers including registration,
 * finding customers, and managing loyalty points.
 * 
 * @author Student
 * @version 1.0
 */
public class CustomerService {

    // Private field to store all customers
    private List<Customer> customers;

    /**
     * Constructs a new CustomerService with an empty customer list.
     */
    public CustomerService() {
        this.customers = new ArrayList<>();
    }

    // Customer Management Methods

    /**
     * Registers a new customer in the system.
     * 
     * @param customer Customer to register (cannot be null, ID and email must be
     *                 unique)
     * @throws IllegalArgumentException if customer is null, ID already exists, or
     *                                  email already used
     */
    public void registerCustomer(Customer customer) {
        if (!ValidationUtils.isNotNull(customer)) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        // Check if customer ID already exists
        if (findCustomerById(customer.getCustomerId()) != null) {
            throw new IllegalArgumentException(
                    "Customer with ID " + customer.getCustomerId() + " already exists");
        }

        // Check if email already exists (case-insensitive)
        if (findCustomerByEmail(customer.getEmail()) != null) {
            throw new IllegalArgumentException(
                    "Customer with email " + customer.getEmail() + " already exists");
        }

        customers.add(customer);
    }

    /**
     * Finds a customer by their ID.
     * 
     * @param customerId ID of the customer to find
     * @return Customer with matching ID, or null if not found
     */
    public Customer findCustomerById(String customerId) {
        if (ValidationUtils.isNullOrEmpty(customerId)) {
            return null;
        }

        for (Customer customer : customers) {
            if (customer.getCustomerId().equals(customerId)) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Finds a customer by their email address (case-insensitive).
     * 
     * @param email Email address of the customer to find
     * @return Customer with matching email, or null if not found
     */
    public Customer findCustomerByEmail(String email) {
        if (ValidationUtils.isNullOrEmpty(email)) {
            return null;
        }

        String searchEmail = email.toLowerCase();
        for (Customer customer : customers) {
            if (customer.getEmail().toLowerCase().equals(searchEmail)) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Gets a copy of all customers in the system.
     * 
     * @return New ArrayList containing all customers
     */
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    // Loyalty Points Management

    /**
     * Updates loyalty points for a customer.
     * 
     * @param customerId  ID of the customer to update
     * @param pointsToAdd Number of points to add (must be > 0)
     * @throws IllegalArgumentException if customer not found or points invalid
     */
    public void updateLoyaltyPoints(String customerId, int pointsToAdd) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer with ID " + customerId + " not found");
        }

        if (pointsToAdd <= 0) {
            throw new IllegalArgumentException(
                    "Points to add must be greater than 0");
        }

        customer.addLoyaltyPoints(pointsToAdd);
    }

    // Additional Methods for Better Functionality

    /**
     * Gets the total number of registered customers.
     * Bonus method for reporting.
     * 
     * @return Number of customers
     */
    public int getCustomerCount() {
        return customers.size();
    }

    /**
     * Checks if a customer ID is available (not already in use).
     * Bonus method for validation.
     * 
     * @param customerId ID to check
     * @return true if ID is available, false if already in use
     */
    public boolean isCustomerIdAvailable(String customerId) {
        return findCustomerById(customerId) == null;
    }

    /**
     * Checks if an email is available (not already in use).
     * Bonus method for validation.
     * 
     * @param email Email to check
     * @return true if email is available, false if already in use
     */
    public boolean isEmailAvailable(String email) {
        return findCustomerByEmail(email) == null;
    }

    /**
     * Gets customers by loyalty tier.
     * Bonus method for customer segmentation.
     * 
     * @param tier Loyalty tier ("Bronze", "Silver", "Gold", "Platinum")
     * @return List of customers in the specified tier
     */
    public List<Customer> getCustomersByTier(String tier) {
        List<Customer> tierCustomers = new ArrayList<>();

        if (tier == null) {
            return tierCustomers;
        }

        for (Customer customer : customers) {
            if (customer.getLoyaltyTier().equalsIgnoreCase(tier)) {
                tierCustomers.add(customer);
            }
        }

        return tierCustomers;
    }

    /**
     * Gets customers with loyalty points above a threshold.
     * Bonus method for VIP customer identification.
     * 
     * @param minPoints Minimum points threshold
     * @return List of customers with points >= minPoints
     */
    public List<Customer> getHighValueCustomers(int minPoints) {
        List<Customer> vipCustomers = new ArrayList<>();

        for (Customer customer : customers) {
            if (customer.getLoyaltyPoints() >= minPoints) {
                vipCustomers.add(customer);
            }
        }

        return vipCustomers;
    }

    /**
     * Finds customers whose names contain the search string (case-insensitive).
     * Bonus method for customer search.
     * 
     * @param name Search string for customer name
     * @return List of customers with matching names
     */
    public List<Customer> findCustomersByName(String name) {
        List<Customer> matchingCustomers = new ArrayList<>();

        if (ValidationUtils.isNullOrEmpty(name)) {
            return matchingCustomers;
        }

        String searchName = name.toLowerCase();
        for (Customer customer : customers) {
            if (customer.getName().toLowerCase().contains(searchName)) {
                matchingCustomers.add(customer);
            }
        }

        return matchingCustomers;
    }
}