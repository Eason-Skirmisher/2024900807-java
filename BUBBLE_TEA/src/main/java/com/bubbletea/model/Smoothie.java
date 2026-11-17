package com.bubbletea.model;

import java.util.Map;

public class Smoothie extends Drink {

    public Smoothie(String id, String name, int basePriceFen, Map<Ingredient, Integer> recipe) {
        super(id, name, basePriceFen, recipe);
    }

    @Override
    protected int sizeExtraFen() {
        return 500;
    }

    @Override
    public boolean allowsIce(Ice ice) {
        return ice == Ice.NORMAL;
    }

    @Override
    public int maxToppings() {
        return 1;
    }
}
