package com.bubbletea;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final Map<Long, Customer> customers = new TreeMap<>();
    private long nextId = 1;

    public CustomerService() {
        add("Li Wei", CustomerType.STUDENT);
        add("Wang Fang", CustomerType.REGULAR);
        add("Zhang Min", CustomerType.STUDENT);
    }

    private Customer add(String name, CustomerType type) {
        Customer customer = new Customer(nextId, name, type);
        customers.put(nextId, customer);
        nextId = nextId + 1;
        return customer;
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    public Optional<Customer> findById(long id) {
        return Optional.ofNullable(customers.get(id));
    }

    public Customer create(CustomerRequest request) {
        return add(request.name(), request.type());
    }

    public Optional<Customer> replace(long id, CustomerRequest request) {
        if (!customers.containsKey(id)) {
            return Optional.empty();
        }
        Customer customer = new Customer(id, request.name(), request.type());
        customers.put(id, customer);
        return Optional.of(customer);
    }

    public boolean delete(long id) {
        return customers.remove(id) != null;
    }
}