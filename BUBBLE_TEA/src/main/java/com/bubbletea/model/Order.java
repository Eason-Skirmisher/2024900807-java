package com.bubbletea.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final int number;
    private final Customer customer;
    private final List<Cup> cups = new ArrayList<>();
    private Status status = Status.NEW;
    private int totalFen;
    private String promotionName = "NONE";

    public Order(int number, Customer customer) {
        this.number = number;
        this.customer = customer;
    }

    public int getNumber() {
        return number;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Status getStatus() {
        return status;
    }

    public int getTotalFen() {
        return totalFen;
    }

    public String getPromotionName() {
        return promotionName;
    }

    public List<Cup> getCups() {
        return List.copyOf(cups);
    }

    public int cupCount() {
        return cups.size();
    }

    public int subtotalFen() {
        int sum = 0;
        for (Cup cup : cups) {
            sum = sum + cup.priceFen();
        }
        return sum;
    }

    public void addCup(Cup cup) {
        if (status != Status.NEW) {
            throw new BrewingException("INVALID_STATE");
        }
        cups.add(cup);
    }

    public void pay(int totalFen, String promotionName) {
        if (status != Status.NEW) {
            throw new BrewingException("INVALID_STATE");
        }
        if (cups.isEmpty()) {
            throw new BrewingException("EMPTY_ORDER");
        }
        this.status = Status.PAID;
        this.totalFen = totalFen;
        this.promotionName = promotionName;
    }

    public void cancel() {
        if (status != Status.NEW) {
            throw new BrewingException("INVALID_STATE");
        }
        status = Status.CANCELLED;
    }
}
