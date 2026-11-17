package com.bubbletea.model;

import java.util.List;

public record Cup(Drink drink, Size size, Ice ice, List<Topping> toppings) {

    public Cup {
        toppings = List.copyOf(toppings);
        if (!drink.allowsIce(ice)) {
            throw new BrewingException("INVALID_OPTION");
        }
        if (toppings.size() > drink.maxToppings()) {
            throw new BrewingException("INVALID_OPTION");
        }
        for (int i = 0; i < toppings.size(); i++) {
            for (int j = i + 1; j < toppings.size(); j++) {
                if (toppings.get(i).equals(toppings.get(j))) {
                    throw new BrewingException("INVALID_OPTION");
                }
            }
        }
    }

    public int priceFen() {
        int price = drink.priceFen(size);
        for (Topping topping : toppings) {
            price = price + topping.priceFen();
        }
        return price;
    }
}
