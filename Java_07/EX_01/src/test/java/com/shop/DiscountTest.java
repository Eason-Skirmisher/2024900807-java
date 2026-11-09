package com.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class DiscountTest {
    @Test
    void tenPercentOff() {
        assertEquals(90.0, Discount.apply(100, 10), 0.001);
    }

    @Test
    void noDiscount() {
        assertEquals(100.0, Discount.apply(100, 0), 0.001);
    }
}