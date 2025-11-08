package com.pancakelab.service;

import com.pancakelab.exception.ValidationException;
import com.pancakelab.model.Order;
import com.pancakelab.model.OrderStatus;
import com.pancakelab.model.PancakeRecipe;
import com.pancakelab.repository.OrderRepository;
import com.pancakelab.util.OrderLog;
import com.pancakelab.validation.OrderValidator;
import com.pancakelab.validation.PancakeValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * This service coordinates order creation, recipe assignment, and lifecycle
 * progression while delegating persistence to the repository abstraction and
 * invoking validators to guard all operations.
 */
public class PancakeService {
    private final OrderRepository repository;

    /**
     * Constructs the service with a repository dependency that can be swapped.
     */
    public PancakeService(OrderRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    /**
     * Creates a new order after validating inputs and persists it.
     */
    public Order createOrder(String building, int room) {
        OrderValidator.validateNewOrder(building, room);
        Order order = new Order(building, room);
        repository.save(order);
        OrderLog.info("Created order " + order.getId());
        return order;
    }

    /**
     * Adds a pancake to an existing order after validation and persists it.
     */
    public void addPancakeToOrder(Order order, PancakeRecipe pancake) {
        String id = (order == null ? "<no-id>" : order.getId());
        try {
            OrderValidator.validateOrder(order);
            PancakeValidator.validateRecipe(pancake);
        } catch (ValidationException e) {
            OrderLog.error("Validation failed for order " + id + ": " + e.getMessage());
            throw e;
        }
        order.addPancake(pancake);
        repository.save(order);
        OrderLog.info("Added pancake '" + pancake.getName() + "' to order " + id);
    }

    /**
     * Advances the specified order to the next status after validation and persists the change.
     */
    public void advanceOrder(Order order, OrderStatus next) {
        String id = (order == null ? "<no-id>" : order.getId());
        try {
            OrderValidator.validateOrder(order);
        } catch (ValidationException e) {
            OrderLog.error("Validation failed for order " + id + ": " + e.getMessage());
            throw e;
        }
        order.advance(next);
        repository.save(order);
        OrderLog.info("Order " + id + " advanced to " + order.getStatus());
    }

    /**
     * Cancels an order by id when the entry can be found.
     */
    public void cancelOrder(String orderId) {
        repository.findById(orderId).ifPresent(o -> {
            o.advance(OrderStatus.CANCELLED);
            repository.save(o);
            System.out.println("Cancelled order " + orderId);
        });
    }

    /**
     * Returns every order present in the repository.
     */
    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    /**
     * Returns only the orders that are not in a terminal state.
     */
    public List<Order> getActiveOrders() {
        List<Order> active = new ArrayList<>();
        for (Order o : repository.findAll()) {
            if (o.getStatus() != OrderStatus.COMPLETED && o.getStatus() != OrderStatus.CANCELLED) active.add(o);
        }
        return active;
    }

    /**
     * Returns a possibly absent order for the provided id.
     */
    public Order getOrder(String id) {
        return repository.findById(id).orElse(null);
    }
}