package com.bubbletea.service;

import com.bubbletea.model.BrewingException;
import com.bubbletea.model.Ingredient;
import java.util.Map;
import java.util.TreeMap;

public class IngredientVault {
    private final Map<Ingredient, Integer> stock = new TreeMap<>();

    public IngredientVault() {
        stock.put(Ingredient.TEA, 10000);
        stock.put(Ingredient.MILK, 5000);
        stock.put(Ingredient.TARO, 200);
        stock.put(Ingredient.MANGO, 400);
        stock.put(Ingredient.LEMON, 200);
        stock.put(Ingredient.STRAWBERRY, 300);
    }

    public int quantity(Ingredient ingredient) {
        return stock.getOrDefault(ingredient, 0);
    }

    public Map<Ingredient, Integer> snapshot() {
        return new TreeMap<>(stock);
    }

    public void drainFor(Map<Ingredient, Integer> needed) {
        for (Map.Entry<Ingredient, Integer> entry : needed.entrySet()) {
            if (quantity(entry.getKey()) < entry.getValue()) {
                throw new BrewingException("OUT_OF_STOCK");
            }
        }
        for (Map.Entry<Ingredient, Integer> entry : needed.entrySet()) {
            stock.put(entry.getKey(), quantity(entry.getKey()) - entry.getValue());
        }
    }
}
