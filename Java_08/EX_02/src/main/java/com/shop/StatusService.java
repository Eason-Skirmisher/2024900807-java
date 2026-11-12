package com.shop;

public class StatusService {

    public static String message(OrderStatus status) {
        return switch (status) {
            case NEW -> "Waiting for payment";
            case PAID -> "Preparing your order";
            case SHIPPED -> "On the way";
            case DELIVERED -> "Delivered";
            case CANCELLED -> "Cancelled";
        };
    }

    public static boolean canCancel(OrderStatus status) {
        return status == OrderStatus.NEW || status == OrderStatus.PAID;
    }

    public static OrderStatus next(OrderStatus status) {
        return switch (status) {
            case NEW -> OrderStatus.PAID;
            case PAID -> OrderStatus.SHIPPED;
            case SHIPPED -> OrderStatus.DELIVERED;
            case DELIVERED, CANCELLED -> throw new IllegalArgumentException("No next status: " + status);
        };
    }
}