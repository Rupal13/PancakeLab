package com.pancakelab.validation;

import com.pancakelab.exception.ValidationException;
import com.pancakelab.model.Order;
import com.pancakelab.model.OrderStatus;
import com.pancakelab.util.OrderLog;

public class OrderValidatorTest {
    public static void main(String[] args) {
        OrderLog.info("OrderValidatorTest...");
        OrderValidator.validateNewOrder("A", 1);
        try {
            OrderValidator.validateNewOrder(" ", 1);
            throw new RuntimeException("Expected ValidationException");
        } catch (ValidationException expected) { /* ok */ }
        try {
            OrderValidator.validateNewOrder("A", 0);
            throw new RuntimeException("Expected ValidationException");
        } catch (ValidationException expected) { /* ok */ }
        Order o = new Order("B", 2);
        OrderValidator.validateOrder(o);
        o.advance(OrderStatus.PREPARING);
        o.advance(OrderStatus.DELIVERING);
        o.advance(OrderStatus.COMPLETED);
        try {
            OrderValidator.validateOrder(o);
            throw new RuntimeException("Expected ValidationException for terminal state");
        } catch (ValidationException expected) { /* ok */ }
    }
}