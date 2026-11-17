package com.bubbletea.model;

import java.util.HashMap;
import java.util.Map;

public class Drink {
    private final String id;
    private final String name;
    private final int basePriceFen;
    private final Map<Ingredient, Integer> recipe;

    public Drink(String id, String name, int basePriceFen, Map<Ingredient, Integer> recipe) {
        this.id = id;
        this.name = name;
        this.basePriceFen = basePriceFen;
        this.recipe = new HashMap<>(recipe);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int priceFen(Size size) {
        if (size == Size.M) {
            return basePriceFen;
        }
        return basePriceFen + sizeExtraFen();
    }

    protected int sizeExtraFen() {
        return 300;
    }

    public boolean allowsIce(Ice ice) {
        return true;
    }

    public int maxToppings() {
        return 3;
    }

    public Map<Ingredient, Integer> recipeFor(Size size) {
        Map<Ingredient, Integer> needed = new HashMap<>();
        for (Map.Entry<Ingredient, Integer> entry : recipe.entrySet()) {
            int quantity = entry.getValue();
            if (size == Size.L) {
                quantity = quantity * 3 / 2;
            }
            needed.put(entry.getKey(), quantity);
        }
        return needed;
    }
}
