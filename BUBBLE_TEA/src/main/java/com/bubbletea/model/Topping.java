package com.bubbletea.model;

public enum Topping {
    PEARL(200), COCONUT(200), PUDDING(300), REDBEAN(200);

    private final int priceFen;

    Topping(int priceFen) {
        this.priceFen = priceFen;
    }

    public int priceFen() {
        return priceFen;
    }
}
