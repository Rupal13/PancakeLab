package com.pancakelab.exception;

import com.pancakelab.model.Order;
import com.pancakelab.model.OrderStatus;
import com.pancakelab.util.OrderLog;

public class InvalidTransitionExceptionTest {
    public static void main(String[] args) {
        OrderLog.info("InvalidTransitionExceptionTest...");
        Order o = new Order("X", 10);
        o.advance(OrderStatus.PREPARING);
        o.advance(OrderStatus.DELIVERING);
        o.advance(OrderStatus.COMPLETED);
        try {
            o.advance(OrderStatus.PREPARING);
            throw new RuntimeException("Expected InvalidTransitionException from COMPLETED");
        } catch (InvalidTransitionException e) {
            OrderLog.error("Caught: " + e.getMessage());
            if (!e.getMessage().contains("Cannot transition")) {
                throw new RuntimeException("Unexpected message: " + e.getMessage());
            }
        }
    }
}
