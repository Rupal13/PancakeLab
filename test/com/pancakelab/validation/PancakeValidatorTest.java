package com.pancakelab.validation;

import com.pancakelab.exception.ValidationException;
import com.pancakelab.model.Ingredient;
import com.pancakelab.model.PancakeRecipe;
import com.pancakelab.util.OrderLog;

import java.util.List;

public class PancakeValidatorTest {
    public static void main(String[] args) {
        OrderLog.info("PancakeValidatorTest...");
        PancakeValidator.validateRecipe(new PancakeRecipe("Ok", List.of(Ingredient.FLOUR)));
        try {
            PancakeValidator.validateRecipe(null);
            throw new RuntimeException("Expected ValidationException");
        } catch (ValidationException expected) { /* ok */ }
        try {
            PancakeValidator.validateRecipe(new PancakeRecipe(" ", List.of(Ingredient.FLOUR)));
            throw new RuntimeException("Expected ValidationException");
        } catch (ValidationException expected) { /* ok */ }
        try {
            PancakeValidator.validateRecipe(new PancakeRecipe("Empty", List.of()));
            throw new RuntimeException("Expected ValidationException");
        } catch (ValidationException expected) { /* ok */ }
    }
}