package com.bubbletea;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Optional<Customer> findById(long id) {
        return customerRepository.findById(id);
    }

    public Customer create(CustomerRequest request) {
        Customer customer = new Customer(request.name(), request.type());
        return customerRepository.save(customer);
    }

    public Optional<Customer> replace(long id, CustomerRequest request) {
        Optional<Customer> existing = customerRepository.findById(id);
        if (existing.isEmpty()) {
            return Optional.empty();
        }
        Customer customer = existing.get();
        customer.setName(request.name());
        customer.setType(request.type());
        return Optional.of(customerRepository.save(customer));
    }

    public boolean delete(long id) {
        if (!customerRepository.existsById(id)) {
            return false;
        }
        customerRepository.deleteById(id);
        return true;
    }
}