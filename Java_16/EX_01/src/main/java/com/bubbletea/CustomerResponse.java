package com.bubbletea;

public record CustomerResponse(long id, String name, CustomerType type) {

    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getType());
    }
}