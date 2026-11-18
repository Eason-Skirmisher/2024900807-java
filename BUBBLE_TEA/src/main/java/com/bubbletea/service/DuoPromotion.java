package com.bubbletea.service;

import com.bubbletea.model.Cup;
import com.bubbletea.model.Order;
import java.util.List;

public class DuoPromotion implements Promotion {

    @Override
    public String getName() {
        return "DUO";
    }

    @Override
    public boolean appliesTo(Order order) {
        return order.cupCount() >= 2;
    }

    @Override
    public int discountFen(Order order) {
        List<Cup> cups = order.getCups();
        int cheapest = cups.get(0).priceFen();
        for (Cup cup : cups) {
            if (cup.priceFen() < cheapest) {
                cheapest = cup.priceFen();
            }
        }
        return cheapest / 2;
    }
}
