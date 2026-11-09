package com.shop;

public class Main {
    public static void main(String[] args) {
        Stock stock = new Stock();
        stock.add("Mouse", 12);
        stock.add("USB cable", 40);
        stock.add("Mouse", 3);
        try {
            stock.remove("Mouse", 5);
            stock.remove("Pen", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Cannot remove: " + e.getMessage());
        }
        System.out.println(stock.quantity("Pen"));
        stock.printReport();
    }
}