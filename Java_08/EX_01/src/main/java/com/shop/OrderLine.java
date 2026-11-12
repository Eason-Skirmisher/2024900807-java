package com.shop;

public record OrderLine(Product product, int quantity) {
    public OrderLine {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity: " + quantity);
        }
    }

    public double total() {
        return product.price() * quantity;
    }
}