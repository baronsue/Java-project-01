package com.store;

import com.store.services.CustomerService;
import com.store.services.InventoryService;
import com.store.services.OrderService;
import com.store.services.ScenarioService;

/**
 * Application entry point. Instantiates core services and delegates execution
 * of showcase scenarios to {@link ScenarioService}.
 */
public class Main {

    /**
     * Launches the Store Inventory application.
     *
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {
        InventoryService inventoryService = new InventoryService();
        CustomerService customerService = new CustomerService();
        OrderService orderService = new OrderService(inventoryService, customerService);
        ScenarioService scenarioService = new ScenarioService(inventoryService, customerService, orderService);

        scenarioService.runAllScenarios();
    }
}