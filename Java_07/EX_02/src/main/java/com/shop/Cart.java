package com.shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<String, Integer> items = new HashMap<>();
    private Map<String, Double> prices = new HashMap<>();

    public void add(String product, double price, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Invalid quantity: " + qty);
        }
        items.put(product, items.getOrDefault(product, 0) + qty);
        prices.put(product, price);
    }

    public int itemCount() {
        int count = 0;
        for (int q : items.values()) { count = count + q; }
        return count;
    }

    public double total() {
        double sum = 0;
        for (String p : items.keySet()) {
            sum = sum + prices.get(p) * items.get(p);
        }
        return sum;
    }
}