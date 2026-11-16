package com.shop;
import java.util.List;
import java.util.Optional;

public class ProductReport {
    public static List<String> namesUnder(List<Product> products, double maxPrice) {
        return products.stream()
            .filter(product -> product.price() < maxPrice)
            .map(Product::name)
            .toList();
    }

    public static long countUnder(List<Product> products, double maxPrice) {
        return products.stream()
            .filter(product -> product.price() < maxPrice)
            .count();
    }

    public static double totalPrice(List<Product> products) {
        return products.stream()
            .mapToDouble(Product::price)
            .sum();
    }

    public static Optional<Product> findByName(List<Product> products, String name) {
        return products.stream()
            .filter(product -> product.name().equals(name))
            .findFirst();
    }
}