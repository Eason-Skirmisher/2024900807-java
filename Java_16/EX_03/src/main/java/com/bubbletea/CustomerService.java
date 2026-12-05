package com.bubbletea;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    public CustomerService(CustomerRepository customerRepository, OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
    }

    public List<CustomerResponse> findAll() {
        return customerRepository.findAll().stream().map(CustomerResponse::from).toList();
    }

    public CustomerResponse findById(long id) {
        return CustomerResponse.from(findCustomer(id));
    }

    public CustomerResponse create(CustomerRequest request) {
        Customer customer = new Customer(request.name(), request.type());
        return CustomerResponse.from(customerRepository.save(customer));
    }

    public CustomerResponse replace(long id, CustomerRequest request) {
        Customer customer = findCustomer(id);
        customer.setName(request.name());
        customer.setType(request.type());
        return CustomerResponse.from(customerRepository.save(customer));
    }

    public void delete(long id) {
        Customer customer = findCustomer(id);
        if (orderRepository.existsByCustomerId(id)) {
            throw new BadRequestException("CUSTOMER_HAS_ORDERS",
                    "Customer " + id + " has orders");
        }
        customerRepository.delete(customer);
    }

    private Customer findCustomer(long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("UNKNOWN_CUSTOMER",
                        "Customer " + id + " does not exist"));
    }
}
