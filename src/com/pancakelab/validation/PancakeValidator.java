package com.pancakelab.validation;

import com.pancakelab.exception.ValidationException;
import com.pancakelab.model.PancakeRecipe;

import java.util.List;

/**
 * This utility validates pancake recipes so that operations receive complete
 * and sensible data when they are attached to an order or used elsewhere.
 */
public final class PancakeValidator {

    private PancakeValidator() {
    }

    /**
     * Validates a recipe for required name and ingredients.
     */
    public static void validateRecipe(PancakeRecipe recipe) {
        if (recipe == null) {
            throw new ValidationException("Pancake recipe cannot be null");
        }
        if (recipe.getName() == null || recipe.getName().isBlank()) {
            throw new ValidationException("Pancake recipe name cannot be empty");
        }
        List<?> ingredients = recipe.getIngredients();
        if (ingredients == null || ingredients.isEmpty()) {
            throw new ValidationException("Pancake recipe must contain at least one ingredient");
        }
    }
}