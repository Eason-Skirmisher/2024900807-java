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

    public List<CustomerResponse> findAll() {
        return customerRepository.findAll().stream().map(CustomerResponse::from).toList();
    }

    public Optional<CustomerResponse> findById(long id) {
        return customerRepository.findById(id).map(CustomerResponse::from);
    }

    public CustomerResponse create(CustomerRequest request) {
        Customer customer = new Customer(request.name(), request.type());
        return CustomerResponse.from(customerRepository.save(customer));
    }

    public Optional<CustomerResponse> replace(long id, CustomerRequest request) {
        Optional<Customer> existing = customerRepository.findById(id);
        if (existing.isEmpty()) {
            return Optional.empty();
        }
        Customer customer = existing.get();
        customer.setName(request.name());
        customer.setType(request.type());
        return Optional.of(CustomerResponse.from(customerRepository.save(customer)));
    }

    public boolean delete(long id) {
        if (!customerRepository.existsById(id)) {
            return false;
        }
        customerRepository.deleteById(id);
        return true;
    }
}