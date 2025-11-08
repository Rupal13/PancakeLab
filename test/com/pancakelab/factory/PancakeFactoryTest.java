package com.pancakelab.factory;

import com.pancakelab.model.Ingredient;
import com.pancakelab.util.OrderLog;

import java.util.List;
import java.util.Set;

public class PancakeFactoryTest {
    public static void main(String[] args) {
        OrderLog.info("PancakeFactoryTest...");
        Set<String> defaults = PancakeFactory.getAvailableRecipes();
        if (!defaults.contains("MilkChocolate") || !defaults.contains("DarkChocolate"))
            throw new RuntimeException("Default recipes missing");

        String name = "CaramelFusion";
        PancakeFactory.register(name, List.of(Ingredient.FLOUR, Ingredient.MILK, Ingredient.SUGAR));
        if (!PancakeFactory.getAvailableRecipes().contains(name))
            throw new RuntimeException("Registered recipe not visible");

        try {
            PancakeFactory.getAvailableRecipes().add("Hack");
            throw new RuntimeException("Expected unmodifiable set");
        } catch (UnsupportedOperationException expected) {
            // ok
        }
    }
}