package com.bubbletea.service;

import com.bubbletea.model.Order;

public class BigOrderPromotion implements Promotion {

    @Override
    public String getName() {
        return "BIG_ORDER";
    }

    @Override
    public boolean appliesTo(Order order) {
        return order.subtotalFen() >= 10000;
    }

    @Override
    public int discountFen(Order order) {
        return 1500;
    }
}
