package com.shop;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = List.of(
            new Product("Mouse", 25.0),
            new Product("Pen", 1.5),
            new Product("Cable", 8.0),
            new Product("Lamp", 30.0),
            new Product("Notebook", 3.5));
        System.out.println("Under 10: " + ProductReport.namesUnder(products, 10));
        System.out.println("Count under 10: " + ProductReport.countUnder(products, 10));
        System.out.println("Total: " + ProductReport.totalPrice(products));
    }
}