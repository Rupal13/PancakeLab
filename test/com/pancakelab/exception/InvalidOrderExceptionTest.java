package com.pancakelab.exception;

import com.pancakelab.model.Ingredient;
import com.pancakelab.model.Order;
import com.pancakelab.model.OrderStatus;
import com.pancakelab.model.PancakeRecipe;
import com.pancakelab.util.OrderLog;

import java.util.List;

public class InvalidOrderExceptionTest {
    public static void main(String[] args) {
        OrderLog.info("InvalidOrderExceptionTest...");
        try {
            new Order(" ", 5);
            throw new RuntimeException("Expected InvalidOrderException empty building");
        } catch (InvalidOrderException ok) {
            OrderLog.error("Caught: " + ok.getMessage());
        }

        try {
            new Order("A", -1);
            throw new RuntimeException("Expected InvalidOrderException negative room");
        } catch (InvalidOrderException ok) {
            OrderLog.error("Caught: " + ok.getMessage());
        }

        Order o = new Order("A", 1);
        try {
            o.addPancake(null);
            throw new RuntimeException("Expected InvalidOrderException null pancake");
        } catch (InvalidOrderException ok) {
            OrderLog.error("Caught: " + ok.getMessage());
        }

        o.advance(OrderStatus.PREPARING);
        try {
            o.addPancake(new PancakeRecipe("Temp", List.of(Ingredient.FLOUR)));
            throw new RuntimeException("Expected InvalidOrderException after preparing");
        } catch (InvalidOrderException ok) {
            OrderLog.error("Caught: " + ok.getMessage());
        }
    }
}
