package com.bubbletea.service;

import com.bubbletea.model.CustomerType;
import com.bubbletea.model.Order;

public class StudentPromotion implements Promotion {

    @Override
    public String getName() {
        return "STUDENT";
    }

    @Override
    public boolean appliesTo(Order order) {
        return order.getCustomer().getType() == CustomerType.STUDENT;
    }

    @Override
    public int discountFen(Order order) {
        return order.subtotalFen() * 10 / 100;
    }
}
