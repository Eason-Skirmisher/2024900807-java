package com.bubbletea;

import com.bubbletea.model.BrewingException;
import com.bubbletea.model.Cup;
import com.bubbletea.model.Drink;
import com.bubbletea.model.FruitTea;
import com.bubbletea.model.Ice;
import com.bubbletea.model.Ingredient;
import com.bubbletea.model.Size;
import com.bubbletea.model.Topping;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CupTest {

    @Test
    void priceInSizeMWithToppings() {
        Drink drink = new Drink("D01", "Classic Milk Tea", 1400,
                Map.of(Ingredient.TEA, 200, Ingredient.MILK, 100));
        Cup cup = new Cup(drink, Size.M, Ice.NORMAL, List.of(Topping.PEARL, Topping.PUDDING));
        assertEquals(1900, cup.priceFen());
    }

    @Test
    void priceInSizeLWithToppings() {
        Drink drink = new Drink("D02", "Taro Milk Tea", 1700,
                Map.of(Ingredient.TEA, 150, Ingredient.MILK, 150, Ingredient.TARO, 40));
        Cup cup = new Cup(drink, Size.L, Ice.LESS, List.of(Topping.COCONUT));
        assertEquals(2200, cup.priceFen());
    }

    @Test
    void fruitTeaRefusesHotIce() {
        Drink fruitTea = new FruitTea("D03", "Mango Fruit Tea", 1800,
                Map.of(Ingredient.TEA, 200, Ingredient.MANGO, 80));
        assertThrows(BrewingException.class,
                () -> new Cup(fruitTea, Size.M, Ice.HOT, List.of()));
    }
}
