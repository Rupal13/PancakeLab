package com.pancakelab;

import com.pancakelab.factory.PancakeFactory;
import com.pancakelab.model.Ingredient;
import com.pancakelab.model.Order;
import com.pancakelab.model.OrderStatus;
import com.pancakelab.repository.InMemoryOrderRepository;
import com.pancakelab.repository.OrderRepository;
import com.pancakelab.service.PancakeService;
import com.pancakelab.util.OrderLog;

import java.util.List;

/**
 * This entry point demonstrates a simple end to end flow by registering a
 * runtime recipe, creating an order, attaching recipes, and driving the order
 * through the complete lifecycle.
 */
public class Main {
    public static void main(String[] args) {
        OrderRepository repo = new InMemoryOrderRepository();
        PancakeService service = new PancakeService(repo);

        // Register a custom runtime recipe
        PancakeFactory.register("BlueberryAlmond", List.of(Ingredient.FLOUR, Ingredient.MILK, Ingredient.EGGS, Ingredient.BLUEBERRY, Ingredient.ALMOND));
        PancakeFactory.register("CaramelDelight", List.of(Ingredient.FLOUR, Ingredient.MILK, Ingredient.SUGAR, Ingredient.BUTTER));
        PancakeFactory.register("NuttyFusion", List.of(Ingredient.FLOUR, Ingredient.MILK, Ingredient.HAZELNUTS, Ingredient.ALMOND));
        OrderLog.info("Available recipes: " + PancakeFactory.getAvailableRecipes());

        // Order 1 - full lifecycle
        Order o1 = service.createOrder("Building A", 101);
        service.addPancakeToOrder(o1, PancakeFactory.create("MilkChocolate"));
        service.addPancakeToOrder(o1, PancakeFactory.create("DarkChocolate"));
        service.addPancakeToOrder(o1, PancakeFactory.create("DarkChocolateWhippedCreamHazelnuts"));
        service.advanceOrder(o1, OrderStatus.PREPARING);
        service.advanceOrder(o1, OrderStatus.DELIVERING);
        service.advanceOrder(o1, OrderStatus.COMPLETED);

        // Order 2 - cancel midway
        Order o2 = service.createOrder("Building B", 202);
        service.addPancakeToOrder(o2, PancakeFactory.create("BlueberryAlmond"));
        service.advanceOrder(o2, OrderStatus.PREPARING);
        service.cancelOrder(o2.getId());

        // 3️⃣ Order 3 – Custom pancake
        Order order3 = service.createOrder("Building C", 303);
        service.addPancakeToOrder(order3, PancakeFactory.create("CaramelDelight"));

        // 3️⃣ Order 3 – Custom pancake
        Order order4 = service.createOrder("Building D", 304);
        service.addPancakeToOrder(order4, PancakeFactory.create("NuttyFusion"));


        // Summary
        OrderLog.info("Total orders: " + service.getAllOrders().size());
        OrderLog.info("Active orders: " + service.getActiveOrders().size());
        service.getAllOrders().forEach(o ->
                OrderLog.info("Order " + o.getId() + " -> " + o.getStatus() + " " + o.getPancakes() + " [" + o.getBuilding() + ", " + o.getRoom() + "]")
        );

        OrderLog.info("Simulation complete ✅");
    }
}