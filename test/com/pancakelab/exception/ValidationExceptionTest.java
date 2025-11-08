package com.pancakelab.exception;

import com.pancakelab.model.PancakeRecipe;
import com.pancakelab.util.OrderLog;
import com.pancakelab.validation.OrderValidator;
import com.pancakelab.validation.PancakeValidator;

import java.util.List;

public class ValidationExceptionTest {
    public static void main(String[] args) {
        OrderLog.info("ValidationExceptionTest...");
        try {
            OrderValidator.validateNewOrder(" ", 1);
            throw new RuntimeException("Expected ValidationException");
        } catch (ValidationException e) {
            OrderLog.error("Caught: " + e.getMessage());
        }

        try {
            PancakeValidator.validateRecipe(new PancakeRecipe("Empty", List.of()));
            throw new RuntimeException("Expected ValidationException");
        } catch (ValidationException e) {
            OrderLog.error("Caught: " + e.getMessage());
        }
    }
}
