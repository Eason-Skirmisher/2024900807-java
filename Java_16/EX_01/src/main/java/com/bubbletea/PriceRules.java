package com.bubbletea;

public class PriceRules {
    public static int priceLFen(DrinkKind kind, int priceMFen) {
        return switch (kind) {
            case DRINK -> priceMFen + 300;
            case FRUIT_TEA -> priceMFen + 400;
            case SMOOTHIE -> priceMFen + 500;
        };
    }
}

