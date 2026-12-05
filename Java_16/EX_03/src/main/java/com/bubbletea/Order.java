package com.bubbletea;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_order")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    protected Order() { }

    public Order(Customer customer) {
        this.customer = customer;
        this.status = OrderStatus.NEW;
    }

    public Long getId() { return id; }

    public Customer getCustomer() { return customer; }

    public OrderStatus getStatus() { return status; }

    public void pay() {
        changeStatus(OrderStatus.PAID);
    }

    public void cancel() {
        changeStatus(OrderStatus.CANCELLED);
    }

    private void changeStatus(OrderStatus next) {
        if (status != OrderStatus.NEW) {
            throw new BadRequestException("INVALID_STATE",
                    "Order " + id + " is " + status + ": it cannot change");
        }
        this.status = next;
    }
}
