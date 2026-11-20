package com.bubbletea;

import com.bubbletea.model.BrewingException;
import com.bubbletea.model.Ingredient;
import com.bubbletea.model.Order;
import com.bubbletea.service.ShopService;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShopServiceTest {

    @Test
    void bestPromotionWins() {
        ShopService shop = new ShopService();
        shop.addCustomer("C1", "Li Wei", "STUDENT");
        shop.newOrder("C1");
        shop.addCup(1, "D02", "L", "LESS", List.of("PEARL", "PUDDING"));
        shop.addCup(1, "D03", "M", "NORMAL", List.of());

        Order order = shop.pay(1);

        assertEquals("DUO", order.getPromotionName());
        assertEquals(3400, order.getTotalFen());
    }

    @Test
    void stockDoesNotChangeWhenNotEnough() {
        ShopService shop = new ShopService();
        shop.addCustomer("C2", "Wang Fang", "REGULAR");
        shop.newOrder("C2");
        shop.addCup(1, "D05", "L", "NORMAL", List.of());
        shop.addCup(1, "D05", "L", "NORMAL", List.of());
        shop.addCup(1, "D05", "L", "NORMAL", List.of());

        Map<Ingredient, Integer> before = shop.getStock();

        assertThrows(BrewingException.class, () -> shop.pay(1));
        assertEquals(before, shop.getStock());
    }

    @Test
    void paidOrderCannotBeCancelled() {
        ShopService shop = new ShopService();
        shop.addCustomer("C2", "Wang Fang", "REGULAR");
        shop.newOrder("C2");
        shop.addCup(1, "D01", "M", "NONE", List.of());
        shop.pay(1);

        assertThrows(BrewingException.class, () -> shop.cancel(1));
    }
}

