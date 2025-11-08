package com.pancakelab.model;

import com.pancakelab.exception.InvalidOrderException;
import com.pancakelab.exception.InvalidTransitionException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * This class represents a customer's order containing delivery details, a list
 * of requested pancake recipes, and the current lifecycle status. It enforces
 * domain rules for adding pancakes and transitions between states.
 * <p>
 * Do not Ask Principle applied here.
 */
public class Order {
    private final String id = UUID.randomUUID().toString();
    private final String building;
    private final int room;
    private final List<PancakeRecipe> pancakes = new ArrayList<>();
    private OrderStatus status = OrderStatus.CREATED;

    /**
     * Creates a new order identified by a building and room destination.
     */
    public Order(String building, int room) {
        if (building == null || building.isBlank()) throw new InvalidOrderException("Building cannot be empty");
        if (room <= 0) throw new InvalidOrderException("Room number must be positive");
        this.building = building;
        this.room = room;
    }

    /**
     * Adds a pancake to the order while the order is still in the created state.
     */
    public synchronized void addPancake(PancakeRecipe pancake) {
        if (pancake == null) throw new InvalidOrderException("Pancake cannot be null");
        if (status != OrderStatus.CREATED)
            throw new InvalidOrderException("Cannot add pancakes after preparation starts");
        pancakes.add(pancake);
    }

    /**
     * Advances the order to the requested next lifecycle state.
     */
    public synchronized void advance(OrderStatus next) {
        ensureStateTransition(next);
        this.status = next;
    }

    /**
     * Validates that the requested state transition is permitted by the rules.
     */
    private void ensureStateTransition(OrderStatus next) {
        if (next == null) throw new InvalidTransitionException("Next status cannot be null");
        switch (status) {
            case CREATED -> {
                if (next != OrderStatus.PREPARING && next != OrderStatus.CANCELLED)
                    throw new InvalidTransitionException("From CREATED you can only PREPARE or CANCEL.");
            }
            case PREPARING -> {
                if (next != OrderStatus.DELIVERING && next != OrderStatus.CANCELLED)
                    throw new InvalidTransitionException("From PREPARING you can only DELIVER or CANCEL.");
            }
            case DELIVERING -> {
                if (next != OrderStatus.COMPLETED && next != OrderStatus.CANCELLED)
                    throw new InvalidTransitionException("From DELIVERING you can only COMPLETE or CANCEL.");
            }
            case COMPLETED, CANCELLED ->
                    throw new InvalidTransitionException("Cannot transition from " + status + " state.");
            default -> throw new InvalidTransitionException("Unhandled order status: " + status);
        }
    }

    /**
     * Returns the unique identifier for this order.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the building name or code for delivery.
     */
    public String getBuilding() {
        return building;
    }

    /**
     * Returns the destination room number.
     */
    public int getRoom() {
        return room;
    }

    /**
     * Returns an immutable snapshot of pancakes requested in this order.
     */
    public List<PancakeRecipe> getPancakes() {
        return List.copyOf(pancakes);
    }

    /**
     * Returns the current lifecycle state for this order.
     */
    public OrderStatus getStatus() {
        return status;
    }
}