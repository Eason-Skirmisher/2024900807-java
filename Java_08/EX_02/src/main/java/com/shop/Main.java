package com.shop;

public class Main {
    public static void main(String[] args) {
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status + ": " + StatusService.message(status)
                + " | can cancel: " + StatusService.canCancel(status));
        }
    }
}