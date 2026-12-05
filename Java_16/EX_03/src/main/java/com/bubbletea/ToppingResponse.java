package com.bubbletea;

public record ToppingResponse(String code, int priceFen) {

    public static ToppingResponse from(Topping topping) {
        return new ToppingResponse(topping.getCode(), topping.getPriceFen());
    }
}
