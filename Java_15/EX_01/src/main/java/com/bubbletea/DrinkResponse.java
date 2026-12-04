package com.bubbletea;

public record DrinkResponse(String id, String name, DrinkKind kind, int priceMFen) {

    public static DrinkResponse from(Drink drink) {
        return new DrinkResponse(drink.getId(), drink.getName(), drink.getKind(), drink.getPriceMFen());
    }
}