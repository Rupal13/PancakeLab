package com.pancakelab.model;

import java.util.List;

/**
 * This class models a pancake recipe as a name and a list of ingredients.
 * The recipe is immutable after creation so that orders can safely reference
 * a stable definition without risk of accidental modification.
 */
public class PancakeRecipe {
    private final String name;
    private final List<Ingredient> ingredients;

    /**
     * Constructs a recipe using the provided name and ingredients.
     */
    public PancakeRecipe(String name, List<Ingredient> ingredients) {
        this.name = name;
        this.ingredients = List.copyOf(ingredients);
    }

    /**
     * Returns the recipe's human readable name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the ordered list of ingredients that define this recipe.
     */
    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    /**
     * Returns a string representation for logs and diagnostics.
     */
    @Override
    public String toString() {
        return name + " " + ingredients;
    }
}