package com.bubbletea;

public record OrderResponse(long id, long customerId, OrderStatus status) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(order.getId(), order.getCustomer().getId(), order.getStatus());
    }
}