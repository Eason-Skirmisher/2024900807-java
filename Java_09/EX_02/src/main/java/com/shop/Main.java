package com.shop;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        List<Product> products = List.of(
            new Product("Mouse", 25.0),
            new Product("Pen", 1.5),
            new Product("Cable", 8.0),
            new Product("Lamp", 30.0),
            new Product("Notebook", 3.5));

        Optional<Product> foundPen = ProductReport.findByName(products, "Pen");
        System.out.println("Pen found: " + foundPen.isPresent());
        Product pen = foundPen.orElseThrow();
        System.out.println("Pen price: " + pen.price());

        Optional<Product> foundPhone = ProductReport.findByName(products, "Phone");
        System.out.println("Phone found: " + foundPhone.isPresent());
        System.out.println("Phone: " + foundPhone.map(Product::name).orElse("not found"));
    }
}