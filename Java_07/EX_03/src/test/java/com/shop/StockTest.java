package com.shop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StockTest {

    @Test
    void newProductHasTheAddedQuantity() {
        Stock stock = new Stock();
        stock.add("Mouse", 12);
        assertEquals(12, stock.quantity("Mouse"));
    }

    @Test
    void addingTwiceAddsUp() {
        Stock stock = new Stock();
        stock.add("Mouse", 12);
        stock.add("Mouse", 3);
        assertEquals(15, stock.quantity("Mouse"));
    }

    @Test
    void unknownProductGivesZero() {
        Stock stock = new Stock();
        assertEquals(0, stock.quantity("Pen"));
    }

    @Test
    void removeLowersTheStock() {
        Stock stock = new Stock();
        stock.add("Mouse", 12);
        stock.remove("Mouse", 5);
        assertEquals(7, stock.quantity("Mouse"));
    }

    @Test
    void removeTooMuchIsRefused() {
        Stock stock = new Stock();
        stock.add("Mouse", 12);
        assertThrows(IllegalArgumentException.class, () -> stock.remove("Mouse", 20));
    }

    @Test
    void negativeRemoveIsRefused() {
        Stock stock = new Stock();
        stock.add("Mouse", 10);
        assertThrows(IllegalArgumentException.class, () -> stock.remove("Mouse", -5));
        assertEquals(10, stock.quantity("Mouse"));
    }
}