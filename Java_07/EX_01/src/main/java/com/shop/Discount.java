package com.shop;

public class Discount {
    public static double apply(double price, int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Invalid percent: " + percent);
        }
        return price - price * percent / 100.0;
    }
}