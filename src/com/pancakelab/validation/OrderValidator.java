package com.pancakelab.validation;

import com.pancakelab.exception.ValidationException;
import com.pancakelab.model.Order;
import com.pancakelab.model.OrderStatus;

/**
 * This utility provides validation rules for new and existing orders and
 * centralizes checks so they remain consistent across service operations.
 */
public final class OrderValidator {

    private OrderValidator() {
    }

    /**
     * Validates inputs for creating a new order.
     */
    public static void validateNewOrder(String building, int room) {
        if (building == null || building.isBlank()) {
            throw new ValidationException("Building cannot be empty");
        }
        if (room <= 0) {
            throw new ValidationException("Room number must be positive");
        }
    }

    /**
     * Validates an existing order's state before performing operations.
     */
    public static void validateOrder(Order order) {
        if (order == null) {
            throw new ValidationException("Order cannot be null");
        }
        if (order.getStatus() == OrderStatus.COMPLETED || order.getStatus() == OrderStatus.CANCELLED) {
            throw new ValidationException("Order is in a terminal state and cannot be modified");
        }
    }
}