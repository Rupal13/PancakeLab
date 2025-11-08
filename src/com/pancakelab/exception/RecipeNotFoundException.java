package com.pancakelab.exception;

/**
 * This exception communicates that a pancake recipe was requested by name but
 * could not be found within the factory registry at runtime.
 */
public class RecipeNotFoundException extends PancakeException {
    /**
     * Creates a new RecipeNotFoundException tailored to the missing recipe.
     */
    public RecipeNotFoundException(String name) {
        super("Unknown pancake recipe: " + name);
    }
}