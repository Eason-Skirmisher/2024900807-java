package com.shop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StatusServiceTest {
    @Test
    void paidMessage() {
        assertEquals("Preparing your order", StatusService.message(OrderStatus.PAID));
    }

    @Test
    void newCanBeCancelled() {
        assertTrue(StatusService.canCancel(OrderStatus.NEW));
    }

    @Test
    void shippedCannotBeCancelled() {
        assertFalse(StatusService.canCancel(OrderStatus.SHIPPED));
    }

    @Test
    void nextOfPaidIsShipped() {
        assertEquals(OrderStatus.SHIPPED, StatusService.next(OrderStatus.PAID));
    }

    @Test
    void deliveredHasNoNext() {
        assertThrows(IllegalArgumentException.class,
            () -> StatusService.next(OrderStatus.DELIVERED));
    }
}