package com.pancakelab.exception;

import com.pancakelab.factory.PancakeFactory;
import com.pancakelab.util.OrderLog;

public class RecipeNotFoundExceptionTest {
    public static void main(String[] args) {
        OrderLog.info("RecipeNotFoundExceptionTest...");
        try {
            PancakeFactory.create("NonExisting");
            throw new RuntimeException("Expected RecipeNotFoundException");
        } catch (RecipeNotFoundException expected) {
            if (!expected.getMessage().contains("Unknown pancake recipe"))
                throw new RuntimeException("Message should mention unknown recipe");
        }
    }
}