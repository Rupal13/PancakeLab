package com.pancakelab.factory;

import com.pancakelab.exception.RecipeNotFoundException;
import com.pancakelab.model.Ingredient;
import com.pancakelab.model.PancakeRecipe;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * This factory manages a registry of named pancake recipes and can create
 * immutable recipe instances on demand. New recipes can be registered at
 * runtime to support a dynamic and extensible menu.
 */
public final class PancakeFactory {
    private static final Map<String, List<Ingredient>> RECIPES = new ConcurrentHashMap<>();

    static {
        RECIPES.put("MilkChocolate", List.of(Ingredient.FLOUR, Ingredient.MILK, Ingredient.EGGS, Ingredient.MILK_CHOCOLATE));
        RECIPES.put("DarkChocolate", List.of(Ingredient.FLOUR, Ingredient.MILK, Ingredient.EGGS, Ingredient.DARK_CHOCOLATE));
        RECIPES.put("DarkChocolateWhippedCream", List.of(Ingredient.FLOUR, Ingredient.MILK, Ingredient.EGGS, Ingredient.DARK_CHOCOLATE, Ingredient.WHIPPED_CREAM));
        RECIPES.put("DarkChocolateWhippedCreamHazelnuts", List.of(Ingredient.FLOUR, Ingredient.MILK, Ingredient.EGGS, Ingredient.DARK_CHOCOLATE, Ingredient.WHIPPED_CREAM, Ingredient.HAZELNUTS));
    }

    /**
     * Prevents instantiation because this class only provides static behavior.
     */
    private PancakeFactory() {
    }

    /**
     * Creates a recipe by name from the registry, or fails if no entry exists.
     */
    public static PancakeRecipe create(String name) {
        List<Ingredient> list = RECIPES.get(name);
        if (list == null) throw new RecipeNotFoundException(name);
        return new PancakeRecipe(name, list);
    }

    /**
     * Registers or replaces a named recipe in the runtime registry.
     */
    public static void register(String name, List<Ingredient> ingredients) {
        Objects.requireNonNull(name);
        Objects.requireNonNull(ingredients);
        if (name.isBlank()) throw new IllegalArgumentException("name blank");
        if (ingredients.isEmpty()) throw new IllegalArgumentException("ingredients empty");
        RECIPES.put(name, List.copyOf(ingredients));
    }

    /**
     * Returns the set of all recipe names currently available in the registry.
     */
    public static Set<String> getAvailableRecipes() {
        return Collections.unmodifiableSet(RECIPES.keySet());
    }
}