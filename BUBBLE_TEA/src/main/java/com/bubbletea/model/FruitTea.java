package com.bubbletea.model;

import java.util.Map;

public class FruitTea extends Drink {

    public FruitTea(String id, String name, int basePriceFen, Map<Ingredient, Integer> recipe) {
        super(id, name, basePriceFen, recipe);
    }

    @Override
    protected int sizeExtraFen() {
        return 400;
    }

    @Override
    public boolean allowsIce(Ice ice) {
        return ice != Ice.HOT;
    }
}
