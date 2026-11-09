package com.shop;

import java.util.Map;
import java.util.TreeMap;

public class Stock {
    private Map<String, Integer> items = new TreeMap<>();

    public void add(String product, int qty) {
        items.put(product, items.getOrDefault(product, 0) + qty);
    }

    public int quantity(String product) {
        return items.getOrDefault(product, 0);
    }

    public void remove(String product, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Invalid quantity: " + qty);
        }
        if (items.getOrDefault(product, 0) < qty) {
            throw new IllegalArgumentException("Not enough " + product);
        }
        items.put(product, items.getOrDefault(product, 0) - qty);
    }

    public void printReport() {
        for (String p : items.keySet()) {
            System.out.println(p + ": " + items.get(p));
        }
    }
}