package com.shop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderLineTest {
    @Test
    void totalIsPriceTimesQuantity() {
        OrderLine line = new OrderLine(new Product("Mouse", 25.0), 2);
        assertEquals(50.0, line.total(), 0.001);
    }

    @Test
    void sameValuesAreEqual() {
        assertEquals(new Product("Pen", 1.5), new Product("Pen", 1.5));
    }

    @Test
    void negativePriceIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> new Product("Pen", -1));
    }

    @Test
    void zeroQuantityIsRefused() {
        assertThrows(IllegalArgumentException.class,
            () -> new OrderLine(new Product("Pen", 1.5), 0));
    }
}