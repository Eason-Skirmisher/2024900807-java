package com.bubbletea;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {

    private final Map<Long, Customer> customers = new TreeMap<>();
    private long nextId = 1;

    public CustomerController() {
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

    @GetMapping("/customers")
    public Collection<Customer> getCustomers() {
        return customers.values();
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable long id) {
        Customer customer = customers.get(id);
        if (customer == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customer);
    }

    @PostMapping("/customers")
    public ResponseEntity<Customer> createCustomer(@RequestBody CustomerRequest request) {
        if (!isValid(request)) {
            return ResponseEntity.badRequest().build();
        }
        Customer customer = add(request.name(), request.type());
        return ResponseEntity.status(201).body(customer);
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> replaceCustomer(@PathVariable long id,
            @RequestBody CustomerRequest request) {
        if (!customers.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        if (!isValid(request)) {
            return ResponseEntity.badRequest().build();
        }
        Customer customer = new Customer(id, request.name(), request.type());
        customers.put(id, customer);
        return ResponseEntity.ok(customer);
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable long id) {
        if (customers.remove(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    private boolean isValid(CustomerRequest request) {
        return request.name() != null
                && !request.name().isBlank()
                && request.type() != null;
    }
}