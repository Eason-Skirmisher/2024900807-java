package com.bubbletea;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    public OrderResponse create(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new BadRequestException("UNKNOWN_CUSTOMER",
                        "Customer " + customerId + " does not exist"));
        return OrderResponse.from(orderRepository.save(new Order(customer)));
    }

    public OrderResponse findById(long id) {
        return OrderResponse.from(findOrder(id));
    }

    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream().map(OrderResponse::from).toList();
    }

    public List<OrderResponse> findByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status).stream().map(OrderResponse::from).toList();
    }

    public OrderResponse pay(long id) {
        Order order = findOrder(id);
        if (order.getStatus() != OrderStatus.NEW) {
            throw new BadRequestException("INVALID_STATE",
                    "Order " + id + " is " + order.getStatus() + ": it cannot change");
        }
        order.setStatus(OrderStatus.PAID);
        return OrderResponse.from(orderRepository.save(order));
    }

    private Order findOrder(long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("UNKNOWN_ORDER",
                        "Order " + id + " does not exist"));
    }
}