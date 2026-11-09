package com.shop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CartTest {

    @Test
    void emptyCartHasNoItems() {
        Cart cart = new Cart();
        assertEquals(0, cart.itemCount());
        assertEquals(0.0, cart.total(), 0.001);
    }

    @Test
    void addTwoProducts() {
        Cart cart = new Cart();
        cart.add("Mouse", 25.0, 1);
        cart.add("USB cable", 4.5, 2);
        assertEquals(3, cart.itemCount());
    }

    @Test
    void addSameProductTwice() {
        Cart cart = new Cart();
        cart.add("Mouse", 25.0, 2);
        cart.add("Mouse", 25.0, 3);
        assertEquals(5, cart.itemCount());
    }

    @Test
    void totalOfTheCart() {
        Cart cart = new Cart();
        cart.add("Mouse", 25.0, 2);
        cart.add("USB cable", 4.5, 3);
        assertEquals(63.5, cart.total(), 0.001);
    }

    @Test
    void zeroQuantityIsRefused() {
        Cart cart = new Cart();
        assertThrows(IllegalArgumentException.class, () -> cart.add("Mouse", 25.0, 0));
    }
}