package com.shop;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderLine line = new OrderLine(new Product("Mouse", 25.0), 2);
        System.out.println(line);
        System.out.println(line.total());

        List<Product> products = new ArrayList<>(List.of(
            new Product("Mouse", 25.0),
            new Product("Pen", 1.5),
            new Product("Cable", 8.0)));

        // TODO 1: sort by price, cheapest first, with Comparator.comparing
        products.sort(Comparator.comparing(Product::price));
        System.out.println(products);

        // TODO 2: sort by price, most expensive first
        products.sort(Comparator.comparing(Product::price).reversed());
        System.out.println(products);
    }
}