package com.bubbletea.service;

import com.bubbletea.model.Order;

public interface Promotion {

    String getName();

    boolean appliesTo(Order order);

    int discountFen(Order order);
}
