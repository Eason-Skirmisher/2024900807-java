package com.shop;

import java.util.ArrayList;
import java.util.List;

public class ProductReport {
    public static List<String> namesUnder(List<Product> products, double maxPrice) {
        List<String> names = new ArrayList<>();
        for (Product product : products) {
            if (product.price() < maxPrice) {
                names.add(product.name());
            }
        }
        return names;
    }

    public static long countUnder(List<Product> products, double maxPrice) {
        long count = 0;
        for (Product product : products) {
            if (product.price() < maxPrice) {
                count++;
            }
        }
        return count;
    }

    public static double totalPrice(List<Product> products) {
        double total = 0;
        for (Product product : products) {
            total = total + product.price();
        }
        return total;
    }
}