package com.bubbletea;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    private Order newOrder() {
        return new Order(new Customer("Li Wei", CustomerType.STUDENT));
    }

    @Test
    void aNewOrderCanBePaid() {
        Order order = newOrder();
        order.pay();
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void aPaidOrderCannotBePaidAgain() {
        Order order = newOrder();
        order.pay();
        assertThrows(BadRequestException.class, () -> order.pay());
    }

    @Test
    void aNewOrderCanBeCancelled() {
        Order order = newOrder();
        order.cancel();
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void aPaidOrderCannotBeCancelled() {
        Order order = newOrder();
        order.pay();
        assertThrows(BadRequestException.class, () -> order.cancel());
    }
}
